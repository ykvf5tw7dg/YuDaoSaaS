package com.jyc.module.recruit.ocr.property;

import lombok.Data;

/**
 * OCR配置属性
 */
@Data
public class OcrProperties {

    /**
     * 是否启用OCR服务
     */
    private Boolean enabled = false;

    /**
     * OCR提供商编码
     * 枚举 {@link com.jyc.module.recruit.ocr.enums.OcrChannelEnum}
     */
    private String provider;

    /**
     * 阿里云OCR配置
     */
    private AliyunConfig aliyun = new AliyunConfig();

    /**
     * 腾讯云OCR配置
     */
    private TencentConfig tencent = new TencentConfig();

    @Data
    public static class AliyunConfig {
        /**
         * AccessKey ID
         */
        private String accessKeyId;

        /**
         * AccessKey Secret
         */
        private String accessKeySecret;

        /**
         * OCR服务endpoint
         * ocr_api20210707 SDK格式: ocr-api.cn-hangzhou.aliyuncs.com
         */
        private String endpoint = "ocr-api.cn-hangzhou.aliyuncs.com";
    }

    @Data
    public static class TencentConfig {
        /**
         * SecretId
         */
        private String secretId;

        /**
         * SecretKey
         */
        private String secretKey;

        /**
         * 地域
         */
        private String region = "ap-shanghai";
    }
}