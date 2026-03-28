package com.jichi.oss.util;


import com.jichi.oss.entity.FileInfo;
import io.minio.*;
import io.minio.http.Method;
import io.minio.messages.Bucket;
import io.minio.messages.Item;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Component
public class MinioUtil {

    @Resource
    private MinioClient minioClient;

    /**
     * 创建bucket桶
     */
    public void createBucket(String bucketName) throws Exception {
        boolean exists = minioClient.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
        if (!exists){
                minioClient.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
        }

    }

    /**
     * 上传文件
     */
    public void uploadFile(InputStream inputStream,String bucketName,String objectName,long size) throws Exception{
        try {
            minioClient.putObject(PutObjectArgs.builder().bucket(bucketName).object(objectName).
                    stream(inputStream,size,-1).build());
        }finally {
            if (inputStream == null){
                inputStream.close();
            }
        }
    }

    /**
     *列出所有的桶
     */
    public List<String> getAllBucket() throws Exception{
        List<Bucket> buckets = minioClient.listBuckets();
       return buckets.stream().map(Bucket::name).collect(Collectors.toList());
    }

    /**
     *列出当前桶的文件
     */
    public List<FileInfo> getAllFile(String bucketName) throws Exception{
        Iterable<Result<Item>> results = minioClient.listObjects(ListObjectsArgs.builder().bucket(bucketName).build());
        List<FileInfo> fileInfoList = new ArrayList<>();
        for (Result<Item> result : results) {
            Item item = result.get();
            FileInfo fileInfo = new FileInfo();
            fileInfo.setFileName(item.objectName());
            fileInfo.setDirectoryFlag(item.isDir());
            fileInfoList.add(fileInfo);
        }
        return fileInfoList;
    }

    /**
     * 下载文件
     */
    public InputStream downLoad(String bucket,String objectName) throws Exception{
            return minioClient.getObject(GetObjectArgs.builder().bucket(bucket).object(objectName).build());
    }


    /**
     * 删除桶
     */
    public void deleteBucket(String bucketName) throws Exception{
        minioClient.removeBucket(RemoveBucketArgs.builder().bucket(bucketName).build());
    }


    /**
     * 删除文件
     */
    public void deleteFile(String bucketName,String objectName)throws Exception{
        minioClient.removeObject(RemoveObjectArgs.builder().bucket(bucketName).object(objectName).build());
    }


    /**
     *
     * 获取文件的url
     */
    public String getFileUrl(String bucketName,String objectName) throws Exception{
        GetPresignedObjectUrlArgs args = GetPresignedObjectUrlArgs.builder().
                method(Method.GET).bucket(bucketName).object(objectName).build();
        //Method.GET 设置 HTTP 请求的方法类型为GET
        return minioClient.getPresignedObjectUrl(args);
    }






}
