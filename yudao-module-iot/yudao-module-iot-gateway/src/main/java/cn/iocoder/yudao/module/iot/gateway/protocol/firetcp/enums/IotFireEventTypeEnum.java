package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * IoT 消防事件类型枚举
 *
 * 对应协议附录3
 *
 * @author eli
 */
@RequiredArgsConstructor
@Getter
public enum IotFireEventTypeEnum {

    ALARM((short) 0x0000, "报警"),
    FAULT_RECOVER((short) 0x0001, "故障恢复"),
    FAULT((short) 0x0002, "故障"),
    MODULE_ON((short) 0x000A, "模块开启"),
    MODULE_OFF((short) 0x000B, "模块关闭"),
    AUTO_ALLOW((short) 0x000D, "自动允许"),
    AUTO_FORBID((short) 0x000E, "自动禁止"),
    MANUAL_ALLOW((short) 0x000F, "手动允许"),
    MANUAL_FORBID((short) 0x0010, "手动禁止"),
    RESET((short) 0x0011, "复位"),
    SOUND_OFF((short) 0x0009, "消音");

    /**
     * 事件类型
     */
    private final Short type;
    /**
     * 名称
     */
    private final String name;

    /**
     * 根据事件类型获取枚举
     *
     * @param type 事件类型
     * @return 枚举值（找不到返回 null）
     */
    public static IotFireEventTypeEnum of(Short type) {
        return ArrayUtil.firstMatch(e -> e.getType().equals(type), values());
    }

}
