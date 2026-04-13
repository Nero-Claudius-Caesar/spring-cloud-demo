package cn.nero.service;

import cn.nero.apis.AccountFeignApi;
import cn.nero.apis.StorageFeignApi;
import cn.nero.domain.Order;
import cn.nero.global.GlobalResponse;
import cn.nero.mapper.OrderMapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.seata.core.context.RootContext;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Service;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/13
 */
@Slf4j
@Service
public class OrderService {

    @Resource
    private StorageFeignApi storageFeignApi;

    @Resource
    private AccountFeignApi accountFeignApi;

    @Resource
    private OrderMapper orderMapper;

    @GlobalTransactional(name = "order-create", rollbackFor = Exception.class)
    public void create (Order order) {
        String xid = RootContext.getXID();

        log.debug("====> 1.新建订单");
        order.setStatus(0);
        int result = orderMapper.insert(order);

        if (result < 0) {
            log.error("订单插入失败!!!");
            throw new RuntimeException("订单插入失败!!!");
        }

        Order orderFromDB = orderMapper.selectById(order.getId());
        log.debug("====> 新建订单成功，order id: {}", order.getId());
        log.debug("====> 2. 开始扣减库存");
        GlobalResponse storageDecreaseResponse = storageFeignApi.decrease(orderFromDB.getProductId(), orderFromDB.getCount());
        if (storageDecreaseResponse.getCode() != 200) {
            log.error("库存扣减失败!!!");
            throw new RuntimeException("库存扣减失败!!!");
        }
        log.debug("====> 库存扣减成功");
        log.debug("====> 3. 扣减余额");
        GlobalResponse accountDecreaseResponse = accountFeignApi.decrease(orderFromDB.getUserId(), orderFromDB.getMoney());
        if (accountDecreaseResponse.getCode() != 200) {
            log.error("余额扣减失败!!!");
            throw new RuntimeException("余额扣减失败!!!");
        }
        log.debug("====> 余额扣减成功");
        log.debug("====> 4. 修改订单状态");
        order.setStatus(1);
        LambdaUpdateWrapper<Order> wrapper = Wrappers.lambdaUpdate(Order.class);
        wrapper.set(Order::getStatus, 1);
        wrapper.eq(Order::getId, orderFromDB.getId());
        int updateResult = orderMapper.update(wrapper);
        if (updateResult < 0) {
            log.error("订单状态更新失败，订单 id: {}", orderFromDB.getId());
            throw new RuntimeException("订单状态更新失败!!!");
        }
        log.debug("====> 订单状态更新成功");
        log.debug("====> 下单成功~~~");
    }

}
