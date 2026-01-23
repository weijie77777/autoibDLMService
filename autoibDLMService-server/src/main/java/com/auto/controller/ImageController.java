package com.auto.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImageController {
    @GetMapping("/image")
    public String getImageUrl() {
        // 返回生成的图片的URL
        return "/plot.png";
    }
}