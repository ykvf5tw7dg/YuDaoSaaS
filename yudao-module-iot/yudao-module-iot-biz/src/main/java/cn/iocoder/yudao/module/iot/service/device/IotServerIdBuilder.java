package cn.iocoder.yudao.module.iot.service.device;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * IoT 服务器 ID 构建器
 * 
 * 用于构建设备消息的 serverId，支持多种策略
 * 
 * @author 芋道源码
 */
@Slf4j
@Component
public class IotServerIdBuilder {

    /**
     * 默认网关 serverId（从配置文件中读取）
     */
    @Value("${iot.gateway.default-server-id:}")
    private String defaultServerId;

    /**
     * 构建 serverId
     * <p>
     * 策略优先级：
     * 1. 使用配置的默认 serverId（推荐）
     * 2. 从设备配置中获取 gatewayServerId
     * 3. 返回 null，广播到所有网关
     * 
     * @param device 设备信息
     * @return serverId，null 表示广播到所有网关
     */
    public String buildServerId(IotDeviceDO device) {
        // 策略1：使用配置的默认 serverId（推荐）
        if (StrUtil.isNotBlank(defaultServerId)) {
            return defaultServerId;
        }
        
        // 策略2：从设备配置中获取
        if (StrUtil.isNotBlank(device.getConfig())) {
            try {
                Map<String, Object> config = JsonUtils.parseObject(
                        device.getConfig(), Map.class);
                if (config != null && config.containsKey("gatewayServerId")) {
                    String serverId = String.valueOf(config.get("gatewayServerId"));
                    if (StrUtil.isNotBlank(serverId)) {
                        return serverId;
                    }
                }
            } catch (Exception e) {
                log.warn("[buildServerId][解析设备配置失败] device: {}", 
                        device.getDeviceName(), e);
            }
        }
        
        // 策略3：返回 null，广播到所有网关
        log.warn("[buildServerId][未配置serverId，将广播到所有网关] device: {}", 
                device.getDeviceName());
        return null;
    }
}
