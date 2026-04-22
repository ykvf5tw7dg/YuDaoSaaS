package com.jyc.module.recruit.ocr;

import com.jyc.module.recruit.ocr.client.OcrClient;
import com.jyc.module.recruit.ocr.property.OcrProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OCR自动配置类
 */
@Configuration
@Slf4j
public class OcrAutoConfiguration {

    /**
     * OCR配置属性
     */
    @Bean
    @ConfigurationProperties(prefix = "ocr")
    public OcrProperties ocrProperties() {
        log.info("加载OCR配置");
        return new OcrProperties();
    }

    /**
     * OCR客户端
     * 仅在 ocr.enabled=true 时创建
     */
    @Bean
    @ConditionalOnProperty(prefix = "ocr", name = "enabled", havingValue = "true")
    public OcrClient ocrClient(OcrProperties properties) {
        log.info("初始化OCR客户端，提供商: {}", properties.getProvider());
        return OcrClientFactory.createOcrClient(properties);
    }
}