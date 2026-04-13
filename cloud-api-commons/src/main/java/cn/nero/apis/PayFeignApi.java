package cn.nero.apis;

import cn.nero.global.GlobalResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/8
 */
@FeignClient(value = "cloud-payment-provider")
public interface PayFeignApi {

    @GetMapping("/pay/get/{id}")
    GlobalResponse getById(@PathVariable("id") Integer id);

    @GetMapping(value = "/pay/circuit/{id}")
    GlobalResponse myCircuit(@PathVariable("id") Integer id);

    @GetMapping(value = "/pay/bulkhead/{id}")
    String myBulkhead(@PathVariable("id") Integer id);

    @GetMapping(value = "/pay/ratelimit/{id}")
    String myRatelimit(@PathVariable("id") Integer id);

    @GetMapping(value = "/pay/micrometer/{id}")
    String myMicrometer(@PathVariable("id") Integer id);

    @GetMapping("/pay/gateway/get/{id}")
    GlobalResponse getGatewayPayById(@PathVariable("id") Integer id);

    @GetMapping("/pay/gateway/info")
    GlobalResponse getGatewayInfo();

}
