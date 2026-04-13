package cn.nero.service;

import cn.nero.mapper.StorageMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/13
 */
@Slf4j
@Service
public class StorageService {

    @Resource
    private StorageMapper storageMapper;

    public void decrease(Long productId, Integer count) {
        log.debug("{} 开始扣减库存：{}", productId, count);
        storageMapper.decrease(productId, count);
        log.debug("{} 扣减库存成功...", productId);
    }

}
