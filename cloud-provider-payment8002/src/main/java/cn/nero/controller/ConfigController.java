package cn.nero.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@RestController
@RequestMapping("/config")
public class ConfigController {

    @GetMapping("/get/myName")
    public String getConfig(@Value("${myName}") String myName) {
        return "Hi! I'm " + myName;
    }

}
