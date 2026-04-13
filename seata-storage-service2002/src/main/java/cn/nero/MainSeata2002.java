package cn.nero;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/13
 */
@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication
@MapperScan(basePackages = "cn.nero.mapper")
public class MainSeata2002 {

    public static void main(String[] args) {
        SpringApplication.run(MainSeata2002.class, args);
    }

}
