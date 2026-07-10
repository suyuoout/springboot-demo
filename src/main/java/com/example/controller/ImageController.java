package com.example.controller;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@RestController
@RequestMapping("/file")
public class ImageController {

    /**
     * 图片访问接口
     */
    @GetMapping("/image/{fileName}")
    public ResponseEntity<Resource> image(
            @PathVariable String fileName) {

        try {

            // 你的图片真实存储目录
            File file =
                    new File("D:/java/project/sprringboot-demo/upload/" + fileName);

            if (!file.exists()) {

                return ResponseEntity.notFound().build();
            }

            Resource resource =
                    new FileSystemResource(file);

            return ResponseEntity.ok()

                    // 关键：必须返回 Content-Length
                    .contentLength(file.length())

                    // 关键：必须返回图片类型
                    .contentType(MediaType.IMAGE_JPEG)

                    .body(resource);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }
}