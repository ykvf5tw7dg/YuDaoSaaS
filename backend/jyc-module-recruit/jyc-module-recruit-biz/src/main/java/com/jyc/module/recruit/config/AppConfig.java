package com.jyc.module.recruit.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 应用配置类
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "app")
public class AppConfig {
    
    /**
     * 应用基础URL，如 http://localhost:48080
     * 用于构建完整的图片访问URL
     */
    private String baseUrl = "http://localhost:48080";
}