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
    private Boolean enable;

    /**
     * SSE 超时时间
     */
    private Long timeout = 0L;

    /**
     * SSE 连接路径
     */
    private String path = "/sse";

    /**
     * Redis 消息通道
     */
    private String topicName = "sse:message:channel";

}