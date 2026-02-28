package cn.iocoder.yudao.module.iot.mcp.security.config;

import cn.iocoder.yudao.framework.security.config.AuthorizeRequestsCustomizer;
import jakarta.annotation.Resource;
import org.springframework.ai.mcp.server.common.autoconfigure.properties.McpServerSseProperties;
import org.springframework.ai.mcp.server.common.autoconfigure.properties.McpServerStreamableHttpProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;

import java.util.Optional;

/**
 * MCP 端点 Spring Security 放行配置，放行 SSE / Message 路径供外部 AI 客户端连接。
 * 鉴权由同包下的 {@link cn.iocoder.yudao.module.iot.mcp.security.McpApiKeyAuthenticationFilter} 在过滤链前完成。
 * TODO @AI: permitAll 与 Filter 放行组合：若 security.enabled=true 且 apiKeys 未配置，Filter 已 401；建议文档说明或增加条件只对已配置安全时放行，避免误配裸奔。
 */
@Configuration(proxyBeanMethods = false, value = "iotSecurityConfiguration")
public class SecurityConfiguration {

    @Resource
    private Optional<McpServerSseProperties> mcpServerSseProperties;
    @Resource
    private Optional<McpServerStreamableHttpProperties> mcpServerStreamableHttpProperties;

    @Bean("iotAuthorizeRequestsCustomizer")
    public AuthorizeRequestsCustomizer authorizeRequestsCustomizer() {
        return new AuthorizeRequestsCustomizer() {

            @Override
            public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
                mcpServerSseProperties.ifPresent(properties -> {
                    registry.requestMatchers(properties.getSseEndpoint()).permitAll();
                    registry.requestMatchers(properties.getSseMessageEndpoint()).permitAll();
                });
                mcpServerStreamableHttpProperties.ifPresent(properties ->
                        registry.requestMatchers(properties.getMcpEndpoint()).permitAll());
            }

        };
    }

}
