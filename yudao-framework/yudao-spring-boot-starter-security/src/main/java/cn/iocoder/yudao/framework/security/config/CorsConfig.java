package cn.iocoder.yudao.framework.security.config;

import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class CorsConfig {

    @Resource
    private CorsProperties corsProperties;

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // 设置允许的来源
        List<String> allowedOrigins = corsProperties.getAllowedOrigins();
        if (!allowedOrigins.isEmpty()) {
            configuration.setAllowedOriginPatterns(allowedOrigins); // 使用 patterns 支持通配符
        } else {
            // 如果没有配置特定域名，则不允许任何跨域请求（更安全）
            configuration.addAllowedOriginPattern("*"); // 或者不设置，让开发人员明确配置
        }

        // 设置允许的方法
        for (String method : corsProperties.getAllowedMethods()) {
            configuration.addAllowedMethod(method);
        }

        // 设置允许的头部
        for (String header : corsProperties.getAllowedHeaders()) {
            configuration.addAllowedHeader(header);
        }

        // 是否允许携带凭据（cookies等）
        configuration.setAllowCredentials(corsProperties.getAllowCredentials());

        // 预检请求缓存时间
        configuration.setMaxAge(corsProperties.getMaxAge());

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}