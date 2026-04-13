package cn.nero;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/12
 */
@EnableFeignClients
@SpringBootApplication
@EnableDiscoveryClient
public class MainAlibaba83 {

    public static void main(String[] args) {
        SpringApplication.run(MainAlibaba83.class, args);
    }

}
