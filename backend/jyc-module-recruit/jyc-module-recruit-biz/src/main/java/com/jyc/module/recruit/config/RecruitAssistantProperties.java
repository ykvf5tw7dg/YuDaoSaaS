package com.jyc.module.recruit.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 招聘AI助手服务配置属性
 */
@ConfigurationProperties(prefix = "recruit.assistant.python-service")
@Data
public class RecruitAssistantProperties {

    private String url = "http://localhost:5001";

    private Timeout timeout = new Timeout();

    @Data
    public static class Timeout {
        private int connect = 5000;
        private int read = 180000;
    }
}
