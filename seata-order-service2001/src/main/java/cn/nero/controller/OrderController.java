package cn.nero.controller;

import cn.nero.domain.Order;
import cn.nero.service.OrderService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/13
 */
@Slf4j
@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    public OrderService orderService;

    @PostMapping("/create")
    public void create (@RequestBody Order order) {
        orderService.create(order);
    }

}
