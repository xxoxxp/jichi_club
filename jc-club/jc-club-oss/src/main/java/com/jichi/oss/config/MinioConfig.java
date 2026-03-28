package com.jichi.oss.config;


import io.minio.MinioClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MinioConfig {
    /**
     * minio的url
     */
    @Value("${minio.url}")
    private String url;

    /**
     * minio的账号
     */
    @Value("${minio.accessKey}")
    private String accessKey;

    /**
     *minio的密码
     */
    @Value("${minio.secretKey}")
    private String secretKey;


    @Bean
    public MinioClient getMinioClient(){
        return MinioClient.builder().endpoint(url).credentials(accessKey,secretKey).build();
    }





}
