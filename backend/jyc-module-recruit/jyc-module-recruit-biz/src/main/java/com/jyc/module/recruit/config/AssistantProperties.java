package com.jyc.module.recruit.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Python助手服务配置属性
 */
@ConfigurationProperties(prefix = "recruit.assistant.python-service")
@Data
public class AssistantProperties {

    /**
     * Python服务地址
     */
    private String url;

    /**
     * 超时配置
     */
    private Timeout timeout = new Timeout();

    @Data
    public static class Timeout {
        /**
         * 连接超时时间（毫秒）
         */
        private int connect = 5000;

        /**
         * 读取超时时间（毫秒）
         */
        private int read = 90000;

        /**
         * 写入超时时间（毫秒）
         */
        private int write = 90000;
    }
}
