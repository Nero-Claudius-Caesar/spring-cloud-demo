package cn.nero;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/12
 */
@EnableDiscoveryClient
@SpringBootApplication
public class MainAlibaba8401 {

    public static void main(String[] args) {
        SpringApplication.run(MainAlibaba8401.class, args);
    }

}
