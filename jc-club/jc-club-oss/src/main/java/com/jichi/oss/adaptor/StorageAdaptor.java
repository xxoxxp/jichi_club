package com.jichi.oss.adaptor;

import com.jichi.oss.entity.FileInfo;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.List;


public interface StorageAdaptor {


    /**
     * 创建bucket桶
     */
    void createBucket(String bucketName);


    /**
     * 上传文件
     */
     void uploadFile(MultipartFile multipartFile, String bucketName, String objectName);


    /**
     *列出所有的桶
     */
     List<String> getAllBucket();

    /**
     *列出当前桶的文件
     */
     List<FileInfo> getAllFile(String bucketName);


    /**
     * 下载文件
     */
     InputStream downLoad(String bucket,String objectName);



    /**
     * 删除桶
     */
     void deleteBucket(String bucketName);



    /**
     * 删除文件
     */
    public void deleteFile(String bucketName,String objectName);



    /**
     *
     * 获取文件的url
     */
    String getUrl(String bucketName,String objectName);





}
