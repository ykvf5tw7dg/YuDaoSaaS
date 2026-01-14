package cn.iocoder.yudao.module.iot.enums.thingmodel;

import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * IoT Modbus 数据采集模式枚举
 *
 * @author 芋道源码
 */
@AllArgsConstructor
@Getter
public enum IotModbusCollectionModeEnum implements ArrayValuable<Integer> {

    /**
     * 定时轮询：服务器定时主动发送 Modbus 命令采集数据
     */
    POLLING(1, "定时轮询"),

    /**
     * 主动上报：设备主动上报数据，服务器被动接收
     */
    ACTIVE_REPORT(2, "主动上报");

    public static final Integer[] ARRAYS = Arrays.stream(values()).map(IotModbusCollectionModeEnum::getMode).toArray(Integer[]::new);

    /**
     * 采集模式
     */
    private final Integer mode;
    /**
     * 采集模式名称
     */
    private final String name;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    /**
     * 根据模式值获取枚举
     *
     * @param mode 模式值
     * @return 枚举对象
     */
    public static IotModbusCollectionModeEnum valueOf(Integer mode) {
        return Arrays.stream(values())
                .filter(modeEnum -> modeEnum.getMode().equals(mode))
                .findFirst()
                .orElse(null);
    }

}
