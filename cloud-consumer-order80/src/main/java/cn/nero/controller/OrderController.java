package cn.nero.controller;

import cn.nero.dto.PayDTO;
import cn.nero.global.GlobalResponse;
import jakarta.annotation.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@RestController
@RequestMapping("/consumer/pay")
public class OrderController {

    private static final String PAY_URL = "http://cloud-payment-provider/pay";

    @Resource
    private RestTemplate restTemplate;

    @GetMapping("/add")
    public GlobalResponse addOrder(PayDTO payDTO) {
        return restTemplate.postForObject(PAY_URL + "/add", payDTO, GlobalResponse.class);
    }

    @DeleteMapping("/del/{id}")
    public GlobalResponse deletePay (@PathVariable("id") Integer id) {
        return restTemplate.exchange(PAY_URL + "/del/" + id, HttpMethod.DELETE, null, GlobalResponse.class).getBody();
    }

    @PutMapping("/update")
    public GlobalResponse update (@RequestBody PayDTO payDTO) {
        return restTemplate.exchange(PAY_URL + "/update", HttpMethod.PUT, new HttpEntity<>(payDTO), GlobalResponse.class)
                           .getBody();
    }

    @GetMapping("/get/{id}")
    public GlobalResponse getPayInfo(@PathVariable("id") Integer id) {
        return restTemplate.getForObject(PAY_URL + "/get/" + id, GlobalResponse.class, id);
    }

    @GetMapping("/get")
    public GlobalResponse getAll () {
        return restTemplate.getForObject(PAY_URL + "/get", GlobalResponse.class);
    }

}
