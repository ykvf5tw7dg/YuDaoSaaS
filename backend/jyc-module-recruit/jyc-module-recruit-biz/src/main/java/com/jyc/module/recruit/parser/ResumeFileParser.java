package com.jyc.module.recruit.parser;

import org.springframework.web.multipart.MultipartFile;

/**
 * 简历文件解析器接口
 */
public interface ResumeFileParser {

    /**
     * 判断是否支持该文件类型
     * @param extension 文件扩展名（如：pdf, docx, txt）
     * @return 是否支持
     */
    boolean supports(String extension);

    /**
     * 解析文件内容，提取文本
     * @param file 上传的文件
     * @return 提取的文本内容
     */
    String parse(MultipartFile file);

    /**
     * 解析文件内容，从文件路径提取文本
     * @param filePath 文件路径
     * @return 提取的文本内容
     */
    String parse(String filePath);
}