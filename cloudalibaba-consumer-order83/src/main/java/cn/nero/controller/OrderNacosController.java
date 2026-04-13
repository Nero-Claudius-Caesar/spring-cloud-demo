package cn.nero.controller;

import cn.nero.apis.PayFeignSentinelApi;
import cn.nero.global.GlobalResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/12
 */
@Slf4j
@RestController
public class OrderNacosController {

    @Resource
    private RestTemplate restTemplate;

    @Resource
    private PayFeignSentinelApi payFeignSentinelApi;

    @Value("${service-url.nacos-user-service}")
    public String serverUrl;

    @GetMapping("/consumer/pay/nacos/{id}")
    public GlobalResponse paymentInfo (@PathVariable("id") Integer id) {
        GlobalResponse response = restTemplate.getForObject(serverUrl + "/pay/nacos/" + id, GlobalResponse.class);
        response.setData(response.getData() + "\t" + "我是OrderNacosController83调用者");
        return response;
    }

    @GetMapping(value = "/consumer/pay/nacos/get/{orderNo}")
    public GlobalResponse getPayByOrderNo(@PathVariable("orderNo") String orderNo) {
        return payFeignSentinelApi.getPayByOrderNo(orderNo);
    }

}
