package com.jyc.module.labor.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Flask助手服务配置属性
 */
@ConfigurationProperties(prefix = "labor.assistant.flask-service")
@Data
public class LaborAssistantProperties {

    /**
     * Flask服务地址
     */
    private String url = "http://localhost:5001/assistant";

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
        private int read = 30000;
    }
}