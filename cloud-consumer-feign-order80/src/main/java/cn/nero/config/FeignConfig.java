package cn.nero.config;

import feign.Logger;
import feign.Retryer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Nero Claudius
 * @version 1.0.0
 * @since 2026/4/8
 */
@Configuration
public class FeignConfig {

    @Bean
    public Retryer retryer () {
        // return new Retryer.Default(100, 1, 3);
        return Retryer.NEVER_RETRY;
    }

    @Bean
    public Logger.Level feignLoggerLevel () {
        return Logger.Level.FULL;
    }

}
