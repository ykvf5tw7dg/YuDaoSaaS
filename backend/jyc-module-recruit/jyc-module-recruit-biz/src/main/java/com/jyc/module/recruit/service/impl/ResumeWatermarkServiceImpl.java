package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import com.jyc.module.recruit.service.ResumeWatermarkService;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.graphics.state.PDExtendedGraphicsState;
import org.apache.pdfbox.util.Matrix;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 简历水印服务实现
 * 使用PDFBox添加水印
 */
@Slf4j
@Service
public class ResumeWatermarkServiceImpl implements ResumeWatermarkService {

    private static final String WATERMARK_TEXT = "乔杨职业";
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // 系统字体路径（按优先级排序）
    private static final String[] SYSTEM_FONT_PATHS = {
            // macOS - Arial Unicode 支持中文
            "/System/Library/Fonts/Supplemental/Arial Unicode.ttf",
            // Linux
            "/usr/share/fonts/truetype/noto/NotoSansCJK-Regular.ttc",
            "/usr/share/fonts/chinese/simhei.ttf",
            "/usr/share/fonts/truetype/wqy/wqy-microhei.ttf",
            // Windows
            "C:/Windows/Fonts/simhei.ttf",
            "C:/Windows/Fonts/msyh.ttc"
    };

    // 缓存字体字节数据
    private byte[] fontBytesCache = null;

    @Override
    public byte[] addWatermark(byte[] pdfBytes) {
        try (PDDocument document = PDDocument.load(pdfBytes)) {
            // 加载字体
            PDType0Font font = loadFont(document);

            String timeText = LocalDateTime.now().format(TIME_FORMATTER);

            for (PDPage page : document.getPages()) {
                addWatermarkToPage(document, page, font, timeText);
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();

        } catch (IOException e) {
            log.error("添加水印失败: {}", e.getMessage(), e);
            throw new ServiceException(500, "添加水印失败: " + e.getMessage());
        }
    }

    /**
     * 加载字体（使用系统字体）
     */
    private PDType0Font loadFont(PDDocument document) throws IOException {
        // 如果已缓存，直接使用
        if (fontBytesCache != null) {
            return PDType0Font.load(document, new ByteArrayInputStream(fontBytesCache));
        }

        // 尝试加载系统字体
        for (String systemPath : SYSTEM_FONT_PATHS) {
            File fontFile = new File(systemPath);
            if (fontFile.exists() && fontFile.canRead()) {
                try {
                    fontBytesCache = java.nio.file.Files.readAllBytes(fontFile.toPath());
                    log.info("加载系统字体成功: {}", systemPath);
                    return PDType0Font.load(document, new ByteArrayInputStream(fontBytesCache));
                } catch (IOException e) {
                    log.warn("系统字体加载失败 {}: {}", systemPath, e.getMessage());
                    fontBytesCache = null;
                }
            }
        }

        // 没有可用字体，使用默认字体（中文可能显示异常）
        log.warn("未找到可用中文字体，水印中文可能显示异常");
        return null;
    }

    /**
     * 为单个页面添加水印
     */
    private void addWatermarkToPage(PDDocument document, PDPage page, PDType0Font font, String timeText) throws IOException {
        PDRectangle mediaBox = page.getMediaBox();
        float pageWidth = mediaBox.getWidth();
        float pageHeight = mediaBox.getHeight();

        // 使用APPEND模式（原生PDF可能有白色背景层，PREPEND的水印会被覆盖）
        PDPageContentStream contentStream = new PDPageContentStream(
                document, page, PDPageContentStream.AppendMode.APPEND, true, true);

        // 设置透明度（25%不透明度），水印可见但不遮挡文字
        PDExtendedGraphicsState graphicsState = new PDExtendedGraphicsState();
        graphicsState.setNonStrokingAlphaConstant(0.25f);
        graphicsState.setStrokingAlphaConstant(0.25f);
        contentStream.setGraphicsStateParameters(graphicsState);

        // 设置水印颜色（浅灰色）
        contentStream.setNonStrokingColor(new Color(180, 180, 180));

        // 在页面上绘制多个水印（防止裁剪）
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 3; col++) {
                float x = pageWidth * (col + 1) / 4;
                float y = pageHeight * (row + 1) / 6;

                // 主水印文本（字号减小）
                addTextWatermark(contentStream, font, WATERMARK_TEXT, 24, x, y);

                // 时间戳（更小字体，偏移下方）
                addTextWatermark(contentStream, font, timeText, 10, x, y - 30);
            }
        }

        contentStream.close();
    }

    /**
     * 添加文本水印（45度倾斜）
     */
    private void addTextWatermark(PDPageContentStream contentStream, PDType0Font font,
                                   String text, float fontSize, float x, float y) throws IOException {
        contentStream.beginText();

        // 设置字体
        if (font != null) {
            contentStream.setFont(font, fontSize);
        } else {
            // 使用默认字体（不支持中文）
            contentStream.setFont(org.apache.pdfbox.pdmodel.font.PDType1Font.HELVETICA, fontSize);
        }

        // 45度倾斜
        double angle = Math.PI / 4;
        contentStream.setTextMatrix(Matrix.getRotateInstance((float) angle, x, y));
        contentStream.showText(text);
        contentStream.endText();
    }
}