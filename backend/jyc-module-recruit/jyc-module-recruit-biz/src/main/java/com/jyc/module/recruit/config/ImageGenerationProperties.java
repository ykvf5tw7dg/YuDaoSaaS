package com.jyc.module.recruit.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 图片生成配置属性
 * 支持多提供商配置切换
 */
@Data
@Component
@ConfigurationProperties(prefix = "image-generation")
public class ImageGenerationProperties {

    /**
     * 当前使用的提供商名称（如：wan, hunyuan）
     */
    private String provider = "wan";

    /**
     * 各提供商配置
     */
    private Map<String, ProviderConfig> providers = new HashMap<>();

    /**
     * 默认超时时间（毫秒）
     */
    private int timeout = 60000;

    /**
     * 默认提示词模板（用于生成海报）
     */
    private String defaultPromptTemplate = "招聘海报，职位：{positionName}，薪资：{salaryRange}，地点：{location}，公司：{companyName}。专业商务风格，清晰易读，适合社交媒体分享。";

    /**
     * 小程序职位详情页路径模板
     */
    private String jobDetailPageTemplate = "pages/job/detail?id={jobId}";

    /**
     * 提供商配置
     */
    @Data
    public static class ProviderConfig {
        /**
         * API URL
         */
        private String apiUrl;

        /**
         * API Key（用于阿里万象、OpenAI）
         */
        private String apiKey;

        /**
         * Secret ID（用于腾讯云）
         */
        private String secretId;

        /**
         * Secret Key（用于腾讯云）
         */
        private String secretKey;

        /**
         * 地域（用于腾讯云）
         */
        private String region;

        /**
         * 模型名称
         */
        private String model;

        /**
         * 图片尺寸
         */
        private String size;

        /**
         * 是否添加水印
         */
        private Boolean watermark = false;

        /**
         * 图片质量（用于OpenAI）
         */
        private String quality;

        /**
         * 图片分辨率（用于腾讯混元）
         */
        private String resolution;

        /**
         * 绘画风格（用于腾讯混元）
         */
        private String style;
    }

    /**
     * 获取当前提供商配置
     */
    public ProviderConfig getCurrentProviderConfig() {
        if (provider == null || providers == null) {
            throw new IllegalStateException("Image generation provider not configured");
        }
        ProviderConfig config = providers.get(provider);
        if (config == null) {
            throw new IllegalStateException("Image generation provider '" + provider + "' not found in configuration");
        }
        return config;
    }

    /**
     * 构建职位详情页链接
     */
    public String buildJobDetailPageUrl(Long jobId) {
        if (jobDetailPageTemplate == null || jobId == null) {
            return null;
        }
        return jobDetailPageTemplate.replace("{jobId}", jobId.toString());
    }

    /**
     * 构建海报提示词
     */
    public String buildPosterPrompt(String positionName, String salaryRange, String location, String companyName) {
        if (defaultPromptTemplate == null) {
            return "";
        }
        return defaultPromptTemplate
                .replace("{positionName}", positionName != null ? positionName : "")
                .replace("{salaryRange}", salaryRange != null ? salaryRange : "")
                .replace("{location}", location != null ? location : "")
                .replace("{companyName}", companyName != null ? companyName : "");
    }
}