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

    /**
     * 是否开启消防协议原始消息记录（开启后，下行消息发送时若 Redis 中无 serverId，
     * 将使用 mock serverId 代替抛异常，使消息链路可以走通以记录原始报文）
     */
    private Boolean messageLogEnabled = false;

}
