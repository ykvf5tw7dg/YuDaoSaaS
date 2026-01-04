package cn.iocoder.yudao.module.iot.gateway.task;

import cn.hutool.extra.spring.SpringUtil;
import cn.iocoder.yudao.module.iot.gateway.protocol.mqtt.router.IotMqttDownstreamHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Modbus 请求清理定时任务
 * <p>
 * 定期清理超时的 Modbus 请求，防止内存泄漏
 * 
 * @author 芋道源码
 */
@Slf4j
@Component
public class ModbusRequestCleanupTask {

    /**
     * 定期清理超时请求
     * <p>
     * 每 30 秒执行一次，清理所有设备队列中的超时请求
     * 这样即使设备一直不响应，超时的请求也会被及时清理
     */
    @Scheduled(fixedRate = 30000) // 每 30 秒执行一次
    public void cleanupExpiredRequests() {
        try {
            IotMqttDownstreamHandler downstreamHandler = SpringUtil.getBean(IotMqttDownstreamHandler.class);
            if (downstreamHandler == null) {
                log.warn("[cleanupExpiredRequests][未找到 IotMqttDownstreamHandler，跳过清理]");
                return;
            }
            
            int cleanedCount = downstreamHandler.cleanupExpiredRequests();
            
            // 只在清理了请求时才打印日志，避免刷屏
            if (cleanedCount > 0) {
                log.info("[cleanupExpiredRequests][定期清理任务完成] 本次清理超时请求: {} 个", cleanedCount);
            }
        } catch (Exception e) {
            log.error("[cleanupExpiredRequests][定期清理任务异常]", e);
        }
    }
}

