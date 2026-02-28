package cn.iocoder.yudao.module.iot.mcp.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * IoT MCP 模块配置（如控制类工具开关等）
 * TODO @AI: 在应用启动时打印控制类工具开关状态（enableControlTools=true 时输出 WARN 提醒）
 */
@ConfigurationProperties(prefix = "yudao.iot.mcp")
@Data
public class IotMcpProperties {

    /**
     * 是否启用控制类 MCP 工具（如 iot_send_device_message），默认 false，生产建议关闭
     */
    private boolean enableControlTools = false;
}
