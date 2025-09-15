package cn.iocoder.yudao.module.iot.framework.baidumap.config;

import cn.iocoder.yudao.module.iot.framework.baidumap.core.BaiduMapClient;
import cn.iocoder.yudao.module.iot.framework.baidumap.core.impl.BaiduMapClientImpl;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * 百度地图模块的配置类
 *
 * @author alwayssuper
 */
@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(BaiduMapProperties.class)
public class BaiduMapConfiguration {

    /**
     * 创建百度地图专用的RestTemplate
     */
    @Bean("baiduMapRestTemplate")
    public RestTemplate baiduMapRestTemplate(BaiduMapProperties properties) {
        return new RestTemplateBuilder()
                .rootUri(properties.getBaseUrl())
                .connectTimeout(properties.getConnectTimeout())
                .readTimeout(properties.getReadTimeout())
                .build();
    }

    /**
     * 创建百度地图客户端
     */
    @Bean
    public BaiduMapClient baiduMapClient(BaiduMapProperties properties,
                                         RestTemplate baiduMapRestTemplate) {
        return new BaiduMapClientImpl(properties, baiduMapRestTemplate);
    }

}