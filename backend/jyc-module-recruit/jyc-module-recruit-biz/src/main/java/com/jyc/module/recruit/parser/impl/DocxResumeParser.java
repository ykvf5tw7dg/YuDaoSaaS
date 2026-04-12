package com.jyc.module.recruit.parser.impl;

import com.jyc.module.recruit.parser.ResumeFileParser;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.apache.xmlbeans.XmlCursor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * DOCX简历文件解析器
 * 使用Apache POI提取文本内容（包括段落、表格、文本框）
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

            ParseResult result = parseDocument(document);

            log.info("DOCX解析完成 - 提取文本长度: {}", result.fullContent.length());
            return result.fullContent.trim();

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

            ParseResult result = parseDocument(document);

            log.info("DOCX解析完成 - 提取文本长度: {}", result.fullContent.length());
            return result.fullContent.trim();

        } catch (IOException e) {
            log.error("DOCX文件解析失败: {}", e.getMessage(), e);
            throw new RuntimeException("DOCX文件解析失败: " + e.getMessage(), e);
        }
    }

    /**
     * 解析文档内容
     */
    private ParseResult parseDocument(XWPFDocument document) {
        StringBuilder textBoxContent = new StringBuilder();
        StringBuilder mainContent = new StringBuilder();
        Set<String> seenContent = new HashSet<>();

        // 1. 先提取文本框内容（基本信息通常在文本框中）
        extractTextBoxContentByTraversal(document, textBoxContent, seenContent);

        // 2. 提取段落文本
        List<XWPFParagraph> paragraphs = document.getParagraphs();
        for (XWPFParagraph paragraph : paragraphs) {
            String text = paragraph.getText();
            if (text != null && !text.trim().isEmpty()) {
                String trimmed = text.trim();
                if (!seenContent.contains(trimmed)) {
                    mainContent.append(trimmed).append("\n");
                    seenContent.add(trimmed);
                }
            }
        }

        // 3. 提取表格内容
        List<XWPFTable> tables = document.getTables();
        for (XWPFTable table : tables) {
            for (XWPFTableRow row : table.getRows()) {
                for (XWPFTableCell cell : row.getTableCells()) {
                    String cellText = cell.getText();
                    if (cellText != null && !cellText.trim().isEmpty()) {
                        String trimmed = cellText.trim();
                        if (!seenContent.contains(trimmed)) {
                            mainContent.append(trimmed).append("\n");
                            seenContent.add(trimmed);
                        }
                    }
                }
            }
        }

        // 组合内容：文本框优先（基本信息），然后是主内容
        StringBuilder fullContent = new StringBuilder();
        if (textBoxContent.length() > 0) {
            fullContent.append(textBoxContent);
        }
        if (mainContent.length() > 0) {
            fullContent.append(mainContent);
        }

        return new ParseResult(fullContent.toString());
    }

    /**
     * 解析结果
     */
    private static class ParseResult {
        final String fullContent;
        ParseResult(String fullContent) {
            this.fullContent = fullContent;
        }
    }

    /**
     * 通过直接遍历XML结构提取文本框内容
     */
    private void extractTextBoxContentByTraversal(XWPFDocument document, StringBuilder content, Set<String> seenContent) {
        try {
            XmlCursor cursor = document.getDocument().newCursor();
            traverseXmlForTextBoxes(cursor, content, seenContent);
            cursor.dispose();
        } catch (Exception e) {
            log.warn("遍历XML提取文本框时出错: {}", e.getMessage());
        }
    }

    /**
     * 递归遍历XML节点查找文本框内容
     */
    private void traverseXmlForTextBoxes(XmlCursor cursor, StringBuilder content, Set<String> seenContent) {
        cursor.push();

        try {
            if (cursor.toFirstChild()) {
                do {
                    String localName = cursor.getName().getLocalPart();

                    if ("txbxContent".equals(localName)) {
                        // 进入文本框，提取其中的所有文本
                        StringBuilder textBoxText = new StringBuilder();
                        extractAllTextInElement(cursor, textBoxText);

                        String text = textBoxText.toString().trim();
                        if (!text.isEmpty() && !seenContent.contains(text)) {
                            content.append(text).append("\n");
                            seenContent.add(text);
                            log.debug("提取到文本框内容: {}", text);
                        }
                    } else {
                        // 继续递归遍历子元素
                        traverseXmlForTextBoxes(cursor, content, seenContent);
                    }
                } while (cursor.toNextSibling());
            }
        } finally {
            cursor.pop();
        }
    }

    /**
     * 从指定元素中提取所有w:t文本节点的内容
     */
    private void extractAllTextInElement(XmlCursor parentCursor, StringBuilder content) {
        parentCursor.push();

        try {
            if (parentCursor.toFirstChild()) {
                do {
                    String localName = parentCursor.getName().getLocalPart();

                    if ("t".equals(localName)) {
                        String text = parentCursor.getTextValue();
                        if (text != null && !text.isEmpty()) {
                            content.append(text);
                        }
                    } else if ("tab".equals(localName)) {
                        content.append(" ");
                    } else if ("br".equals(localName)) {
                        content.append("\n");
                    } else if ("p".equals(localName)) {
                        // 段落结束，添加换行
                        StringBuilder paraText = new StringBuilder();
                        extractAllTextInElement(parentCursor, paraText);
                        if (paraText.length() > 0) {
                            content.append(paraText).append("\n");
                        }
                    } else {
                        // 递归进入其他子元素
                        extractAllTextInElement(parentCursor, content);
                    }
                } while (parentCursor.toNextSibling());
            }
        } finally {
            parentCursor.pop();
        }
    }
}