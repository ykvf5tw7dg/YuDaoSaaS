package com.jyc.module.recruit.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 本地文件存储配置类（OSS降级配置）
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "file.local")
public class LocalFileConfig {
    /**
     * 本地文件根目录
     */
    private String basePath = "/data/resumes";

    /**
     * 是否启用本地降级
     */
    private Boolean enabled = true;
}