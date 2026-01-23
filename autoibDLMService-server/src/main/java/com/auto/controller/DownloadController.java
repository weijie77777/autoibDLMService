package com.auto.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.FileInputStream;

/**
 文件下载的后端接口
 */
//@RequestParam("parentPath") String parentPath, @RequestParam("fileName") String fileName
@CrossOrigin
@RestController
@RequestMapping("/download")
public class DownloadController {
    @GetMapping("/{fileName}")
    public ResponseEntity<byte[]> download(HttpServletRequest request,@PathVariable("fileName")String fileName) throws Exception {
        // 以下载G：/test1.txt 文件为例
       FileInputStream is = new FileInputStream("D:/SSM资料库/local/"+fileName);
      //  FileInputStream is = new FileInputStream(parentPath + "/" + fileName);
        byte[] bytes = new byte[is.available()];
        // 一次读取bytes.length个字节 并将读到的字节放入bytes数组中
        is.read(bytes);
        is.close();
        HttpHeaders httpHeaders = new HttpHeaders();
        //URLEncoder.encode(fileName,"UTF-8")
        httpHeaders.add("Content-Disposition", "attachment;filename=" + fileName);
        // 将要下载的文件的字节流返回给浏览器
        ResponseEntity res = new ResponseEntity<byte[]>(bytes, httpHeaders, HttpStatus.OK);
        return res;
    }

}
