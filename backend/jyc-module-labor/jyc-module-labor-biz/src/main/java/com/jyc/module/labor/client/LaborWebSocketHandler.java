package com.jyc.module.labor.client;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * WebSocket 处理器
 * 处理前端 WebSocket 连接，并与 Socket.IO 代理服务交互
 */
@Component
@Slf4j
public class LaborWebSocketHandler extends TextWebSocketHandler {

    private final SocketIOProxyService socketIOProxyService;
    
    // 存储 WebSocket 会话
    private final Map<String, WebSocketSession> webSocketSessions = new ConcurrentHashMap<>();

    public LaborWebSocketHandler(SocketIOProxyService socketIOProxyService) {
        this.socketIOProxyService = socketIOProxyService;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String sessionId = session.getId();
        webSocketSessions.put(sessionId, session);
        
        log.info("WebSocket 连接建立, sessionId: {}, 远程地址: {}", 
                sessionId, session.getRemoteAddress());
        
        // 创建到 Flask 的 Socket.IO 连接
        boolean success = socketIOProxyService.createConnection(sessionId);
        if (success) {
            java.util.HashMap<String, Object> data = new java.util.HashMap<>();
            data.put("status", "connected");
            data.put("sessionId", sessionId);
            sendMessage(session, "connect", data);
        } else {
            java.util.HashMap<String, Object> data = new java.util.HashMap<>();
            data.put("message", "无法连接到后端服务");
            sendMessage(session, "error", data);
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String sessionId = session.getId();
        String payload = message.getPayload();
        
        log.debug("收到 WebSocket 消息, sessionId: {}, 消息: {}", sessionId, payload);
        
        try {
            // 解析消息
            Map<String, Object> messageData = JsonUtils.parseObject(payload, 
                    new com.fasterxml.jackson.core.type.TypeReference<Map<String, Object>>() {});
            
            if (messageData == null) {
                java.util.HashMap<String, Object> errorData = new java.util.HashMap<>();
                errorData.put("message", "消息格式错误");
                sendMessage(session, "error", errorData);
                return;
            }
            
            String event = (String) messageData.get("event");
            Object data = messageData.get("data");
            
            if (event == null) {
                java.util.HashMap<String, Object> errorData = new java.util.HashMap<>();
                errorData.put("message", "缺少事件类型");
                sendMessage(session, "error", errorData);
                return;
            }
            
            // 处理不同的事件
            switch (event) {
                case "register_client":
                    handleRegisterClient(sessionId, data);
                    break;
                case "ping":
                    handlePing(session);
                    break;
                default:
                    // 转发其他事件到 Flask
                    handleForwardEvent(sessionId, event, data);
                    break;
            }
        } catch (Exception e) {
            log.error("处理 WebSocket 消息失败, sessionId: {}, 消息: {}", sessionId, payload, e);
            java.util.HashMap<String, Object> errorData = new java.util.HashMap<>();
            errorData.put("message", "处理消息失败: " + e.getMessage());
            sendMessage(session, "error", errorData);
        }
    }

    /**
     * 处理注册客户端事件
     */
    private void handleRegisterClient(String sessionId, Object data) {
        try {
            Map<String, Object> dataMap = (Map<String, Object>) data;
            String clientSessionId = (String) dataMap.get("session_id");
            
            if (clientSessionId == null || clientSessionId.isEmpty()) {
                log.error("register_client 事件缺少 session_id, sessionId: {}", sessionId);
                return;
            }
            
            boolean success = socketIOProxyService.registerClient(sessionId, clientSessionId);
            if (success) {
                log.info("客户端注册成功, sessionId: {}, clientSessionId: {}", sessionId, clientSessionId);
                WebSocketSession session = webSocketSessions.get(sessionId);
                if (session != null) {
                    java.util.HashMap<String, Object> successData = new java.util.HashMap<>();
                    successData.put("session_id", clientSessionId);
                    sendMessage(session, "register_client_success", successData);
                }
            } else {
                log.error("客户端注册失败, sessionId: {}, clientSessionId: {}", sessionId, clientSessionId);
                WebSocketSession session = webSocketSessions.get(sessionId);
                if (session != null) {
                    java.util.HashMap<String, Object> errorData = new java.util.HashMap<>();
                    errorData.put("message", "注册失败");
                    sendMessage(session, "register_client_failed", errorData);
                }
            }
        } catch (Exception e) {
            log.error("处理 register_client 事件失败, sessionId: {}", sessionId, e);
        }
    }

    /**
     * 处理心跳事件
     */
    private void handlePing(WebSocketSession session) {
        java.util.HashMap<String, Object> pongData = new java.util.HashMap<>();
        pongData.put("timestamp", System.currentTimeMillis());
        sendMessage(session, "pong", pongData);
    }

    /**
     * 转发事件到 Flask
     */
    private void handleForwardEvent(String sessionId, String event, Object data) {
        boolean success = socketIOProxyService.sendToFlask(sessionId, event, data);
        if (!success) {
            log.warn("转发事件到 Flask 失败, sessionId: {}, event: {}", sessionId, event);
            WebSocketSession session = webSocketSessions.get(sessionId);
            if (session != null) {
                java.util.HashMap<String, Object> errorData = new java.util.HashMap<>();
                errorData.put("message", "转发事件失败");
                sendMessage(session, "error", errorData);
            }
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String sessionId = session.getId();
        webSocketSessions.remove(sessionId);
        
        // 断开对应的 Socket.IO 连接
        socketIOProxyService.disconnect(sessionId);
        
        log.info("WebSocket 连接关闭, sessionId: {}, 状态: {}", sessionId, status);
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        String sessionId = session.getId();
        log.error("WebSocket 传输错误, sessionId: {}", sessionId, exception);
        
        // 尝试关闭连接
        try {
            session.close(CloseStatus.SERVER_ERROR);
        } catch (IOException e) {
            log.error("关闭 WebSocket 连接失败, sessionId: {}", sessionId, e);
        }
    }

    /**
     * 发送消息到前端
     */
    private void sendMessage(WebSocketSession session, String event, Object data) {
        try {
            java.util.HashMap<String, Object> message = new java.util.HashMap<>();
            message.put("event", event);
            message.put("data", data);
            message.put("timestamp", System.currentTimeMillis());
            
            String jsonMessage = JsonUtils.toJsonString(message);
            session.sendMessage(new TextMessage(jsonMessage));
            
            log.debug("发送 WebSocket 消息, sessionId: {}, event: {}", session.getId(), event);
        } catch (IOException e) {
            log.error("发送 WebSocket 消息失败, sessionId: {}, event: {}", session.getId(), event, e);
        }
    }

    /**
     * 获取活跃的 WebSocket 连接数量
     */
    public int getActiveConnections() {
        return webSocketSessions.size();
    }

    /**
     * 向指定 session 发送处理进度更新
     */
    public void sendProcessUpdate(String sessionId, Object progressData) {
        WebSocketSession session = webSocketSessions.get(sessionId);
        if (session != null && session.isOpen()) {
            sendMessage(session, "process_update", progressData);
        }
    }
}