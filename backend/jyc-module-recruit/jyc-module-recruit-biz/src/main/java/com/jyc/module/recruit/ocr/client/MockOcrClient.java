package com.jyc.module.recruit.ocr.client;

import com.jyc.module.recruit.ocr.client.dto.OcrResultDTO;
import com.jyc.module.recruit.ocr.enums.OcrChannelEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * Mock OCR客户端
 * 用于测试环境，不调用真实API
 */
@Slf4j
public class MockOcrClient extends AbstractOcrClient {

    @Override
    public OcrResultDTO extractText(byte[] imageBytes) {
        log.info("[MockOCR] 模拟OCR识别，图片大小: {} bytes", imageBytes.length);
        // 返回模拟文本
        return OcrResultDTO.success("这是一段模拟的OCR识别文本，用于测试环境验证功能。");
    }

    @Override
    public String getProviderCode() {
        return OcrChannelEnum.MOCK.getCode();
    }
}