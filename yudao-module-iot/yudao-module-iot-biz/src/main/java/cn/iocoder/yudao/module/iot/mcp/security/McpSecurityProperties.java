package cn.iocoder.yudao.module.iot.mcp.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Collections;
import java.util.List;

/**
 * MCP SSE 端点 API Key 认证配置（含租户绑定）
 */
@ConfigurationProperties(prefix = "yudao.iot.mcp.security")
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
     * 配置的 API Key 列表，每个可绑定租户
     */
    private List<ApiKeyItem> apiKeys = Collections.emptyList();

    @Data
    public static class ApiKeyItem {
        /**
         * 客户端名称，用于日志标识（如 "openclaw"、"cursor"）
         */
        private String name;
        /**
         * API Key 值
         */
        private String key;
        // TODO @AI: 现在是过滤的租户，该怎么使用配置的租户？
        /**
         * 绑定的租户编号
         */
        private Long tenantId;
    }
}
