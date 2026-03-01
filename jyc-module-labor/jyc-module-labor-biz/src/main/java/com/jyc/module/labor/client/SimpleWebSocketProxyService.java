package com.jyc.module.labor.client;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.jyc.module.labor.config.LaborAssistantProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import javax.annotation.PreDestroy;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 简化的 WebSocket 代理服务
 * 使用 HTTP 长轮询模拟 WebSocket 功能
 */
@Service
@Slf4j
public class SimpleWebSocketProxyService {

    private final LaborAssistantProperties properties;
    private final WebClient webClient;
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(5);
    
    // 存储前端 session 的状态
    private final Map<String, SessionState> sessionStates = new ConcurrentHashMap<>();

    public SimpleWebSocketProxyService(LaborAssistantProperties properties) {
        this.properties = properties;
        this.webClient = WebClient.builder()
                .baseUrl(properties.getUrl())
                .build();
    }

    /**
     * 创建会话
     */
    public boolean createSession(String sessionId, String clientSessionId) {
        try {
            SessionState state = new SessionState(sessionId, clientSessionId);
            sessionStates.put(sessionId, state);
            
            // 发送注册请求到 Flask
            java.util.HashMap<String, Object> registerData = new java.util.HashMap<>();
            registerData.put("session_id", clientSessionId);
            String response = webClient.post()
                    .uri("/socket/register")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(registerData)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
            
            log.info("创建会话成功, sessionId: {}, clientSessionId: {}, 响应: {}", 
                    sessionId, clientSessionId, response);
            
            // 启动轮询任务
            startPolling(sessionId, clientSessionId);
            
            return true;
        } catch (Exception e) {
            log.error("创建会话失败, sessionId: {}, clientSessionId: {}", sessionId, clientSessionId, e);
            return false;
        }
    }

    /**
     * 启动轮询任务
     */
    private void startPolling(String sessionId, String clientSessionId) {
        scheduler.scheduleAtFixedRate(() -> {
            try {
                pollUpdates(sessionId, clientSessionId);
            } catch (Exception e) {
                log.error("轮询更新失败, sessionId: {}", sessionId, e);
            }
        }, 0, 1, TimeUnit.SECONDS); // 每秒轮询一次
    }

    /**
     * 轮询更新
     */
    private void pollUpdates(String sessionId, String clientSessionId) {
        try {
            String response = webClient.get()
                    .uri("/socket/poll?session_id=" + clientSessionId)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();
            
            if (response != null && !response.isEmpty()) {
                log.debug("收到轮询响应, sessionId: {}, 响应: {}", sessionId, response);
                
                // 解析响应并处理
                Map<String, Object> responseData = JsonUtils.parseObject(response, 
                        new com.fasterxml.jackson.core.type.TypeReference<Map<String, Object>>() {});
                
                if (responseData != null) {
                    String event = (String) responseData.get("event");
                    Object data = responseData.get("data");
                    
                    if ("process_update".equals(event)) {
                        // 这里可以转发给前端
                        log.info("收到处理进度更新, sessionId: {}, 数据: {}", sessionId, data);
                    }
                }
            }
        } catch (Exception e) {
            log.debug("轮询无更新或失败, sessionId: {}", sessionId);
        }
    }

    /**
     * 发送消息到 Flask
     */
    public boolean sendMessage(String sessionId, String event, Object data) {
        try {
            SessionState state = sessionStates.get(sessionId);
            if (state == null) {
                log.error("找不到会话状态, sessionId: {}", sessionId);
                return false;
            }

            java.util.HashMap<String, Object> message = new java.util.HashMap<>();
            message.put("session_id", state.clientSessionId);
            message.put("event", event);
            message.put("data", data);

            String response = webClient.post()
                    .uri("/socket/message")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(message)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            log.debug("发送消息成功, sessionId: {}, event: {}, 响应: {}", sessionId, event, response);
            return true;
        } catch (Exception e) {
            log.error("发送消息失败, sessionId: {}, event: {}", sessionId, event, e);
            return false;
        }
    }

    /**
     * 断开会话
     */
    public void disconnect(String sessionId) {
        try {
            SessionState state = sessionStates.remove(sessionId);
            if (state != null) {
                // 发送断开连接请求
                java.util.HashMap<String, Object> disconnectData = new java.util.HashMap<>();
                disconnectData.put("session_id", state.clientSessionId);
                webClient.post()
                        .uri("/socket/disconnect")
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(disconnectData)
                        .retrieve()
                        .bodyToMono(String.class)
                        .block();
                
                log.info("断开会话成功, sessionId: {}, clientSessionId: {}", 
                        sessionId, state.clientSessionId);
            }
        } catch (Exception e) {
            log.error("断开会话失败, sessionId: {}", sessionId, e);
        }
    }

    /**
     * 会话状态类
     */
    private static class SessionState {
        final String sessionId;
        final String clientSessionId;
        volatile boolean connected = true;

        SessionState(String sessionId, String clientSessionId) {
            this.sessionId = sessionId;
            this.clientSessionId = clientSessionId;
        }
    }

    @PreDestroy
    public void cleanup() {
        log.info("清理所有会话");
        for (String sessionId : sessionStates.keySet()) {
            disconnect(sessionId);
        }
        sessionStates.clear();
        scheduler.shutdown();
    }
}