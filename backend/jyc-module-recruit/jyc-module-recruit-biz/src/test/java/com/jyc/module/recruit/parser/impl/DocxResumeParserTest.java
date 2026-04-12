package com.jyc.module.recruit.parser.impl;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.xmlbeans.XmlCursor;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

/**
 * DocxResumeParser 单元测试
 */
class DocxResumeParserTest {

    private final DocxResumeParser parser = new DocxResumeParser();

    /**
     * 测试解析实际DOCX文件
     * 请将测试文件放在 src/test/resources/ 目录下，或指定文件路径
     */
    @Test
    void testParseRealDocxFile() throws Exception {
        // 尝试从测试资源目录加载文件
        Path testFile = Paths.get("src/test/resources/test_resume.docx");
        if (!Files.exists(testFile)) {
            System.out.println("测试文件不存在: " + testFile);
            System.out.println("请将包含文本框的DOCX简历文件放入该路径进行测试");
            return;
        }

        String content = parser.parse(testFile.toString());
        System.out.println("===== 解析结果 =====");
        System.out.println(content);
        System.out.println("===== 解析结果长度: " + content.length() + " =====");

        assertNotNull(content);
        assertFalse(content.isEmpty(), "解析结果不应为空");
    }

    /**
     * 测试文本框提取 - 使用用户指定的文件路径
     */
    @Test
    void testTextBoxExtractionWithCustomFile() throws Exception {
        // 用户可以修改此路径来测试自己的文件
        String filePath = "/Users/liuqingen/Documents/春招简历.docx";

        Path testFile = Paths.get(filePath);
        if (!Files.exists(testFile)) {
            System.out.println("自定义测试文件不存在: " + filePath);
            return;
        }

        String content = parser.parse(filePath);
        System.out.println("===== 自定义文件解析结果 =====");
        System.out.println(content);
        System.out.println("===== 解析结果长度: " + content.length() + " =====");

        assertNotNull(content);
    }

    /**
     * 直接测试文档XML结构，查看文本框内容
     */
    @Test
    void testInspectDocxStructure() throws Exception {
        String filePath = "/Users/liuqingen/Documents/春招简历.docx";

        Path testFile = Paths.get(filePath);
        if (!Files.exists(testFile)) {
            System.out.println("测试文件不存在: " + filePath);
            return;
        }

        try (InputStream fis = new FileInputStream(filePath);
             XWPFDocument document = new XWPFDocument(fis)) {

            System.out.println("===== 文档结构分析 =====");

            // 1. 检查段落
            System.out.println("\n--- 段落内容 ---");
            for (XWPFParagraph para : document.getParagraphs()) {
                String text = para.getText();
                if (text != null && !text.trim().isEmpty()) {
                    System.out.println("段落: " + text.trim());
                }
            }

            // 2. 检查表格
            System.out.println("\n--- 表格内容 ---");
            for (var table : document.getTables()) {
                for (var row : table.getRows()) {
                    for (var cell : row.getTableCells()) {
                        String cellText = cell.getText();
                        if (cellText != null && !cellText.trim().isEmpty()) {
                            System.out.println("表格单元格: " + cellText.trim());
                        }
                    }
                }
            }

            // 3. 检查底层XML中的文本框
            System.out.println("\n--- 检查XML结构中的文本框 ---");
            XmlCursor cursor = document.getDocument().newCursor();

            // 尝试不同的XPath查询方式
            String[] xpathQueries = {
                "declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' .//a:txbxContent",
                "declare namespace w='http://schemas.openxmlformats.org/wordprocessingml/2006/main' .//w:txbxContent",
                ".//*[local-name()='txbxContent']"
            };

            for (String xpath : xpathQueries) {
                System.out.println("\n尝试XPath: " + xpath);
                cursor.selectPath(xpath);
                int count = 0;
                while (cursor.toNextSelection()) {
                    count++;
                    System.out.println("找到文本框 #" + count);
                    // 打印XML内容
                    System.out.println("XML片段: " + cursor.getObject().xmlText());
                }
                if (count == 0) {
                    System.out.println("未找到匹配元素");
                }
            }

            cursor.dispose();

            // 4. 遍历所有子元素查找文本框
            System.out.println("\n--- 深度遍历查找文本框 ---");
            inspectAllElements(document.getDocument().newCursor(), "");

            System.out.println("\n===== 结构分析完成 =====");
        }
    }

    /**
     * 递归遍历所有XML元素
     */
    private void inspectAllElements(XmlCursor cursor, String indent) {
        cursor.toStartDoc();

        while (cursor.toNextToken() != XmlCursor.TokenType.END) {
            if (cursor.currentTokenType() == XmlCursor.TokenType.START) {
                String localName = cursor.getName().getLocalPart();
                String namespace = cursor.getName().getNamespaceURI();

                // 如果是文本框相关元素，打印详细信息
                if (localName.contains("txbx") || localName.contains("text") ||
                    localName.contains("drawing") || localName.contains("textbox")) {
                    System.out.println(indent + "元素: " + localName + " (namespace: " + namespace + ")");

                    // 获取文本内容
                    String text = cursor.getTextValue();
                    if (text != null && !text.trim().isEmpty()) {
                        System.out.println(indent + "  内容: " + text.trim());
                    }
                }

                // 进入子元素
                cursor.push();
                inspectAllElements(cursor, indent + "  ");
                cursor.pop();
            }
        }
    }
}