package com.jyc.module.labor.config.websocket;

import com.jyc.module.labor.client.LaborWebSocketHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

/**
 * WebSocket 配置类
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final LaborWebSocketHandler laborWebSocketHandler;

    public WebSocketConfig(LaborWebSocketHandler laborWebSocketHandler) {
        this.laborWebSocketHandler = laborWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(laborWebSocketHandler, "/labor/salary/ws")
                .setAllowedOriginPatterns("*")  // 允许所有来源，生产环境应限制
                .withSockJS();  // 启用 SockJS 支持，提供降级方案
    }
}