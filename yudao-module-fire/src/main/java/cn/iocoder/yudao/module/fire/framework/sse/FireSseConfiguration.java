package cn.iocoder.yudao.module.fire.framework.sse;

import org.springframework.context.annotation.Configuration;

/**
 * fire 模块 SSE 配置入口。
 *
 * {@link SseEmitterManager} / {@link AlarmlogSsePublisher} / {@link AlarmlogSseConsumer} /
 * {@link AlarmlogSseEventListener} 均已标注 {@code @Component}，会被组件扫描自动注册，
 * 此处仅为后续扩展（自建线程池、功能开关等）的配置锚点。
 */
@Configuration
public class FireSseConfiguration {
    // 当前无需手动注册 @Bean
}
