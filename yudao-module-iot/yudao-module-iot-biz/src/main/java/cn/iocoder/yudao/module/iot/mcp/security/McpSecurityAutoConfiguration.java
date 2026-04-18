package cn.iocoder.yudao.module.iot.mcp.security;

import cn.iocoder.yudao.module.iot.mcp.config.IotMcpProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.core.Ordered;

/**
 * MCP SSE 端点 API Key 认证自动配置。
 * 注册 McpApiKeyAuthenticationFilter，在 Spring Security 与 TenantContextWebFilter 之前执行。
 */
@AutoConfiguration
@EnableConfigurationProperties(IotMcpProperties.class)
public class McpSecurityAutoConfiguration {

    @Bean
    public FilterRegistrationBean<McpApiKeyAuthenticationFilter> mcpApiKeyAuthenticationFilterRegistration(
            IotMcpProperties properties) {
        FilterRegistrationBean<McpApiKeyAuthenticationFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new McpApiKeyAuthenticationFilter(properties));
        registration.addUrlPatterns("/sse", "/sse/*", "/mcp/*");
        registration.setOrder(Ordered.HIGHEST_PRECEDENCE);
        registration.setName("mcpApiKeyAuthenticationFilter");
        return registration;
    }
}
