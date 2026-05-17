package com.jyc.module.recruit.parser.impl;

import com.jyc.module.recruit.ocr.client.OcrClient;
import com.jyc.module.recruit.ocr.client.dto.OcrResultDTO;
import com.jyc.module.recruit.parser.ResumeFileParser;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/**
 * PDF简历文件解析器
 * 使用PDFBox提取文本内容，对于图片型PDF自动启用OCR识别
 */
@Component
@Slf4j
public class PdfResumeParser implements ResumeFileParser {

    /**
     * OCR客户端（可选注入，仅在ocr.enabled=true时存在）
     */
    @Autowired(required = false)
    private OcrClient ocrClient;

    /**
     * 触发OCR的最小文本长度阈值
     * 如果PDFBox提取的文本长度小于此值，则认为是图片型PDF
     */
    private static final int OCR_THRESHOLD = 50;

    @Override
    public boolean supports(String extension) {
        return "pdf".equalsIgnoreCase(extension);
    }

    @Override
    public String parse(MultipartFile file) {
        log.info("开始解析PDF文件: {}", file.getOriginalFilename());

        byte[] pdfBytes;
        try {
            pdfBytes = file.getBytes();
        } catch (IOException e) {
            throw new RuntimeException("读取PDF文件失败: " + e.getMessage(), e);
        }

        return parsePdfBytes(pdfBytes, file.getOriginalFilename());
    }

    @Override
    public String parse(String filePath) {
        log.info("开始解析PDF文件: {}", filePath);
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("文件不存在: " + filePath);
        }

        try {
            byte[] pdfBytes = java.nio.file.Files.readAllBytes(file.toPath());
            return parsePdfBytes(pdfBytes, filePath);
        } catch (IOException e) {
            throw new RuntimeException("读取PDF文件失败: " + e.getMessage(), e);
        }
    }

    /**
     * 解析PDF字节数据
     * 先尝试PDFBox提取，如果文本过短则使用OCR
     */
    private String parsePdfBytes(byte[] pdfBytes, String fileName) {
        // 1. 先用PDFBox尝试提取文本
        String text = extractWithPdfBox(pdfBytes);
        log.info("PDFBox提取文本长度: {}", text.length());

        // 2. 如果文本过短，可能是图片型PDF，启用OCR
        if (text.length() < OCR_THRESHOLD) {
            log.info("PDF文本过短(< {} 字符)，判定为图片型PDF", OCR_THRESHOLD);

            if (ocrClient != null) {
                log.info("启用OCR识别: {}", fileName);
                OcrResultDTO ocrResult = ocrClient.extractTextFromPdf(pdfBytes);

                if (ocrResult.getSuccess() && ocrResult.getText() != null) {
                    log.info("OCR识别成功，提取文本长度: {}", ocrResult.getText().length());
                    return ocrResult.getText();
                } else {
                    log.warn("OCR识别失败: {}", ocrResult.getErrorMessage());
                    // OCR失败时返回PDFBox提取的结果（即使很短）
                    return text;
                }
            } else {
                log.warn("OCR服务未启用(ocr.enabled=false)，无法识别图片型PDF");
                return text;
            }
        }

        // 3. PDFBox成功提取足够文本，直接返回
        log.info("PDF解析完成 - 提取文本长度: {}", text.length());
        return text;
    }

    /**
     * 使用PDFBox提取文本
     * 使用MemoryUsageSetting增加容错性，处理非标准PDF格式
     */
    private String extractWithPdfBox(byte[] pdfBytes) {
        try (InputStream inputStream = new java.io.ByteArrayInputStream(pdfBytes);
             PDDocument document = PDDocument.load(inputStream, MemoryUsageSetting.setupMainMemoryOnly())) {

            PDFTextStripper stripper = new PDFTextStripper();
            stripper.setStartPage(1);
            stripper.setEndPage(document.getNumberOfPages());

            String text = stripper.getText(document);
            return text != null ? text.trim() : "";

        } catch (IOException e) {
            log.error("PDFBox提取文本失败: {}，尝试使用备用加载方式", e.getMessage());
            // 备用方式：使用临时文件加载（对某些非标准PDF更宽容）
            return extractWithPdfBoxFallback(pdfBytes);
        }
    }

    /**
     * 备用PDF加载方式（使用临时文件）
     * 对某些非标准格式的PDF文件更宽容
     */
    private String extractWithPdfBoxFallback(byte[] pdfBytes) {
        try {
            // 写入临时文件
            File tempFile = File.createTempFile("resume_pdf_", ".pdf");
            tempFile.deleteOnExit();
            java.nio.file.Files.write(tempFile.toPath(), pdfBytes);

            try (PDDocument document = PDDocument.load(tempFile, MemoryUsageSetting.setupMainMemoryOnly())) {
                PDFTextStripper stripper = new PDFTextStripper();
                stripper.setStartPage(1);
                stripper.setEndPage(document.getNumberOfPages());

                String text = stripper.getText(document);
                return text != null ? text.trim() : "";
            }
        } catch (IOException e) {
            log.error("备用PDF加载方式也失败: {}", e.getMessage(), e);
            return "";
        }
    }
}