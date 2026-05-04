package com.jyc.module.recruit.config;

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
 * 招聘AI助手服务WebClient配置
 */
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(RecruitAssistantProperties.class)
public class RecruitAssistantWebClientConfig {

    private final RecruitAssistantProperties recruitAssistantProperties;

    @Bean("recruitAssistantWebClient")
    public WebClient recruitAssistantWebClient() {
        ConnectionProvider connectionProvider = ConnectionProvider.builder("recruit-assistant-pool")
                .maxConnections(50)
                .maxIdleTime(Duration.ofSeconds(30))
                .maxLifeTime(Duration.ofMinutes(5))
                .pendingAcquireTimeout(Duration.ofSeconds(10))
                .evictInBackground(Duration.ofSeconds(30))
                .build();

        HttpClient httpClient = HttpClient.create(connectionProvider)
                .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, recruitAssistantProperties.getTimeout().getConnect())
                .doOnConnected(conn -> conn
                        .addHandlerLast(new ReadTimeoutHandler(recruitAssistantProperties.getTimeout().getRead(), TimeUnit.MILLISECONDS))
                        .addHandlerLast(new WriteTimeoutHandler(recruitAssistantProperties.getTimeout().getRead(), TimeUnit.MILLISECONDS)))
                .responseTimeout(Duration.ofMillis(recruitAssistantProperties.getTimeout().getRead()));

        return WebClient.builder()
                .baseUrl(recruitAssistantProperties.getUrl())
                .clientConnector(new ReactorClientHttpConnector(httpClient))
                .codecs(configurer -> {
                    ClientCodecConfigurer.ClientDefaultCodecs defaultCodecs = configurer.defaultCodecs();
                    defaultCodecs.maxInMemorySize(10 * 1024 * 1024);
                })
                .build();
    }
}
