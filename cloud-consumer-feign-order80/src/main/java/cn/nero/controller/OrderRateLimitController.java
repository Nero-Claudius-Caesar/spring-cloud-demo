package cn.nero.controller;

import cn.nero.apis.PayFeignApi;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/8
 */
@Slf4j
@RestController
public class OrderRateLimitController {

    @Resource
    private PayFeignApi payFeignApi;

    @GetMapping("/feign/pay/ratelimit/{id}")
    @RateLimiter(name = "cloud-payment-provider", fallbackMethod = "myRateLimitFallback")
    public String myRateLimit (@PathVariable("id") Integer id) {
        return payFeignApi.myRatelimit(id);
    }

    public String myRateLimitFallback(Integer id,Throwable t)
    {
        return "你被限流了，禁止访问/(ㄒoㄒ)/~~";
    }

}
