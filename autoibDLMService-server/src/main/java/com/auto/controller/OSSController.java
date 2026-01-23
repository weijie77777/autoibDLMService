package com.auto.controller;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.UUID;

@RestController
@CrossOrigin
@Slf4j
public class OSSController {

//    @Value("${aliyun.oss.endpoint}")
//    private String endpoint;
//
//    @Value("${aliyun.oss.accessKeyId}")
//    private String accessKeyId;
//
//    @Value("${aliyun.oss.accessKeySecret}")
//    private String accessKeySecret;
//
//    @Value("${aliyun.oss.bucketName}")
//    private String bucketName;
//
//    @GetMapping("/uploadimage")
    public String uploadImage() {
        // 指定固定的本地图片文件路径
        String localFilePath = "D:\\SSM资料库\\reggie\\src\\main\\resources\\backend\\imgs\\local.png";

        // 检查文件是否存在
        File file = new File(localFilePath);
        if (!file.exists()) {
            return "本地文件不存在";
        }

        // 生成唯一标识符
        String uuid = UUID.randomUUID().toString().replace("-", "");
        // 获取文件名
        String originalFilename = file.getName();
        // 构建存储路径，这里可以根据需求自定义
        String remoteFilePath = "images/" + uuid + "_" + originalFilename;

        // 创建OSSClient对象
//        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);
//        try {
//            // 上传文件
//            ossClient.putObject(bucketName, remoteFilePath, new FileInputStream(file));
//            // 获取图片URL
//            String imageUrl = "http://" + bucketName + "." + endpoint + "/" + remoteFilePath;
//            System.out.println(imageUrl);
//            return imageUrl;
//        } catch (IOException e) {
//            e.printStackTrace();
//            return "上传失败: " + e.getMessage();
//        } finally {
//            // 关闭OSSClient
//            ossClient.shutdown();
//        }
        return "上传成功";
    }
}
