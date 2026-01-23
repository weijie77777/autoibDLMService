package com.auto.service;

import com.auto.entity.UserImage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;


public interface UserImageService extends IService<UserImage> {
    //List<UserImage> getByUsername(String username);
    Page<UserImage> getByUsername(String username, long current, long size); // 新增的方法，支持分页查询
    // 根据图片路径删除记录，并返回删除后的分页结果
    Page<UserImage> deleteByImagePath(String imagePath, long current, long size);
}
