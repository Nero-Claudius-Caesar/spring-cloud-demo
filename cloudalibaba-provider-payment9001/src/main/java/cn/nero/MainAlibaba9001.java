package cn.nero;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/12
 */
@SpringBootApplication
@EnableDiscoveryClient
public class MainAlibaba9001 {

    public static void main(String[] args) {
        SpringApplication.run(MainAlibaba9001.class, args);
    }

}
