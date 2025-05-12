package cn.iocoder.yudao.framework.sse.config;


import cn.iocoder.yudao.framework.sse.controller.SseController;
import cn.iocoder.yudao.framework.sse.core.SseEmitterManager;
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
public class YuDaoSseAutoConfiguration {

    @Bean
    public SseEmitterManager sseEmitterManager() {
        return new SseEmitterManager();
    }

    @Bean
    public SseController sseController() {
        return new SseController();
    }

}