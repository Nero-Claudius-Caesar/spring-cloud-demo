package cn.nero.service;

import cn.nero.mapper.AccountMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/13
 */
@Slf4j
@Service
public class AccountService {

    @Resource
    private AccountMapper accountMapper;

    public void decrease (Long userId, BigDecimal money) {
        log.debug("userId: {} 扣减余额: {}", userId, money);
        accountMapper.decrease(userId, money);
        log.debug("userId: {} 余额扣减成功...", userId);
    }

}
