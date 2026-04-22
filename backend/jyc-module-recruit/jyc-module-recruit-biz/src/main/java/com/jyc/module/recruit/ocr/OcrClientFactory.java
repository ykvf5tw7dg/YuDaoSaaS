package com.jyc.module.recruit.ocr;

import com.jyc.module.recruit.ocr.client.AliyunOcrClient;
import com.jyc.module.recruit.ocr.client.MockOcrClient;
import com.jyc.module.recruit.ocr.client.OcrClient;
import com.jyc.module.recruit.ocr.client.TencentOcrClient;
import com.jyc.module.recruit.ocr.enums.OcrChannelEnum;
import com.jyc.module.recruit.ocr.property.OcrProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.Assert;

/**
 * OCR客户端工厂
 */
@Slf4j
public class OcrClientFactory {

    /**
     * 根据配置创建OCR客户端
     */
    public static OcrClient createOcrClient(OcrProperties properties) {
        String providerCode = properties.getProvider();
        OcrChannelEnum channelEnum = OcrChannelEnum.getByCode(providerCode);
        Assert.notNull(channelEnum, String.format("OCR提供商类型(%s) 不支持", providerCode));

        log.info("创建OCR客户端，提供商: {}", channelEnum.getName());

        try {
            switch (channelEnum) {
                case ALIYUN:
                    return new AliyunOcrClient(properties.getAliyun());
                case TENCENT:
                    return new TencentOcrClient();  // 暂不支持，返回空实现
                case MOCK:
                    return new MockOcrClient();
                default:
                    throw new IllegalArgumentException("未知的OCR提供商: " + providerCode);
            }
        } catch (Exception e) {
            log.error("创建OCR客户端失败: {}", e.getMessage(), e);
            throw new RuntimeException("创建OCR客户端失败: " + e.getMessage(), e);
        }
    }
}