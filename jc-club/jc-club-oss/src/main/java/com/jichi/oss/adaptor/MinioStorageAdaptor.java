package com.jichi.oss.adaptor;

import com.jichi.oss.entity.FileInfo;
import com.jichi.oss.util.MinioUtil;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;


public class MinioStorageAdaptor implements StorageAdaptor {


    @Resource
    private MinioUtil minioUtil;

    /**
     * minioUrl
     */
    @Value("${minio.url}")
    private String url;


    @Override
    @SneakyThrows
    public void createBucket(String bucketName) {
        minioUtil.createBucket(bucketName);
    }

    @Override
    @SneakyThrows
    public void uploadFile(MultipartFile multipartFile, String bucketName, String objectName) {
        minioUtil.createBucket(bucketName);

        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(multipartFile.getBytes());
            long size = multipartFile.getSize();
            minioUtil.uploadFile(byteArrayInputStream,bucketName,objectName,size);
        }catch (Exception e){
            throw new RuntimeException("文件上传失败", e);
        }
    }

    @Override
    @SneakyThrows
    public List<String> getAllBucket() {
        return minioUtil.getAllBucket();
    }

    @Override
    @SneakyThrows
    public List<FileInfo> getAllFile(String bucketName) {
        return minioUtil.getAllFile(bucketName);
    }

    @Override
    @SneakyThrows
    public InputStream downLoad(String bucket, String objectName) {
        return minioUtil.downLoad(bucket,objectName);
    }

    @Override
    @SneakyThrows
    public void deleteBucket(String bucketName) {
        minioUtil.deleteBucket(bucketName);

    }

    @Override
    @SneakyThrows
    public void deleteFile(String bucketName, String objectName) {
        minioUtil.deleteFile(bucketName,objectName);

    }


    @Override
    @SneakyThrows
    public String getUrl(String bucketName, String objectName) {
        return url + "/" + bucketName + "/" + objectName;
    }
}
