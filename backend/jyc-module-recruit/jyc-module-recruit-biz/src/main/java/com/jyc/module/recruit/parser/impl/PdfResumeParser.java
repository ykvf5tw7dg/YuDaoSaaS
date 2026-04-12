package com.jyc.module.recruit.parser.impl;

import com.jyc.module.recruit.parser.ResumeFileParser;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/**
 * PDF简历文件解析器
 * 使用PDFBox提取文本内容
 */
@Component
@Slf4j
public class PdfResumeParser implements ResumeFileParser {

    @Override
    public boolean supports(String extension) {
        return "pdf".equalsIgnoreCase(extension);
    }

    @Override
    public String parse(MultipartFile file) {
        log.info("开始解析PDF文件: {}", file.getOriginalFilename());
        try (InputStream inputStream = file.getInputStream();
             PDDocument document = Loader.loadPDF(inputStream.readAllBytes())) {

            PDFTextStripper stripper = new PDFTextStripper();
            // 设置提取所有页面的文本
            stripper.setStartPage(1);
            stripper.setEndPage(document.getNumberOfPages());

            String text = stripper.getText(document);
            log.info("PDF解析完成 - 提取文本长度: {}", text.length());
            return text.trim();

        } catch (IOException e) {
            log.error("PDF文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("PDF文件解析失败: " + e.getMessage(), e);
        }
    }

    @Override
    public String parse(String filePath) {
        log.info("开始解析PDF文件: {}", filePath);
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("文件不存在: " + filePath);
        }

        try (PDDocument document = Loader.loadPDF(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setStartPage(1);
            stripper.setEndPage(document.getNumberOfPages());

            String text = stripper.getText(document);
            log.info("PDF解析完成 - 提取文本长度: {}", text.length());
            return text.trim();

        } catch (IOException e) {
            log.error("PDF文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("PDF文件解析失败: " + e.getMessage(), e);
        }
    }
}