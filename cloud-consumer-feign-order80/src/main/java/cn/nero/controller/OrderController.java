package cn.nero.controller;

import cn.nero.apis.PayFeignApi;
import cn.nero.dto.PayDTO;
import cn.nero.global.GlobalResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@Slf4j
@RestController
@RequestMapping("/feign/pay")
public class OrderController {

    @Resource
    private PayFeignApi payFeignApi;

    // @GetMapping("/add")
    // public GlobalResponse addOrder(PayDTO payDTO) {
    //     return restTemplate.postForObject(PAY_URL + "/add", payDTO, GlobalResponse.class);
    // }
    //
    // @DeleteMapping("/del/{id}")
    // public GlobalResponse deletePay (@PathVariable("id") Integer id) {
    //     return restTemplate.exchange(PAY_URL + "/del/" + id, HttpMethod.DELETE, null, GlobalResponse.class).getBody();
    // }
    //
    // @PutMapping("/update")
    // public GlobalResponse update (@RequestBody PayDTO payDTO) {
    //     return restTemplate.exchange(PAY_URL + "/update", HttpMethod.PUT, new HttpEntity<>(payDTO), GlobalResponse.class)
    //                        .getBody();
    // }

    @GetMapping("/get/{id}")
    public GlobalResponse getPayInfo(@PathVariable("id") Integer id) {
        log.info("===> start time {}", LocalDateTime.now());
        GlobalResponse response;
        try {
            response = payFeignApi.getById(id);
            if (response.getCode() != 200) {
                throw new RuntimeException(response.getMsg());
            }
        } catch (Exception e) {
            log.info("===> end time {}", LocalDateTime.now());
            throw new RuntimeException(e);
        }
        return response;
    }

    // @GetMapping("/get")
    // public GlobalResponse getAll () {
    //     return restTemplate.getForObject(PAY_URL + "/get", GlobalResponse.class);
    // }

}
