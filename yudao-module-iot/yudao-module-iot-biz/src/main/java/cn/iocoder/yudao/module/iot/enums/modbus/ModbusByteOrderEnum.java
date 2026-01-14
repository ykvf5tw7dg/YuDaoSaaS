package cn.iocoder.yudao.module.iot.enums.modbus;


import cn.iocoder.yudao.framework.common.core.ArrayValuable;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;

/**
 * Modbus 字节序枚举
 *
 * 用于指定 Modbus CRC 校验码的字节顺序
 * 注意：Modbus 协议标准规定数据帧部分（寄存器地址、数量、值等）始终使用大端模式（高位在前）
 *       字节序参数仅影响 CRC 校验码的字节排列顺序
 *
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum ModbusByteOrderEnum implements ArrayValuable<Integer> {

    /**
     * ABCD 模式（大端 Big Endian）
     * CRC 字节顺序：高位在前，低位在后
     * 例如：CRC=0x840A 存储为 [0x84, 0x0A]
     * 完整帧示例：01 03 00 00 00 01 84 0A
     */
    BIG_ENDIAN(1, "ABCD", "CRC 高位在前"),

    /**
     * CDAB 模式（小端 Little Endian）- Modbus RTU 标准
     * CRC 字节顺序：低位在前，高位在后
     * 例如：CRC=0x840A 存储为 [0x0A, 0x84]
     * 完整帧示例：01 03 00 00 00 01 0A 84
     * 这是 Modbus RTU 标准推荐的 CRC 字节序
     */
    LITTLE_ENDIAN(2, "CDAB", "CRC 低位在前（Modbus 标准）");

    public static final Integer[] ARRAYS = Arrays.stream(values())
            .map(ModbusByteOrderEnum::getValue)
            .toArray(Integer[]::new);

    /**
     * 字节序值
     */
    private final Integer value;

    /**
     * 字节序名称
     */
    private final String name;

    /**
     * 字节序描述
     */
    private final String description;

    @Override
    public Integer[] array() {
        return ARRAYS;
    }

    /**
     * 根据值获取枚举
     *
     * @param value 字节序值
     * @return 对应的枚举，如果不存在返回 null
     */
    public static ModbusByteOrderEnum valueOf(Integer value) {
        return Arrays.stream(values())
                .filter(e -> e.getValue().equals(value))
                .findFirst()
                .orElse(null);
    }
}
