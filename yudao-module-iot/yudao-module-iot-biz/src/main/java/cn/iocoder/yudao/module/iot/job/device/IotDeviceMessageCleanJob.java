package cn.iocoder.yudao.module.iot.job.device;

import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.job.TenantJob;
import cn.iocoder.yudao.module.iot.service.device.message.IotDevicePullMessageService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * IoT 设备消息清理 Job
 *
 * 功能：
 * 1. 处理超时的 PULLED 消息（超过 5 分钟未确认）
 * 2. 清理过期消息
 *
 * @author 芋道源码
 */
@Component
@Slf4j
public class IotDeviceMessageCleanJob implements JobHandler {

    @Resource
    private IotDevicePullMessageService pullMessageService;

    @Override
    @TenantJob
    public String execute(String param) {
        // 1. 处理超时的 PULLED 消息（5分钟未确认）
        int resetCount = pullMessageService.resetTimeoutPulledMessages();
        log.info("[execute][重置超时消息数量: {}]", resetCount);

        // 2. 清理过期消息
        int cleanCount = pullMessageService.cleanExpiredMessages();
        log.info("[execute][清理过期消息数量: {}]", cleanCount);

        return String.format("重置超时消息: %d 条, 清理过期消息: %d 条", resetCount, cleanCount);
    }

}
