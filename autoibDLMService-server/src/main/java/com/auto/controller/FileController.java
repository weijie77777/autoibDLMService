package com.auto.controller;



import com.auto.util.FileUtils;
import com.auto.vo.FileVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 获取上传的文件 接口
 */
@CrossOrigin
@Slf4j
@RestController
@RequestMapping("/fileList")
public class FileController {
    //用于获取某一目录下的所有文件
    @GetMapping("/{pageNum}/{pageSize}")
    public Map<String, Object> fileList(@RequestParam("parentPath") String parentPath,
                                        @PathVariable("pageNum") Integer pageNum,
                                        @PathVariable("pageSize") Integer pageSize){
        Map<String,Object> map = new HashMap<>();
        List<FileVo> files = FileUtils.files(parentPath);
        //获取记录的总记录条数
        map.put("size",files.size());
        //实现数据的分页
        //开始索引与结束索引
        int startIdx=(pageNum-1)*pageSize;
        //索引越界
        int endIdx=pageNum*pageSize;
        if(endIdx>files.size()){
            endIdx=files.size();
        }
        files=files.subList(startIdx,endIdx);
        map.put("data",files);
        return map;
    }


}
