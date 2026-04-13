package cn.nero.controller;

import cn.nero.global.GlobalResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/alive")
    public GlobalResponse<Void> index () {
        return GlobalResponse.of(200, "alive");
    }

    @GetMapping("/exception")
    public void exception () {
        int i = 1 / 0;
    }

}
