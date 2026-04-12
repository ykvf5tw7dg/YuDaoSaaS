package com.jyc.module.recruit.parser.impl;

import com.jyc.module.recruit.parser.ResumeFileParser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/**
 * TXT简历文件解析器
 * 直接读取文本文件内容
 */
@Component
@Slf4j
public class TxtResumeParser implements ResumeFileParser {

    @Override
    public boolean supports(String extension) {
        return "txt".equalsIgnoreCase(extension);
    }

    @Override
    public String parse(MultipartFile file) {
        log.info("开始解析TXT文件: {}", file.getOriginalFilename());
        try (InputStream inputStream = file.getInputStream()) {
            String text = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            log.info("TXT解析完成 - 提取文本长度: {}", text.length());
            return text.trim();
        } catch (IOException e) {
            log.error("TXT文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("TXT文件解析失败: " + e.getMessage(), e);
        }
    }

    @Override
    public String parse(String filePath) {
        log.info("开始解析TXT文件: {}", filePath);
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("文件不存在: " + filePath);
        }

        try {
            String text = Files.readString(file.toPath(), StandardCharsets.UTF_8);
            log.info("TXT解析完成 - 提取文本长度: {}", text.length());
            return text.trim();
        } catch (IOException e) {
            log.error("TXT文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("TXT文件解析失败: " + e.getMessage(), e);
        }
    }
}