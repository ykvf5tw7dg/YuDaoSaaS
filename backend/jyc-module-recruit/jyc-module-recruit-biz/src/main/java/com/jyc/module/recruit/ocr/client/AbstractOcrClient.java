package com.jyc.module.recruit.ocr.client;

import com.jyc.module.recruit.ocr.client.dto.OcrResultDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.ImageType;
import org.apache.pdfbox.rendering.PDFRenderer;

import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * OCR客户端抽象基类
 * 提供PDF转图片的通用逻辑（包含图片压缩）
 */
@Slf4j
public abstract class AbstractOcrClient implements OcrClient {

    /**
     * PDF转图片的DPI（分辨率）
     */
    protected static final float PDF_RENDER_DPI = 150f;

    /**
     * 图片压缩后的最大宽度
     */
    protected static final int MAX_IMAGE_WIDTH = 800;

    /**
     * 图片压缩后的最大高度
     */
    protected static final int MAX_IMAGE_HEIGHT = 1200;

    /**
     * JPEG压缩质量（0.7 = 70%）
     */
    protected static final float JPEG_QUALITY = 0.7f;

    @Override
    public OcrResultDTO extractTextFromPdf(byte[] pdfBytes) {
        // 首先尝试直接加载
        PDDocument document = null;
        try {
            document = PDDocument.load(new ByteArrayInputStream(pdfBytes), MemoryUsageSetting.setupMainMemoryOnly());
            return doOcrOnDocument(document, pdfBytes);
        } catch (IOException e) {
            log.warn("PDF直接加载失败: {}，尝试使用临时文件加载", e.getMessage());
            // 备用方式：使用临时文件加载
            try {
                File tempFile = File.createTempFile("ocr_pdf_", ".pdf");
                tempFile.deleteOnExit();
                java.nio.file.Files.write(tempFile.toPath(), pdfBytes);
                document = PDDocument.load(tempFile, MemoryUsageSetting.setupMainMemoryOnly());
                return doOcrOnDocument(document, pdfBytes);
            } catch (IOException ex) {
                log.error("PDF处理失败（备用方式也失败）: {}", ex.getMessage(), ex);
                return OcrResultDTO.fail("PDF处理失败: " + ex.getMessage());
            }
        } finally {
            if (document != null) {
                try {
                    document.close();
                } catch (IOException e) {
                    log.warn("关闭PDF文档失败: {}", e.getMessage());
                }
            }
        }
    }

    /**
     * 对已加载的PDF文档执行OCR识别
     */
    private OcrResultDTO doOcrOnDocument(PDDocument document, byte[] pdfBytes) throws IOException {
        int pageCount = document.getNumberOfPages();
        log.info("PDF共有 {} 页，开始逐页OCR识别", pageCount);

        PDFRenderer renderer = new PDFRenderer(document);
        List<String> pageTexts = new ArrayList<>();

        for (int i = 0; i < pageCount; i++) {
            log.info("正在识别第 {} 页", i + 1);
            // 将PDF页面渲染为图片
            BufferedImage image = renderer.renderImageWithDPI(i, PDF_RENDER_DPI, ImageType.RGB);
            log.debug("第 {} 页原图尺寸: {} x {}", i + 1, image.getWidth(), image.getHeight());

            // 压缩图片
            BufferedImage compressedImage = compressImage(image, MAX_IMAGE_WIDTH, MAX_IMAGE_HEIGHT);

            // 将图片转换为JPEG字节数组（比PNG更小）
            byte[] imageBytes = saveAsJpeg(compressedImage, JPEG_QUALITY);
            log.debug("第 {} 页图片大小: {} bytes", i + 1, imageBytes.length);

            // 调用OCR识别
            OcrResultDTO result = extractText(imageBytes);
            if (result.getSuccess()) {
                pageTexts.add(result.getText());
                log.info("第 {} 页识别完成，文本长度: {}", i + 1, result.getText().length());
            } else {
                log.warn("第 {} 页识别失败: {}", i + 1, result.getErrorMessage());
                pageTexts.add("");  // 失败页添加空字符串
            }
        }

        // 合并所有页面的文本
        String fullText = String.join("\n\n", pageTexts);
        log.info("PDF OCR识别完成，总文本长度: {}", fullText.length());

        return OcrResultDTO.success(fullText, pageCount);
    }

    /**
     * 压缩图片到指定最大尺寸
     */
    protected BufferedImage compressImage(BufferedImage originalImage, int maxWidth, int maxHeight) {
        int originalWidth = originalImage.getWidth();
        int originalHeight = originalImage.getHeight();

        // 如果图片已经小于目标尺寸，不压缩
        if (originalWidth <= maxWidth && originalHeight <= maxHeight) {
            return originalImage;
        }

        double widthRatio = (double) maxWidth / originalWidth;
        double heightRatio = (double) maxHeight / originalHeight;
        double ratio = Math.min(widthRatio, heightRatio);

        int newWidth = (int) (originalWidth * ratio);
        int newHeight = (int) (originalHeight * ratio);

        BufferedImage scaledImage = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = scaledImage.createGraphics();
        try {
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(originalImage, 0, 0, newWidth, newHeight, null);
        } finally {
            g.dispose();
        }

        return scaledImage;
    }

    /**
     * 将图片保存为JPEG格式
     */
    protected byte[] saveAsJpeg(BufferedImage image, float quality) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Iterator<ImageWriter> writers = ImageIO.getImageWritersByFormatName("jpeg");
        if (writers.hasNext()) {
            ImageWriter writer = writers.next();
            ImageWriteParam param = writer.getDefaultWriteParam();
            param.setCompressionMode(ImageWriteParam.MODE_EXPLICIT);
            param.setCompressionQuality(quality);
            writer.setOutput(new MemoryCacheImageOutputStream(baos));
            writer.write(null, new javax.imageio.IIOImage(image, null, null), param);
            writer.dispose();
        } else {
            // 如果没有JPEG writer，使用PNG
            ImageIO.write(image, "PNG", baos);
        }
        return baos.toByteArray();
    }
}