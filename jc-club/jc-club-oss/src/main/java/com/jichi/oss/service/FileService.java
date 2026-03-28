package com.jichi.oss.service;


import com.jichi.oss.adaptor.StorageAdaptor;
import com.jichi.oss.entity.FileInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;

@Service
public  class FileService{

    private final StorageAdaptor storageAdaptor;

    public FileService(StorageAdaptor storageAdaptor) {
        this.storageAdaptor = storageAdaptor;
    }


    public void createBucket(String bucketName) {
        this.storageAdaptor.createBucket(bucketName);
    }


    public String uploadFile(MultipartFile multipartFile, String bucketName, String objectName) {
        try {
            String fullObjectName = objectName != null ? objectName + "/" + multipartFile.getOriginalFilename() :
                    multipartFile.getOriginalFilename();
            storageAdaptor.uploadFile(multipartFile, bucketName, fullObjectName);
            String url = storageAdaptor.getUrl(bucketName, fullObjectName);
            return url;
        } catch (Exception e) {
            throw new RuntimeException("文件上传失败", e);
        }
    }


    public List<String> getAllBucket() {
        return storageAdaptor.getAllBucket();
    }


    public List<FileInfo> getAllFile(String bucketName) {
        return storageAdaptor.getAllFile(bucketName);
    }


    public InputStream downLoad(String bucket, String objectName) {
        return storageAdaptor.downLoad(bucket,objectName);
    }


    public void deleteBucket(String bucketName) {
        storageAdaptor.deleteBucket(bucketName);
    }


    public void deleteFile(String bucketName, String objectName) {
        storageAdaptor.deleteFile(bucketName,objectName);
    }

}
