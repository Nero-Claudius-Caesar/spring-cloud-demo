package cn.nero.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/11
 */
@Slf4j
@RestController
@RequestMapping("/gateway/path")
public class GatewayPathFilterController {

    @GetMapping("/hello")
    public void hello () {
        log.info("Hello!!!");
    }

}
