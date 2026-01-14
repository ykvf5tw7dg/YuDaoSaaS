package cn.iocoder.yudao.module.iot.gateway.task;

import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.protocol.tcp.manager.IotTcpConnectionManager;
import cn.iocoder.yudao.module.iot.gateway.service.device.message.IotDeviceMessageService;
import io.vertx.core.net.NetSocket;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * TCP 心跳检测定时任务
 * <p>
 * 定期检测设备心跳超时,自动断开超时连接并发送离线消息
 * <p>
 * 使用 Spring @Scheduled 注解自动调度,每 30 秒执行一次
 *
 * @author 芋道源码
 */
@Component
@Slf4j
public class IotTcpHeartbeatTask {

    @Resource
    private IotTcpConnectionManager connectionManager;

    @Resource
    private IotDeviceMessageService deviceMessageService;

    /**
     * 心跳超时时间: 120 秒
     */
    private static final long HEARTBEAT_TIMEOUT_MS = 120_000;

    /**
     * 每 30 秒检测一次心跳超时
     */
    @Scheduled(fixedDelay = 30_000)
    public void checkHeartbeat() {
        try {
            // 1. 检查心跳超时的连接
            List<NetSocket> timeoutSockets = connectionManager.checkHeartbeatTimeout(HEARTBEAT_TIMEOUT_MS);

            if (timeoutSockets.isEmpty()) {
                return;
            }

            log.info("[checkHeartbeat][检测到 {} 个心跳超时连接]", timeoutSockets.size());

            // 2. 处理超时连接
            for (NetSocket socket : timeoutSockets) {
                handleTimeout(socket);
            }

        } catch (Exception e) {
            log.error("[checkHeartbeat][心跳检测异常]", e);
        }
    }

    /**
     * 处理超时连接
     */
    private void handleTimeout(NetSocket socket) {
        try {
            // 1. 获取连接信息
            IotTcpConnectionManager.ConnectionInfo info = connectionManager.getConnectionInfo(socket);
            if (info == null) {
                socket.close();
                return;
            }

            // 2. 发送离线消息
            IotDeviceMessage offlineMsg = IotDeviceMessage.buildStateOffline();
            deviceMessageService.sendDeviceMessage(offlineMsg,
                    info.getProductKey(),
                    info.getDeviceName(),
                    "tcp-gateway");

            // 3. 注销连接
            connectionManager.unregisterConnection(socket);

            // 4. 关闭 Socket
            socket.close();

            log.info("[handleTimeout][设备心跳超时,已断开连接,设备: {}:{}]", 
                    info.getProductKey(), info.getDeviceName());

        } catch (Exception e) {
            log.error("[handleTimeout][处理超时连接异常]", e);
        }
    }
}
