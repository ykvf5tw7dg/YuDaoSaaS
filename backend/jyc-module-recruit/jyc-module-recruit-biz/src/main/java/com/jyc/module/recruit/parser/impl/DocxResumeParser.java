package com.jyc.module.recruit.parser.impl;

import com.jyc.module.recruit.parser.ResumeFileParser;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * DOCX简历文件解析器
 * 使用Apache POI提取文本内容（包括段落、表格）
 */
@Component
@Slf4j
public class DocxResumeParser implements ResumeFileParser {

    @Override
    public boolean supports(String extension) {
        return "docx".equalsIgnoreCase(extension);
    }

    @Override
    public String parse(MultipartFile file) {
        log.info("开始解析DOCX文件: {}", file.getOriginalFilename());
        try (InputStream inputStream = file.getInputStream();
             XWPFDocument document = new XWPFDocument(inputStream)) {

            StringBuilder content = new StringBuilder();

            // 1. 提取段落文本
            List<XWPFParagraph> paragraphs = document.getParagraphs();
            for (XWPFParagraph paragraph : paragraphs) {
                String text = paragraph.getText();
                if (text != null && !text.trim().isEmpty()) {
                    content.append(text.trim()).append("\n");
                }
            }

            // 2. 提取表格内容（许多简历使用表格组织内容）
            List<XWPFTable> tables = document.getTables();
            for (XWPFTable table : tables) {
                for (XWPFTableRow row : table.getRows()) {
                    for (XWPFTableCell cell : row.getTableCells()) {
                        String cellText = cell.getText();
                        if (cellText != null && !cellText.trim().isEmpty()) {
                            content.append(cellText.trim()).append("\n");
                        }
                    }
                }
            }

            String text = content.toString();
            log.info("DOCX解析完成 - 提取文本长度: {}", text.length());
            return text.trim();

        } catch (IOException e) {
            log.error("DOCX文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("DOCX文件解析失败: " + e.getMessage(), e);
        }
    }

    @Override
    public String parse(String filePath) {
        log.info("开始解析DOCX文件: {}", filePath);
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("文件不存在: " + filePath);
        }

        try (FileInputStream fis = new FileInputStream(file);
             XWPFDocument document = new XWPFDocument(fis)) {

            StringBuilder content = new StringBuilder();

            // 提取段落文本
            List<XWPFParagraph> paragraphs = document.getParagraphs();
            for (XWPFParagraph paragraph : paragraphs) {
                String text = paragraph.getText();
                if (text != null && !text.trim().isEmpty()) {
                    content.append(text.trim()).append("\n");
                }
            }

            // 提取表格内容
            List<XWPFTable> tables = document.getTables();
            for (XWPFTable table : tables) {
                for (XWPFTableRow row : table.getRows()) {
                    for (XWPFTableCell cell : row.getTableCells()) {
                        String cellText = cell.getText();
                        if (cellText != null && !cellText.trim().isEmpty()) {
                            content.append(cellText.trim()).append("\n");
                        }
                    }
                }
            }

            String text = content.toString();
            log.info("DOCX解析完成 - 提取文本长度: {}", text.length());
            return text.trim();

        } catch (IOException e) {
            log.error("DOCX文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("DOCX文件解析失败: " + e.getMessage(), e);
        }
    }
}