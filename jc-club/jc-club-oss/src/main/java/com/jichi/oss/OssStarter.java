package com.jichi.oss;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * oss启动类
 */
@SpringBootApplication
@ComponentScan("com.jichi")
public class OssStarter {
    public static void main(String[] args) {
        SpringApplication.run(OssStarter.class);
    }
}
