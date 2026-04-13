package cn.nero.controller;

import cn.nero.apis.PayFeignApi;
import cn.nero.exceptions.BizException;
import cn.nero.global.GlobalResponse;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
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
public class OrderCircuitController {

    @Resource
    private PayFeignApi payFeignApi;

    @Resource
    private CircuitBreakerRegistry registry;

    @GetMapping(value = "/feign/pay/circuit/{id}")
    @CircuitBreaker(name = "cloud-payment-provider", fallbackMethod = "myCircuitFallback")
    public GlobalResponse myCircuitBreaker(@PathVariable("id") Integer id)
    {
        io.github.resilience4j.circuitbreaker.CircuitBreaker cb =
                registry.circuitBreaker("cloud-payment-provider");

        log.info("===> 熔断器状态: {}, 指标: {}",
                 cb.getState(),
                 cb.getMetrics());

        GlobalResponse response = payFeignApi.myCircuit(id);
        log.info("===> invoke pay feign api success. response: {}", response);
        if (response.getCode() != 200) {
            log.info("circuit api invoke result: {}", response.getCode());
            throw new BizException(response.getCode(), response.getMsg());
        }
        return response;
    }

    public GlobalResponse<Void> myCircuitFallback(Integer id,Throwable t) {
        io.github.resilience4j.circuitbreaker.CircuitBreaker cb = registry.circuitBreaker(
                "cloud-payment-provider");
        log.warn("触发降级， 当前熔断器状态：{}, 指标: {}, 异常: {}", cb.getState(), cb.getMetrics(), t.getMessage());
        // 这里是容错处理逻辑，返回备用结果
        return GlobalResponse.failure(500, "myCircuitFallback，系统繁忙，请稍后再试-----/(ㄒoㄒ)/~~");
    }

}
