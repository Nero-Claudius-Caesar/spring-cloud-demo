package cn.nero;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.context.config.annotation.RefreshScope;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/7
 */
@RefreshScope
@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("cn.nero.mapper")
public class Main8001 {

    public static void main(String[] args) {
        SpringApplication.run(Main8001.class, args);
    }

}
