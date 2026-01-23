package com.auto.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/**
 文件上传后端接口
 */
@CrossOrigin
@RestController
public class UploadController {
    @PostMapping("/upload")
    public void upload(@RequestParam("file") MultipartFile file) {
        //表单项的名字
        System.out.println("form定义的name值 = "+file.getName());
        //文件名
        System.out.println("原始文件名 = "+file.getOriginalFilename());
        try {
            // 保存文件到服务器 以保存到本机D盘根目录为例
            file.transferTo(new File("D:\\SSM资料库\\data\\to_NN_all\\"+file.getOriginalFilename()));
            System.out.println("上传成功");
        } catch (Exception e) {
            System.out.println("上传失败");
        }
    }

    @PostMapping("/upload1")
    public void upload1(@RequestParam("file") MultipartFile file) {
        //表单项的名字
        System.out.println("form定义的name值 = "+file.getName());
        //文件名
        System.out.println("原始文件名 = "+file.getOriginalFilename());
        try {
            // 保存文件到服务器 以保存到本机D盘根目录为例
            file.transferTo(new File("D:\\SSM资料库\\data\\cd_no_normalize\\"+file.getOriginalFilename()));
            System.out.println("上传成功");
        } catch (Exception e) {
            System.out.println("上传失败");
        }
    }

    @PostMapping("/upload2")
    public void upload2(@RequestParam("file") MultipartFile file) {
        //表单项的名字
        System.out.println("form定义的name值 = "+file.getName());
        //文件名
        System.out.println("原始文件名 = "+file.getOriginalFilename());
        try {
            // 保存文件到服务器 以保存到本机D盘根目录为例
            file.transferTo(new File("D:\\SSM资料库\\data\\globle_par_csv\\"+file.getOriginalFilename()));
            System.out.println("上传成功");
        } catch (Exception e) {
            System.out.println("上传失败");
        }
    }
    public static void cleanFolder(String folderPath) {
        File folder = new File(folderPath);

        // 检查文件夹是否存在
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("指定的路径不是一个文件夹。");
            return;
        }

        // 获取文件夹中的所有文件和子文件夹
        File[] files = folder.listFiles();

        if (files != null) {
            // 遍历文件夹中的所有文件和子文件夹
            for (File file : files) {
                if (file.isDirectory()) {
                    // 如果是子文件夹，递归调用 cleanFolder() 方法清空子文件夹
                    cleanFolder(file.getAbsolutePath());
                } else {
                    // 如果是文件，直接删除
                    file.delete();
                }
            }
        }
    }
}
