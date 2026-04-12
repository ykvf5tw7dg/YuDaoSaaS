package com.jyc.module.recruit.parser.impl;

import com.jyc.module.recruit.parser.ResumeFileParser;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * DOCX简历文件解析器
 * 使用Apache POI提取文本内容（包括段落、表格、文本框）
 */
@Component
@Slf4j
public class DocxResumeParser implements ResumeFileParser {

    // 命名空间定义
    private static final String NS_W = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";
    private static final String NS_WP = "http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing";
    private static final String NS_A = "http://schemas.openxmlformats.org/drawingml/2006/main";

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

            // 3. 提取文本框内容
            extractTextBoxContent(document, content);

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

            // 提取文本框内容
            extractTextBoxContent(document, content);

            String text = content.toString();
            log.info("DOCX解析完成 - 提取文本长度: {}", text.length());
            return text.trim();

        } catch (IOException e) {
            log.error("DOCX文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("DOCX文件解析失败: " + e.getMessage(), e);
        }
    }

    /**
     * 提取DOCX文档中的文本框内容
     * 直接遍历文档的XML结构查找txbxContent元素
     */
    private void extractTextBoxContent(XWPFDocument document, StringBuilder content) {
        try {
            // 获取文档的底层XML
            XmlObject documentXml = document.getDocument();

            // 使用XmlCursor遍历查找所有文本框内容
            XmlCursor cursor = documentXml.newCursor();

            // 使用XPath查找所有txbxContent元素
            String xpath = "declare namespace a='" + NS_A + "' " +
                           "declare namespace w='" + NS_W + "' " +
                           ".//a:txbxContent";

            cursor.selectPath(xpath);

            int textBoxCount = 0;
            while (cursor.toNextSelection()) {
                textBoxCount++;
                XmlObject txbxContent = cursor.getObject();

                // 提取文本框中的所有文本
                StringBuilder textBoxText = new StringBuilder();
                extractTextFromElement(txbxContent, textBoxText);

                if (textBoxText.length() > 0) {
                    String text = textBoxText.toString().trim();
                    if (!text.isEmpty()) {
                        content.append(text).append("\n");
                        log.debug("提取到文本框 {}: {}", textBoxCount, text);
                    }
                }
            }

            if (textBoxCount > 0) {
                log.info("共提取到 {} 个文本框", textBoxCount);
            }

            cursor.dispose();

        } catch (Exception e) {
            log.warn("提取文本框内容时出现异常: {}", e.getMessage());
        }
    }

    /**
     * 从XML元素中递归提取所有文本内容
     */
    private void extractTextFromElement(XmlObject element, StringBuilder content) {
        XmlCursor cursor = element.newCursor();

        try {
            // 查找所有w:t元素（文本元素）
            String xpath = "declare namespace w='" + NS_W + "' .//w:t";
            cursor.selectPath(xpath);

            while (cursor.toNextSelection()) {
                String text = cursor.getTextValue();
                if (text != null && !text.isEmpty()) {
                    content.append(text);
                }
            }
        } finally {
            cursor.dispose();
        }
    }
}