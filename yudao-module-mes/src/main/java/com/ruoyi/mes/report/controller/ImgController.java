package com.ruoyi.mes.report.controller;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.net.MalformedURLException;

/**
 * Created by FanXY on 2024/8/30
 */
@RestController
public class ImgController {

    @GetMapping(value = "/image", produces = MediaType.IMAGE_JPEG_VALUE)
    public ResponseEntity<Resource> getImage() throws MalformedURLException {
        // 图片的本地路径
        String filePath = "D:\\recept\\image\\2024\\08\\29\\7b39e075-5b11-4545-8afb-a87535069149_57685497aef7ad57d776553804c22579.jpg";
        File file = new File(filePath);

        Resource resource = new UrlResource(file.toURI().toURL());

        if (resource.exists() || resource.isReadable()) {
            // 返回图片作为响应
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(resource);
        }
        // 如果文件不存在或不可读，返回错误
        return ResponseEntity.notFound().build();
    }

}
