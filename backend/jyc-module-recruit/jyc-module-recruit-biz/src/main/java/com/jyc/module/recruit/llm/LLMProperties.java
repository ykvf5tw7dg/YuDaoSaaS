package com.jyc.module.recruit.llm;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * LLM配置属性
 * 支持多提供商配置切换
 */
@Data
@Component
@ConfigurationProperties(prefix = "llm")
public class LLMProperties {

    /**
     * 当前使用的提供商名称（如：deepseek, openai）
     */
    private String provider = "deepseek";

    /**
     * 各提供商配置
     */
    private Map<String, ProviderConfig> providers = new HashMap<>();

    /**
     * 默认超时时间（毫秒）
     */
    private int timeout = 180000;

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
         * API Key
         */
        private String apiKey;

        /**
         * 模型名称
         */
        private String model;

        /**
         * 温度参数（可选）
         */
        private Double temperature = 0.7;
    }

    /**
     * 获取当前提供商配置
     */
    public ProviderConfig getCurrentProviderConfig() {
        if (provider == null || providers == null) {
            throw new IllegalStateException("LLM provider not configured");
        }
        ProviderConfig config = providers.get(provider);
        if (config == null) {
            throw new IllegalStateException("LLM provider '" + provider + "' not found in configuration");
        }
        return config;
    }
}