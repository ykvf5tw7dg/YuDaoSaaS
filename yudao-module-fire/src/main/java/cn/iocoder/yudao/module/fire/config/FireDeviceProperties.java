package cn.iocoder.yudao.module.fire.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 消防设备 IoT 配置属性
 *
 * @author eli
 */
@Data
@Component
@ConfigurationProperties(prefix = "yudao.fire")
public class FireDeviceProperties {

    /**
     * 默认产品 ID（创建设备时自动填充）
     */
    private Long defaultProductId;

    /**
     * 默认产品 Key（创建设备时自动填充）
     */
    private String defaultProductKey;

    /**
     * 默认设备分组 ID（创建设备时自动关联，可选）
     */
    private Long defaultDeviceGroupId;

}
