package com.auto.controller;

import com.auto.entity.UserImage;
import com.auto.service.UserImageService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
@Slf4j
@RestController
public class UserImageController {

    private final UserImageService userImageService;

    @Autowired
    public UserImageController(UserImageService userImageService) {
        this.userImageService = userImageService;
    }

    @GetMapping("/userImage")
    public Page<UserImage> getUserImagesByUsername(
            @RequestParam String username,
            @RequestParam(defaultValue = "0") long page,
            @RequestParam(defaultValue = "10") long size) {
        log.info("username: {}",  username);
        return userImageService.getByUsername(username,page,size);
    }

    @GetMapping("/userImageDelete")
    public Page<UserImage> deleteUserImageByPath(
            @RequestParam String imagePath,
            @RequestParam(defaultValue = "0") long page,
            @RequestParam(defaultValue = "10") long size) {
        return userImageService.deleteByImagePath(imagePath, page, size);
    }
}