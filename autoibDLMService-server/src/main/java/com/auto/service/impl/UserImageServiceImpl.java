package com.auto.service.impl;

import com.auto.entity.UserImage;
import com.auto.mapper.UserImageMapper;
import com.auto.service.UserImageService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.springframework.stereotype.Service;

//直接使用mybatisplus提供的使用规范
@Service
public class UserImageServiceImpl extends ServiceImpl<UserImageMapper, UserImage> implements UserImageService {


    @Override
    public Page<UserImage> getByUsername(String username, long current, long size) {
        QueryWrapper<UserImage> wrapper = new QueryWrapper<>();
        wrapper.eq("username", username);
        Page<UserImage> page = new Page<>(current, size);
        return baseMapper.selectPage(page, wrapper);
    }
    @Override
    public Page<UserImage> deleteByImagePath(String imagePath, long current, long size) {
        // 删除记录
        baseMapper.delete(new QueryWrapper<UserImage>().eq("image_path", imagePath));
        // 重新查询分页数据
        Page<UserImage> page = new Page<>(current, size);
        QueryWrapper<UserImage> wrapper = new QueryWrapper<>();
        return baseMapper.selectPage(page, wrapper);
    }

}
