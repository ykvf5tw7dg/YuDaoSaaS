package com.jyc.module.labor.client;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.jyc.module.labor.config.LaborAssistantProperties;
import io.socket.client.IO;
import io.socket.client.Socket;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.PreDestroy;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Socket.IO 代理服务
 * 管理到 Flask 的 Socket.IO 连接
 */
@Service
@Slf4j
public class SocketIOProxyService {

    private final LaborAssistantProperties properties;
    
    // 存储前端 sessionId 到 Socket.IO 连接的映射
    private final Map<String, Socket> socketConnections = new ConcurrentHashMap<>();
    
    // 存储 Socket.IO 连接到前端 sessionId 的映射
    private final Map<Socket, String> connectionToSessionMap = new ConcurrentHashMap<>();

    public SocketIOProxyService(LaborAssistantProperties properties) {
        this.properties = properties;
    }

    /**
     * 为前端 session 创建到 Flask 的 Socket.IO 连接
     *
     * @param sessionId 前端 session ID
     * @return 是否创建成功
     */
    public boolean createConnection(String sessionId) {
        try {
            if (socketConnections.containsKey(sessionId)) {
                log.warn("Session {} 已存在 Socket.IO 连接", sessionId);
                return true;
            }

            // 构建 Socket.IO 连接选项
            IO.Options options = new IO.Options();
            options.transports = new String[]{"websocket"};
            options.reconnection = true;
            options.reconnectionAttempts = 5;
            options.reconnectionDelay = 1000;
            options.timeout = 10000;

            // 创建 Socket.IO 连接
            String flaskUrl = properties.getUrl().replace("http://", "ws://");
            Socket socket = IO.socket(URI.create(flaskUrl), options);

            // 设置事件监听器
            setupSocketListeners(socket, sessionId);

            // 建立连接
            socket.connect();

            // 保存连接映射
            socketConnections.put(sessionId, socket);
            connectionToSessionMap.put(socket, sessionId);

            log.info("为 session {} 创建 Socket.IO 连接成功", sessionId);
            return true;
        } catch (Exception e) {
            log.error("为 session {} 创建 Socket.IO 连接失败", sessionId, e);
            return false;
        }
    }

    /**
     * 设置 Socket.IO 事件监听器
     */
    private void setupSocketListeners(Socket socket, String sessionId) {
        // 连接成功事件
        socket.on(Socket.EVENT_CONNECT, args -> {
            log.info("Socket.IO 连接建立成功, session: {}", sessionId);
        });

        // 连接错误事件
        socket.on(Socket.EVENT_CONNECT_ERROR, args -> {
            log.error("Socket.IO 连接错误, session: {}, 错误: {}", sessionId, args);
        });

        // 断开连接事件
        socket.on(Socket.EVENT_DISCONNECT, args -> {
            log.info("Socket.IO 连接断开, session: {}, 原因: {}", sessionId, args);
        });

        // 处理来自 Flask 的消息
        socket.on("process_update", args -> {
            try {
                if (args.length > 0) {
                    Object message = args[0];
                    log.debug("收到来自 Flask 的 process_update 消息, session: {}, 消息: {}", sessionId, message);
                    // 这里可以将消息转发给前端
                    // forwardToFrontend(sessionId, "process_update", message);
                }
            } catch (Exception e) {
                log.error("处理 process_update 消息失败, session: {}", sessionId, e);
            }
        });

        // 处理其他事件
        socket.on("log", args -> {
            if (args.length > 0) {
                log.info("Flask 日志, session: {}, 消息: {}", sessionId, args[0]);
            }
        });
    }

    /**
     * 发送消息到 Flask
     *
     * @param sessionId 前端 session ID
     * @param event 事件名称
     * @param data 数据
     * @return 是否发送成功
     */
    public boolean sendToFlask(String sessionId, String event, Object data) {
        try {
            Socket socket = socketConnections.get(sessionId);
            if (socket == null) {
                log.error("找不到 session {} 的 Socket.IO 连接", sessionId);
                return false;
            }

            if (!socket.connected()) {
                log.warn("session {} 的 Socket.IO 连接未就绪，尝试重连", sessionId);
                socket.connect();
            }

            socket.emit(event, data);
            log.debug("向 Flask 发送消息成功, session: {}, event: {}, data: {}", sessionId, event, data);
            return true;
        } catch (Exception e) {
            log.error("向 Flask 发送消息失败, session: {}, event: {}", sessionId, event, e);
            return false;
        }
    }

    /**
     * 注册客户端（对应 Flask 的 register_client 事件）
     *
     * @param sessionId 前端 session ID
     * @param clientSessionId 客户端 session ID（Flask 中的 session_id）
     * @return 是否注册成功
     */
    public boolean registerClient(String sessionId, String clientSessionId) {
        Map<String, Object> data = new HashMap<>();
        data.put("session_id", clientSessionId);
        return sendToFlask(sessionId, "register_client", data);
    }

    /**
     * 断开指定 session 的 Socket.IO 连接
     *
     * @param sessionId 前端 session ID
     */
    public void disconnect(String sessionId) {
        try {
            Socket socket = socketConnections.remove(sessionId);
            if (socket != null) {
                connectionToSessionMap.remove(socket);
                socket.disconnect();
                socket.close();
                log.info("断开 session {} 的 Socket.IO 连接", sessionId);
            }
        } catch (Exception e) {
            log.error("断开 session {} 的 Socket.IO 连接失败", sessionId, e);
        }
    }

    /**
     * 检查指定 session 的连接状态
     *
     * @param sessionId 前端 session ID
     * @return 连接状态
     */
    public boolean isConnected(String sessionId) {
        Socket socket = socketConnections.get(sessionId);
        return socket != null && socket.connected();
    }

    /**
     * 获取所有活跃的连接
     *
     * @return 活跃连接数量
     */
    public int getActiveConnections() {
        return socketConnections.size();
    }

    @PreDestroy
    public void cleanup() {
        log.info("清理所有 Socket.IO 连接");
        for (String sessionId : socketConnections.keySet()) {
            disconnect(sessionId);
        }
        socketConnections.clear();
        connectionToSessionMap.clear();
    }
}