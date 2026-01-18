package cn.iocoder.yudao.module.iot.framework.location.config;

import cn.iocoder.yudao.module.iot.framework.location.core.IotLocationClient;
import cn.iocoder.yudao.module.iot.framework.location.core.impl.BaiduLocationClientImpl;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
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
     * 创建百度地图客户端
     */
    @Bean
    public IotLocationClient baiduLocationClient(BaiduMapProperties properties,
                                                 RestTemplate restTemplate) {
        return new BaiduLocationClientImpl(properties, restTemplate);
    }

}