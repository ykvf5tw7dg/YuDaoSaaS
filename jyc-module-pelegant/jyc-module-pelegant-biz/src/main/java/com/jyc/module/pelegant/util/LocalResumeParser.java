package com.jyc.module.pelegant.util;

import org.apache.commons.io.IOUtils;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;

@Component
public class LocalResumeParser {

    public String parseResume(InputStream inputStream, String contentType) throws IOException {
        String text = extractText(inputStream, contentType);
        return text;
    }

    private String extractText(InputStream inputStream, String contentType) throws IOException {
        if (contentType.equals("application/pdf")) {
            try (PDDocument document = Loader.loadPDF(IOUtils.toByteArray(inputStream))) {
                PDFTextStripper stripper = new PDFTextStripper();
                return stripper.getText(document);
            }
        } else if (contentType.startsWith("application/msword") ||
                  contentType.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
            try (XWPFDocument doc = new XWPFDocument(inputStream)) {
                XWPFWordExtractor extractor = new XWPFWordExtractor(doc);
                return extractor.getText();
            }
        }
        throw new IOException("不支持的文档类型: " + contentType);
    }
}
