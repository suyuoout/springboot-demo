package com.example.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletOutputStream;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.io.FileInputStream;

@RestController
@RequestMapping("/file")
public class FileController {


    @PostMapping("/upload")
    public Object upload(
            @RequestParam("file") MultipartFile file
    ) throws IOException {

        // 获取原文件名
        String originalFilename = file.getOriginalFilename();

        // 生成唯一文件名
        String fileName = UUID.randomUUID() + "_" + originalFilename;

        // 文件保存路径
        String uploadPath = System.getProperty("user.dir") + "/upload/";

        // 创建目录
        File dir = new File(uploadPath);

        if(!dir.exists()){
            dir.mkdirs();
        }

        // 保存文件
        File saveFile = new File(uploadPath + fileName);

        file.transferTo(saveFile);

        // 返回结果
        Map<String,Object> map = new HashMap<>();

        map.put("msg","上传成功");

        map.put("url",fileName);

        return map;
    }
    @GetMapping("/{fileName}")
    public void getImage(
            @PathVariable String fileName,
            HttpServletResponse response
    ) throws Exception {

        if (fileName == null || fileName.equals("null")) {
            response.setStatus(404);
            return;
        }

        String path = System.getProperty("user.dir") + "/upload/";

        File file = new File(path + fileName);

        if (!file.exists()) {
            response.setStatus(404);
            return;
        }

        FileInputStream fis = new FileInputStream(file);

        ServletOutputStream os = response.getOutputStream();

        byte[] buffer = new byte[1024];

        int len;

        while ((len = fis.read(buffer)) != -1){
            os.write(buffer,0,len);
        }

        fis.close();
        os.close();
    }

}