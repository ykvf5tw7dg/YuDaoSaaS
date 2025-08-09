package cn.iocoder.yudao.framework.sse.config;


import cn.iocoder.yudao.framework.sse.controller.SseController;
import cn.iocoder.yudao.framework.sse.core.SseEmitterManager;
import cn.iocoder.yudao.framework.sse.core.listener.SseMessageListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * SSE 自动装配
 *
 * @author xiaoxin
 */
@Configuration
@ConditionalOnProperty(value = "yudao.sse.enabled", havingValue = "true")
@EnableConfigurationProperties(SseProperties.class)
public class YudaoSseAutoConfiguration {

    @Bean
    public SseEmitterManager sseEmitterManager(SseProperties sseProperties) {
        return new SseEmitterManager(sseProperties);
    }

    @Bean
    public SseController sseController() {
        return new SseController();
    }

    @Bean
    public SseMessageListener sseMessageListener(SseEmitterManager sseEmitterManager,
                                                 SseProperties sseProperties) {
        return new SseMessageListener(sseEmitterManager, sseProperties);
    }

}