package com.jyc.module.recruit.util;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import lombok.extern.slf4j.Slf4j;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * 二维码生成工具类
 * 使用 ZXing 库生成二维码图片
 */
@Slf4j
public class QrcodeUtil {

    /**
     * 生成二维码图片
     *
     * @param content   二维码内容（URL或文本）
     * @param width     二维码宽度（像素）
     * @param height    二维码高度（像素）
     * @return BufferedImage 二维码图片
     */
    public static BufferedImage generateQrcode(String content, int width, int height) {
        return generateQrcode(content, width, height, ErrorCorrectionLevel.H);
    }

    /**
     * 生成二维码图片（指定纠错级别）
     *
     * @param content           二维码内容
     * @param width             二维码宽度
     * @param height            二维码高度
     * @param errorCorrection   纠错级别（L/M/Q/H）
     * @return BufferedImage 二维码图片
     */
    public static BufferedImage generateQrcode(String content, int width, int height, ErrorCorrectionLevel errorCorrection) {
        if (content == null || content.isEmpty()) {
            log.warn("二维码内容为空，无法生成");
            return null;
        }

        try {
            // 设置二维码参数
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.ERROR_CORRECTION, errorCorrection); // 纠错级别
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");           // 字符编码
            hints.put(EncodeHintType.MARGIN, 1);                         // 边距

            // 生成二维码矩阵
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(content, BarcodeFormat.QR_CODE, width, height, hints);

            // 转换为图片
            BufferedImage image = MatrixToImageWriter.toBufferedImage(bitMatrix);
            log.info("二维码生成成功 - 内容长度: {}, 尺寸: {}x{}", content.length(), width, height);

            return image;

        } catch (WriterException e) {
            log.error("二维码生成失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 生成二维码并转换为字节数组（PNG格式）
     *
     * @param content   二维码内容
     * @param width     二维码宽度
     * @param height    二维码高度
     * @return byte[] 图片字节数组
     */
    public static byte[] generateQrcodeAsBytes(String content, int width, int height) {
        if (content == null || content.isEmpty()) {
            log.warn("二维码内容为空，无法生成");
            return null;
        }

        try {
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
            hints.put(EncodeHintType.MARGIN, 1);

            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(content, BarcodeFormat.QR_CODE, width, height, hints);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", baos);
            return baos.toByteArray();

        } catch (WriterException | IOException e) {
            log.error("二维码生成失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 生成白色背景、黑色二维码点的图片（默认样式）
     *
     * @param content   二维码内容
     * @param width     二维码宽度
     * @param height    二维码高度
     * @return BufferedImage 二维码图片
     */
    public static BufferedImage generateQrcodeWithDefaultColors(String content, int width, int height) {
        return generateQrcode(content, width, height);
    }
}