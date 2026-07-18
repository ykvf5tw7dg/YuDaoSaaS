package cn.iocoder.yudao.module.report.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.RestTemplate;

import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/**
 * 数据源安全配置
 */
@Configuration
public class DatasourceSecurityConfig {

    private static final String[] BLOCKED_PREFIXES = {
        "10.", "172.16.", "172.17.", "172.18.", "172.19.",
        "172.20.", "172.21.", "172.22.", "172.23.", "172.24.",
        "172.25.", "172.26.", "172.27.", "172.28.", "172.29.",
        "172.30.", "172.31.", "192.168.", "127.", "0."
    };

    @Bean
    public ClientHttpRequestInterceptor ssrfInterceptor() {
        return (request, body, execution) -> {
            URI uri = request.getURI();
            String host = uri.getHost();
            if (host != null) {
                resolveAndValidate(host);
            }
            return execution.execute(request, body);
        };
    }

    private static void resolveAndValidate(String host) {
        for (String prefix : BLOCKED_PREFIXES) {
            if (host.startsWith(prefix)) {
                throw new SecurityException("不允许访问内网地址: " + host);
            }
        }
        try {
            InetAddress addr = InetAddress.getByName(host);
            if (addr.isLoopbackAddress() || addr.isLinkLocalAddress() || addr.isSiteLocalAddress()) {
                throw new SecurityException("不允许访问内网地址: " + host);
            }
        } catch (SecurityException e) {
            throw e;
        } catch (Exception ignore) {
        }
    }

    /** 校验用户配置的远程 HTTP 地址，阻止访问本机和内网。 */
    public static void validateRemoteUri(URI uri) {
        if (uri == null || uri.getScheme() == null || uri.getHost() == null
                || !("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))) {
            throw new SecurityException("仅允许 HTTP/HTTPS 地址");
        }
        resolveAndValidate(uri.getHost());
    }
}
