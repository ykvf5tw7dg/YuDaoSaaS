package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.enums;

import cn.hutool.core.util.ArrayUtil;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * IoT 消防下行动作枚举
 *
 * 对应协议附录5
 *
 * @author eli
 */
@RequiredArgsConstructor
@Getter
public enum IotFireDownstreamActionEnum {

    RESET((short) 0x0001, "复位"),
    SOUND_OFF((short) 0x0002, "消音"),
    SHIELD((short) 0x0003, "屏蔽"),
    BUS_START((short) 0x0005, "总线启动"),
    BUS_STOP((short) 0x0006, "总线停止"),
    MULTI_LINE_START((short) 0x0005, "多线启动"),
    MULTI_LINE_STOP((short) 0x0006, "多线停止"),
    MANUAL_SET((short) 0x0009, "手动设置"),
    AUTO_SET((short) 0x000A, "自动设置"),
    DEVICE_RESTART((short) 0x000B, "设备重启");

    /**
     * 下行动作
     */
    private final Short action;
    /**
     * 名称
     */
    private final String name;

    /**
     * 根据下行动作获取枚举
     *
     * @param action 下行动作
     * @return 枚举值（找不到返回 null）
     */
    public static IotFireDownstreamActionEnum of(Short action) {
        return ArrayUtil.firstMatch(e -> e.getAction().equals(action), values());
    }

}
