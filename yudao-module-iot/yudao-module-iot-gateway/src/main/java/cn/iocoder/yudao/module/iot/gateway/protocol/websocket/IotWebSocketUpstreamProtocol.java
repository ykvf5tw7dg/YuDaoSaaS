package cn.iocoder.yudao.module.iot.gateway.protocol.websocket;

import cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils;
import cn.iocoder.yudao.module.iot.gateway.config.IotGatewayProperties;
import cn.iocoder.yudao.module.iot.gateway.protocol.websocket.manager.IotWebSocketConnectionManager;
import cn.iocoder.yudao.module.iot.gateway.protocol.websocket.router.IotWebSocketUpstreamHandler;
import cn.iocoder.yudao.module.iot.gateway.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.gateway.service.device.message.IotDeviceMessageService;
import io.vertx.core.AbstractVerticle;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpServer;
import io.vertx.core.http.HttpServerOptions;
import io.vertx.core.net.PemKeyCertOptions;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

/**
 * IoT 网关 WebSocket 协议：接收设备上行消息
 *
 * @author yanwencheng
 */
@Slf4j
public class IotWebSocketUpstreamProtocol extends AbstractVerticle {

    private final IotGatewayProperties.WebsocketProperties websocketProperties;
    private final IotDeviceMessageService messageService;

    private final IotDeviceService deviceService;
    private final IotWebSocketConnectionManager connectionManager;
    private volatile boolean isRunning = false;

    private final Vertx vertx;

    private volatile HttpServer httpServer;

    private boolean isClosed = false;
    @Getter
    private final String serverId;

    public IotWebSocketUpstreamProtocol(IotGatewayProperties.WebsocketProperties websocketProperties,
                                        IotDeviceService deviceService,
                                        IotDeviceMessageService messageService,
                                        IotWebSocketConnectionManager connectionManager,
                                        Vertx vertx) {
        this.deviceService=deviceService;
        this.websocketProperties = websocketProperties;
        this.serverId = IotDeviceMessageUtils.generateServerId(websocketProperties.getPort());
        this.messageService = messageService;
        this.connectionManager = connectionManager;
        this.vertx = vertx;
    }

    @Override
    @PostConstruct
    public void start() {


        // 启动 HTTP 服务器
        HttpServerOptions options = new HttpServerOptions();
        options.setPort(websocketProperties.getPort())
                .setCompressionSupported(websocketProperties.getCompressionSupported()) // 启用压缩
                .setWebSocketClosingTimeout(websocketProperties.getWebSocketClosingTimeout())//连接时长
                .setMaxWebSocketMessageSize(websocketProperties.getMaxWebSocketMessageSize()); // 最大消息大小

        // SSL/TLS 配置（如果启用）
        // 配置 SSL（如果启用）
        if (Boolean.TRUE.equals(websocketProperties.getSslEnabled())) {
            PemKeyCertOptions pemKeyCertOptions = new PemKeyCertOptions()
                    .setKeyPath(websocketProperties.getSslKeyPath())
                    .setCertPath(websocketProperties.getSslCertPath());
            options.setSsl(true).setKeyCertOptions(pemKeyCertOptions);
        }
        // 创建服务器并设置连接处理器
        httpServer = vertx.createHttpServer(options);
        httpServer.webSocketHandler(webSocket -> {

            IotWebSocketUpstreamHandler handler = new IotWebSocketUpstreamHandler(this, deviceService,messageService, connectionManager);
            handler.handle(webSocket);
          /*  // 有新的 WebSocket 连接
            System.out.println("WebSocket connected: " + webSocket.remoteAddress());

            // 设置消息处理器
            webSocket.handler(buffer -> {
                System.out.println("Received message: " + buffer.toString());

                // 回显消息
                webSocket.writeTextMessage("Echo: " + buffer.toString());
            });

            // 设置关闭处理器
            webSocket.closeHandler(v -> {
                System.out.println("WebSocket closed");
            });

            // 设置异常处理器
            webSocket.exceptionHandler(e -> {
                System.err.println("WebSocket error: " + e.getMessage());
            });

            // 发送欢迎消息
            webSocket.writeTextMessage("Welcome to the WebSocket server!");*/

        }).listen(result -> {
            if (result.succeeded()) {
                log.info("[start][IoT 网关 Websocket 协议启动成功，端口：{}]", websocketProperties.getPort());
            } else {
                log.error("[start][IoT 网关 Websocket 协议启动失败]", result.cause());
            }
        });

    }

    @Override
    @PreDestroy
    public void stop() {
        if (httpServer != null) {
            try {
                httpServer.close().result();
                log.info("[stop][IoT 网关 websocket 协议已停止]");
            } catch (Exception e) {
                log.error("[stop][IoT 网关 websocket 协议停止失败]", e);
            }
        }
    }
}
