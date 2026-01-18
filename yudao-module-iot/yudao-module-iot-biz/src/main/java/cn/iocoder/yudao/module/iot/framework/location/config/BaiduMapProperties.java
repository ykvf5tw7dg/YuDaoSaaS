package cn.iocoder.yudao.module.iot.framework.location.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

/**
 * 百度地图配置属性
 *
 * @author alwayssuper
 */
@ConfigurationProperties(prefix = "yudao.iot.baidu-map")
@Validated
@Data
public class BaiduMapProperties {

    /**
     * 百度地图API密钥 (access-key)
     */
    private String accessKey;

    /**
     * 百度地图API基础URL
     */
    private String baseUrl = "https://api.map.baidu.com";

    /**
     * 连接超时时间
     */
    private Duration connectTimeout = Duration.ofSeconds(10);

    /**
     * 读取超时时间
     */
    private Duration readTimeout = Duration.ofSeconds(30);

}