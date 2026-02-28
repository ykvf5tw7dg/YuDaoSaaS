package cn.iocoder.yudao.module.iot.mcp.security;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.util.Collections;
import java.util.List;

/**
 * MCP SSE 端点 API Key 认证配置（含租户绑定）。
 * enabled 为 true 时若 apiKeys 为空，Filter 会直接返回 401；配置项使用 @Valid 校验每个 ApiKeyItem 的 key 非空。
 */
@ConfigurationProperties(prefix = "yudao.iot.mcp.security")
@Validated
@Data
public class McpSecurityProperties {

    /**
     * 是否启用 MCP API Key 校验
     */
    private boolean enabled = true;

    /**
     * API Key 请求头名称
     */
    private String apiKeyHeader = "X-API-Key";

    /**
     * 配置的 API Key 列表，每个可绑定租户；enabled 时若为空 Filter 将返回 401
     */
    @Valid
    private List<ApiKeyItem> apiKeys = Collections.emptyList();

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
         * 绑定的租户编号，认证通过后由 Filter 注入为请求头 tenant-id，供 TenantContextWebFilter 设置租户上下文，后续 MCP 工具查询将限定在该租户下
         */
        private Long tenantId;
    }
}
