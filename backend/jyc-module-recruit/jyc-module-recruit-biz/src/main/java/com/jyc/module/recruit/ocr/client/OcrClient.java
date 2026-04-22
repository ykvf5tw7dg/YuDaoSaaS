package com.jyc.module.recruit.ocr.client;

import com.jyc.module.recruit.ocr.client.dto.OcrResultDTO;

/**
 * OCR客户端接口
 */
public interface OcrClient {

    /**
     * 从图片字节数据提取文字
     * @param imageBytes 图片数据
     * @return OCR结果
     */
    OcrResultDTO extractText(byte[] imageBytes);

    /**
     * 从PDF文件提取文字（自动将每页转为图片后识别）
     * @param pdfBytes PDF数据
     * @return OCR结果
     */
    OcrResultDTO extractTextFromPdf(byte[] pdfBytes);

    /**
     * 获取提供商编码
     * @return 提供商编码
     */
    String getProviderCode();
}