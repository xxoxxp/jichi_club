package com.jichi.oss.config;


import com.jichi.oss.adaptor.AliyunStorageAdaptor;
import com.jichi.oss.adaptor.MinioStorageAdaptor;
import com.jichi.oss.adaptor.StorageAdaptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RefreshScope
public class StorageConfig {

    @Value("${storage.service.value}")
    private String storageType;

    @Bean
    @RefreshScope
    public StorageAdaptor geyStorageAdaptor(){
        if (this.storageType.equals("minio")){
            return new MinioStorageAdaptor();
        }else if (this.storageType.equals("aliyun")){
            return new AliyunStorageAdaptor();
        }else {
            throw new RuntimeException("暂无输入的适配器");
        }
    }
}
