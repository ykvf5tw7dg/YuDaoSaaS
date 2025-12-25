package cn.iocoder.yudao.module.iot.core.enums;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * IoT 消息传递模式枚举
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum IotMessageDeliveryModeEnum implements ArrayValuable<Integer> {

    /**
     * PUSH 模式：适用于 MQTT 等长连接协议
     * 设备在线时有固定的 serverId，消息通过 serverId 路由到指定网关，实时推送
     */
    PUSH(1, "推送模式"),

    /**
     * PULL 模式：适用于 HTTP 等短连接协议
     * 设备无固定 serverId，无法主动推送
     * 下行消息存入"待拉取消息表"，设备通过定时轮询 API 拉取
     */
    PULL(2, "拉取模式");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(IotMessageDeliveryModeEnum::getMode)
            .toArray(Integer[]::new);

    /**
     * 模式
     */
    private final Integer mode;

    /**
     * 模式名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

}
