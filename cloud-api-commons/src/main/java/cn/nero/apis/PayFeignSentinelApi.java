package cn.nero.apis;

import cn.nero.fallback.PayFeignSentinelApiFallBack;
import cn.nero.global.GlobalResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/12
 */
@FeignClient(value = "nacos-payment-provider", fallback = PayFeignSentinelApiFallBack.class)
public interface PayFeignSentinelApi {

    @GetMapping("/pay/nacos/get/{orderNo}")
    GlobalResponse getPayByOrderNo(@PathVariable("orderNo") String orderNo);

}
