# WebSocket 连接失败诊断报告

## 问题概述
WebSocket 连接失败，服务器返回数据异常。

## 架构分析

### 当前实现架构

```mermaid
flowchart LR
    A[前端 Vue] -->|Socket.IO 客户端| B[Java 后端]
    B -->|Spring WebSocket + SockJS| C[LaborWebSocketHandler]
    C -->|Socket.IO 客户端| D[Flask Python 服务]
```

### 关键代码位置

1. **前端** - [`PayslipSendDialog.vue:198-255`](frontend/src/views/labor/salary/PayslipSendDialog.vue:198)
   - 使用 Socket.IO 客户端连接
   - 连接地址：`import.meta.env.VITE_BASE_URL`

2. **后端配置** - [`WebSocketConfig.java`](backend/jyc-module-labor/jyc-module-labor-biz/src/main/java/com/jyc/module/labor/config/websocket/WebSocketConfig.java:24)
   - 端点：`/labor/salary/ws`
   - 使用 SockJS 支持

3. **后端处理器** - [`LaborWebSocketHandler.java`](backend/jyc-module-labor/jyc-module-labor-biz/src/main/java/com/jyc/module/labor/client/LaborWebSocketHandler.java)
   - 继承 `TextWebSocketHandler`
   - 消息格式：JSON `{event, data, timestamp}`

4. **代理服务** - [`SocketIOProxyService.java`](backend/jyc-module-labor/jyc-module-labor-biz/src/main/java/com/jyc/module/labor/client/SocketIOProxyService.java)
   - 作为 Socket.IO 客户端连接到 Flask

## 根本问题

### 问题1：协议不兼容

**前端使用 Socket.IO，后端使用 SockJS，两者协议不兼容！**

- **Socket.IO**：有自己的握手协议和消息格式，支持事件机制
- **SockJS**：Spring 的 WebSocket 降级方案，使用不同的传输协议

前端代码：
```javascript
// PayslipSendDialog.vue:201
socket.value = io(socketUrl, {
  transports: ['websocket', 'polling'],
  // ...
});
```

后端配置：
```java
// WebSocketConfig.java:24-26
registry.addHandler(laborWebSocketHandler, "/labor/salary/ws")
    .setAllowedOriginPatterns("*")
    .withSockJS();  // 使用 SockJS
```

### 问题2：连接路径不匹配

- 前端连接：`VITE_BASE_URL`（如 `http://localhost:8080`）
- 后端端点：`/labor/salary/ws`
- 前端没有指定正确的 WebSocket 路径

### 问题3：消息格式不一致

前端期望 Socket.IO 格式：
```javascript
socket.value?.on('process_update', (data) => { ... });
```

后端发送的是自定义 JSON 格式：
```java
// LaborWebSocketHandler.java:194-197
message.put("event", event);
message.put("data", data);
message.put("timestamp", System.currentTimeMillis());
```

## 解决方案

### 方案A：统一使用原生 WebSocket（推荐）

修改后端，移除 SockJS，使用原生 WebSocket：

**1. 修改 WebSocketConfig.java**
```java
@Override
public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
    registry.addHandler(laborWebSocketHandler, "/labor/salary/ws")
            .setAllowedOriginPatterns("*");
    // 移除 .withSockJS()
}
```

**2. 修改前端，使用原生 WebSocket**
```javascript
const connectWebSocket = () => {
  const wsUrl = import.meta.env.VITE_BASE_URL.replace('http', 'ws') + '/labor/salary/ws'
  ws.value = new WebSocket(wsUrl)
  
  ws.value.onopen = () => {
    console.log('WebSocket 连接成功')
    websocketStatus.value = 'CONNECTED'
  }
  
  ws.value.onmessage = (event) => {
    const data = JSON.parse(event.data)
    handleSocketMessage(data)
  }
  
  ws.value.onerror = (error) => {
    console.error('WebSocket 错误:', error)
  }
}
```

### 方案B：统一使用 Socket.IO

在后端添加 Socket.IO 支持（需要添加依赖）：

**1. 添加依赖**
```xml
<dependency>
    <groupId>com.corundumstudio.socketio</groupId>
    <artifactId>netty-socketio</artifactId>
    <version>1.7.23</version>
</dependency>
```

**2. 配置 Socket.IO 服务器**
```java
@Configuration
public class SocketIOConfig {
    @Bean
    public SocketIOServer socketIOServer() {
        Configuration config = new Configuration();
        config.setHostname("0.0.0.0");
        config.setPort(9092);
        return new SocketIOServer(config);
    }
}
```

### 方案C：保持现有架构，修复连接问题

如果需要保持 Socket.IO 客户端 + SockJS 后端的组合：

**问题**：这种组合本身就不兼容，无法修复。

## 推荐修复步骤

1. **立即修复**：采用方案A，移除 SockJS，使用原生 WebSocket
2. **测试验证**：
   - 检查 WebSocket 连接是否成功建立
   - 验证消息收发是否正常
   - 测试进度更新功能
3. **长期优化**：考虑是否需要 Socket.IO 的高级功能（自动重连、房间等）

## 排查步骤

1. **检查浏览器控制台**
   - 查看 WebSocket 连接状态
   - 检查是否有 404/403 错误

2. **检查后端日志**
   - 查看 `LaborWebSocketHandler` 的日志输出
   - 确认连接是否到达后端

3. **检查网络请求**
   - 使用浏览器开发者工具查看 WebSocket 握手请求
   - 检查请求路径和响应状态

4. **验证 Flask 服务**
   - 确认 Flask 服务是否正常运行
   - 检查 `SocketIOProxyService` 是否能连接到 Flask