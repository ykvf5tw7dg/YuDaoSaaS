package com.jyc.module.recruit.ocr.client;

import com.jyc.module.recruit.ocr.client.dto.OcrResultDTO;
import com.jyc.module.recruit.ocr.enums.OcrChannelEnum;
import lombok.extern.slf4j.Slf4j;

/**
 * 腾讯云OCR客户端
 * TODO: 需要添加腾讯云OCR SDK依赖后完善实现
 */
@Slf4j
public class TencentOcrClient extends AbstractOcrClient {

    @Override
    public OcrResultDTO extractText(byte[] imageBytes) {
        log.warn("腾讯云OCR客户端暂未实现，请添加腾讯云SDK依赖");
        return OcrResultDTO.fail("腾讯云OCR客户端暂未实现");
    }

    @Override
    public String getProviderCode() {
        return OcrChannelEnum.TENCENT.getCode();
    }
}