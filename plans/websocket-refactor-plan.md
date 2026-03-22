# WebSocket 业务逻辑重构计划

## 背景

当前实现依赖 `SocketIOProxyService` 连接 Flask 后端进行业务处理，需要重构为直接在 Spring Boot 中实现，并使用 yudao-framework 的 WebSocket 核心组件。

## 当前架构问题

```
前端 <--WebSocket--> LaborWebSocketHandler <--Socket.IO--> Flask(业务处理)
```

**问题**：
1. 依赖外部 Flask 服务
2. 自定义 WebSocket Handler 与框架组件不兼容
3. Session 管理重复

## 目标架构

```
前端 <--WebSocket--> yudao-framework WebSocket --> SalarySlipService(业务处理)
```

## 实现方案

### 方案选择

使用 yudao-framework 提供的 `WebSocketMessageSender` 发送消息，前端连接框架默认的 `/ws` 端点。

**优点**：
- 复用框架的 session 管理
- 支持集群部署（通过 Redis 广播）
- 代码简洁

### 需要修改的文件

#### 1. 后端修改

##### 1.1 删除不再需要的文件
- `LaborWebSocketHandler.java` - 自定义 WebSocket Handler
- `SocketIOProxyService.java` - Socket.IO 代理服务
- `SimpleWebSocketProxyService.java` - 简化代理服务
- `WebSocketConfig.java` - 自定义 WebSocket 配置
- `LaborWebSocketSecurityConfig.java` - 自定义安全配置

##### 1.2 修改 `SalarySlipServiceImpl.java`
- 注入 `WebSocketMessageSender` 替代 `LaborWebSocketHandler`
- 修改消息发送逻辑，使用框架的消息格式

```java
@Service
@RequiredArgsConstructor
public class SalarySlipServiceImpl implements SalarySlipService {

    private final WebSocketMessageSender webSocketMessageSender;
    
    @Override
    @Async
    public void processSalarySlipsAsync(...) {
        // 使用 WebSocketMessageSender 发送进度
        webSocketMessageSender.sendObject(sessionId, "process_update", message);
    }
}
```

##### 1.3 创建消息监听器（可选）
如果需要接收前端消息，创建 `WebSocketMessageListener` 实现：

```java
@Component
public class LaborWebSocketMessageListener implements WebSocketMessageListener<LaborMessage> {
    
    @Override
    public void onMessage(WebSocketSession session, LaborMessage message) {
        // 处理前端消息
    }
    
    @Override
    public String getType() {
        return "labor-message";
    }
}
```

#### 2. 前端修改

##### 2.1 修改 `PayslipSendDialog.vue`
- 连接框架默认端点 `/ws`
- 使用框架消息格式 `{type: "xxx", content: "xxx"}`
- 添加 token 参数进行认证

```typescript
// 连接 WebSocket
const wsUrl = baseUrl.replace(/^http/, 'ws') + '/ws?token=' + getToken()
const ws = new WebSocket(wsUrl)

// 发送消息
ws.send(JSON.stringify({
    type: 'register_session',
    content: JSON.stringify({ sessionId: sessionId })
}))

// 接收消息
ws.onmessage = (event) => {
    const data = JSON.parse(event.data)
    // data 格式: {type: "process_update", content: "{...}"}
    if (data.type === 'process_update') {
        handleProcessUpdate(JSON.parse(data.content))
    }
}
```

### 消息格式对比

#### 框架消息格式
```json
{
    "type": "process_update",
    "content": "{\"status\":\"processing\",\"progress\":50,...}"
}
```

#### 当前自定义格式
```json
{
    "event": "process_update",
    "data": {"status":"processing","progress":50,...},
    "timestamp": 1234567890
}
```

### 实现步骤

1. **修改 SalarySlipServiceImpl**
   - 替换 `LaborWebSocketHandler` 为 `WebSocketMessageSender`
   - 调整消息发送格式

2. **修改前端 PayslipSendDialog.vue**
   - 连接 `/ws` 端点
   - 添加 token 认证
   - 调整消息格式处理

3. **删除冗余文件**
   - 删除自定义 WebSocket 相关类

4. **验证测试**
   - 编译验证
   - 功能测试

## 风险评估

| 风险 | 影响 | 缓解措施 |
|------|------|----------|
| 框架 WebSocket 端点可能需要认证 | 中 | 前端连接时携带 token 参数 |
| 消息格式变化 | 低 | 前端调整消息解析逻辑 |
| Session 管理变化 | 低 | 使用 sessionId 关联业务 |

## 时间线

1. 后端修改：修改 Service 层注入
2. 前端修改：调整连接和消息处理
3. 清理代码：删除不再需要的文件
4. 测试验证：编译和功能测试