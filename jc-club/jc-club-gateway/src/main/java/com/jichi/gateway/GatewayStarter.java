package com.jichi.gateway;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * gateway启动类
 */
@SpringBootApplication
@ComponentScan("com.jichi")
public class GatewayStarter {
    public static void main(String[] args) {
        SpringApplication.run(GatewayStarter.class);
    }
}
