package com.jichi.oss.controller;

import com.jichi.oss.entity.Result;
import com.jichi.oss.service.FileService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

@RestController
public class FileController {

    @Resource
    private FileService fileService;


    @GetMapping("/getFirstBucketName")
    public String getFirstBucketName(){
        List<String> allBucket = fileService.getAllBucket();
        String bucketName = allBucket.get(0);
        return bucketName;
    }

    @PostMapping("/upload")
    public Result<String> uploadFile(MultipartFile multipartFile, String bucketName, String objectName){
       return Result.ok(fileService.uploadFile(multipartFile,bucketName,objectName));
    }
}
