package cn.nero.service;

import cn.nero.domain.Pay;
import cn.nero.serivce.PayService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@SpringBootTest
public class PayServiceTest {

    @Resource
    private PayService payService;

    @Test
    public void testSelect() {
        Pay pay = payService.getById(1);
        System.out.println(pay);
    }

}
