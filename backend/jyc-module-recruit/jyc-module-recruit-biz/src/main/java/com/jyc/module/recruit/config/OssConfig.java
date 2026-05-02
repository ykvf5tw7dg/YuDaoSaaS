package com.jyc.module.recruit.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 阿里云 OSS 配置类
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "aliyun.oss")
public class OssConfig {
    /**
     * OSS Endpoint，如 oss-cn-hangzhou.aliyuncs.com
     */
    private String endpoint;

    /**
     * Region，如 cn-hangzhou
     */
    private String region;

    /**
     * Bucket 名称
     */
    private String bucketName;

    /**
     * 文件存储目录前缀，如 resumes/
     */
    private String folder = "resumes/";

    /**
     * 海报背景图片目录前缀
     */
    private String posterFolder = "posters/";
}