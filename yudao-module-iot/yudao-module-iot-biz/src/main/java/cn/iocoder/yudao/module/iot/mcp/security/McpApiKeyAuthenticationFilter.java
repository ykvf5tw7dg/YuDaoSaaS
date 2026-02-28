package cn.iocoder.yudao.module.iot.mcp.security;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.web.core.util.WebFrameworkUtils;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.iot.mcp.config.IotMcpProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;

/**
 * MCP SSE 端点 API Key 认证过滤器。
 * 校验 X-API-Key 请求头，通过后注入 tenant-id 头供 {@link cn.iocoder.yudao.framework.tenant.core.web.TenantContextWebFilter} 设置租户上下文。
 */
@Slf4j
@RequiredArgsConstructor
public class McpApiKeyAuthenticationFilter extends OncePerRequestFilter {

    private final IotMcpProperties properties;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        IotMcpProperties.Security security = properties.getSecurity();
        if (security == null || !security.isEnabled()) {
            filterChain.doFilter(request, response);
            return;
        }
        String clientIp = request.getRemoteAddr();
        String userAgent = request.getHeader("User-Agent");
        // 1. enabled 且 apiKeys 未配置时 fail-closed，避免裸奔；后续可考虑限流与重放防护
        if (CollUtil.isEmpty(security.getApiKeys())) {
            log.warn("[doFilterInternal][API Key 未配置，拒绝请求] ip={}, userAgent={}", clientIp, userAgent);
            sendUnauthorized(response, "MCP API Key not configured");
            return;
        }

        String requestKey = request.getHeader(security.getApiKeyHeader());
        if (StrUtil.isEmpty(requestKey)) {
            log.warn("[doFilterInternal][缺少 API Key 请求头] ip={}, userAgent={}", clientIp, userAgent);
            sendUnauthorized(response, "Missing MCP API Key");
            return;
        }

        IotMcpProperties.ApiKeyItem matched = findMatchingApiKey(security, requestKey.trim());
        if (matched == null) {
            log.warn("[doFilterInternal][API Key 校验失败] ip={}, userAgent={}, clientKeyPrefix={}", clientIp, userAgent, requestKey.length() > 4 ? requestKey.substring(0, 4) + "***" : "***");
            sendUnauthorized(response, "Invalid MCP API Key");
            return;
        }

        if (log.isDebugEnabled()) {
            log.debug("[doFilterInternal][API Key 认证成功] client={}, tenantId={}", matched.getName(), matched.getTenantId());
        }

        HttpServletRequest wrappedRequest = wrapRequestWithTenantId(request, matched.getTenantId());
        filterChain.doFilter(wrappedRequest, response);
    }

    private IotMcpProperties.ApiKeyItem findMatchingApiKey(IotMcpProperties.Security security, String requestKey) {
        byte[] requestKeyBytes = requestKey.getBytes(StandardCharsets.UTF_8);
        for (IotMcpProperties.ApiKeyItem item : security.getApiKeys()) {
            if (item == null || StrUtil.isEmpty(item.getKey())) {
                continue;
            }
            if (constantTimeEquals(requestKeyBytes, item.getKey().getBytes(StandardCharsets.UTF_8))) {
                return item;
            }
        }
        return null;
    }

    private static boolean constantTimeEquals(byte[] a, byte[] b) {
        try {
            return MessageDigest.isEqual(a, b);
        } catch (Exception e) {
            return false;
        }
    }

    private HttpServletRequest wrapRequestWithTenantId(HttpServletRequest request, Long tenantId) {
        if (tenantId == null) {
            return request;
        }
        String tenantIdStr = String.valueOf(tenantId);
        return new HttpServletRequestWrapper(request) {
            @Override
            public String getHeader(String name) {
                if (WebFrameworkUtils.HEADER_TENANT_ID.equalsIgnoreCase(name)) {
                    return tenantIdStr;
                }
                return super.getHeader(name);
            }

            @Override
            public Enumeration<String> getHeaders(String name) {
                if (WebFrameworkUtils.HEADER_TENANT_ID.equalsIgnoreCase(name)) {
                    return Collections.enumeration(Collections.singletonList(tenantIdStr));
                }
                return super.getHeaders(name);
            }
        };
    }

    private void sendUnauthorized(HttpServletResponse response, String message) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(JsonUtils.toJsonString(Map.of("code", 401, "msg", message != null ? message : "")));
    }
}
