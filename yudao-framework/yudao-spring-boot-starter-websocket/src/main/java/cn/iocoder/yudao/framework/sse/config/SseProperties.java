package cn.iocoder.yudao.framework.sse.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * SSE 配置项
 *
 * @author xiaoxin
 */
@Data
@ConfigurationProperties(prefix = "yudao.sse")
public class SseProperties {

    /**
     * 是否启用 SSE
     */
    private Boolean enabled;

    /**
     * SSE 连接路径
     */
    private String path = "/sse";
}