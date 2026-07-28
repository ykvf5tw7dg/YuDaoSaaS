package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums;

import cn.hutool.core.util.ObjectUtil;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * IoT 消防主机类型枚举
 *
 * 对应协议附录1
 *
 * @author eli
 */
@RequiredArgsConstructor
@Getter
public enum IotFireHostTypeEnum {

    TAIHEAN((byte) 0xFF, "泰和安"),
    HAIWAN((byte) 0xFE, "海湾"),
    HAIWAN_H((byte) 0xFD, "海湾H"),
    SHANYING((byte) 0xFC, "山鹰"),
    OTHER(null, "其它");

    /**
     * 主机标识
     */
    private final Byte hostId;
    /**
     * 名称
     */
    private final String name;

    /**
     * 根据主机标识获取枚举
     *
     * @param hostId 主机标识
     * @return 枚举值（找不到返回 OTHER）
     */
    public static IotFireHostTypeEnum of(Byte hostId) {
        for (IotFireHostTypeEnum value : values()) {
            if (ObjectUtil.equal(value.hostId, hostId)) {
                return value;
            }
        }
        return OTHER;
    }

}
