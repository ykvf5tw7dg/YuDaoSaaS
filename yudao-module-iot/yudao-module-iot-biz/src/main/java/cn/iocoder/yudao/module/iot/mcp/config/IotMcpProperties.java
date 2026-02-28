package cn.iocoder.yudao.module.iot.mcp.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.Collections;
import java.util.List;

/**
 * IoT MCP 模块配置：控制类工具开关、API Key 认证（含租户绑定）等。
 * 安全配置位于 {@link #getSecurity()}，对应 yaml 中 yudao.iot.mcp.security 节点。
 */
@ConfigurationProperties(prefix = "yudao.iot.mcp")
@Validated
@Data
public class IotMcpProperties {

    /**
     * 是否启用控制类 MCP 工具（如 iot_send_device_message），默认 false，生产建议关闭
     */
    private boolean enableControlTools = false;

    /**
     * MCP API Key 认证配置；enabled 为 true 且 apiKeys 为空时 Filter 将返回 401
     */
    private Security security = new Security();

    @Data
    public static class Security {
        /**
         * 是否启用 MCP API Key 校验
         */
        private boolean enabled = true;
        /**
         * API Key 请求头名称
         */
        private String apiKeyHeader = "X-API-Key";
        /**
         * 配置的 API Key 列表，每个可绑定租户
         */
        @Valid
        private List<ApiKeyItem> apiKeys = Collections.emptyList();
    }

    @Data
    public static class ApiKeyItem {
        /**
         * 客户端名称，用于日志标识（如 "openclaw"、"cursor"）
         */
        private String name;
        /**
         * API Key 值，不能为空
         */
        @NotBlank(message = "MCP API Key 的 key 不能为空")
        private String key;
        /**
         * 绑定的租户编号，认证通过后由 Filter 注入为请求头 tenant-id
         */
        private Long tenantId;
    }
}
