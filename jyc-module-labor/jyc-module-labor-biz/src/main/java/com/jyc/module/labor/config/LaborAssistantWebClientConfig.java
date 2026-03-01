package com.jyc.module.labor.config;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.http.codec.ClientCodecConfigurer;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.netty.http.client.HttpClient;
import reactor.netty.resources.ConnectionProvider;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

/**
 * Flask助手服务WebClient配置（响应式）
 */
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(LaborAssistantProperties.class)
public class LaborAssistantWebClientConfig {

    private final LaborAssistantProperties laborAssistantProperties;

    @Bean("laborAssistantWebClient")
    public WebClient laborAssistantWebClient() {
        // 创建连接提供者，优化连接池
        ConnectionProvider connectionProvider = ConnectionProvider.builder("labor-assistant-pool")
                .maxConnections(100)
                .maxIdleTime(Duration.ofSeconds(30))
                .maxLifeTime(Duration.ofMinutes(5))
                .pendingAcquireTimeout(Duration.ofSeconds(10))
                .evictInBackground(Duration.ofSeconds(30))
                .build();

        // 配置HttpClient
        HttpClient httpClient = HttpClient.create(connectionProvider)
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, laborAssistantProperties.getTimeout().getConnect())
                .doOnConnected(conn -> conn
                        .addHandlerLast(new ReadTimeoutHandler(laborAssistantProperties.getTimeout().getRead(), TimeUnit.MILLISECONDS))
                        .addHandlerLast(new WriteTimeoutHandler(laborAssistantProperties.getTimeout().getRead(), TimeUnit.MILLISECONDS)))
                .responseTimeout(Duration.ofMillis(laborAssistantProperties.getTimeout().getRead()));

        // 创建WebClient
        return WebClient.builder()
                .baseUrl(laborAssistantProperties.getUrl())
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .codecs(configurer -> {
                    // 配置编解码器
                    ClientCodecConfigurer.ClientDefaultCodecs defaultCodecs = configurer.defaultCodecs();
                    
                    // 设置内存缓冲区大小，优化大文件处理
                    defaultCodecs.maxInMemorySize(10 * 1024 * 1024); // 10MB
                    
                    // 启用日志记录（调试用）
                    // defaultCodecs.enableLoggingRequestDetails(true);
                })
                .build();
    }
}