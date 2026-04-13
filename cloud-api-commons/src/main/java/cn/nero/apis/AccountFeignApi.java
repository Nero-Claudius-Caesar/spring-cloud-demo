package cn.nero.apis;

import cn.nero.global.GlobalResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/13
 */
@FeignClient("seata-account-service")
public interface AccountFeignApi {

    @PostMapping("/account/decrease")
    GlobalResponse decrease(@RequestParam("userId") Long userId, @RequestParam("money") BigDecimal money);

}
