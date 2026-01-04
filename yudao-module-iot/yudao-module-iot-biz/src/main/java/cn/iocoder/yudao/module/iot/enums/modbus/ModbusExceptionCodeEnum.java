package cn.iocoder.yudao.module.iot.enums.modbus;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Modbus 异常码枚举
 * 
 * 当从站设备返回异常响应时，功能码最高位为1（原功能码 + 0x80），
 * 并在数据字段中包含一个异常码，说明错误原因
 * 
 * @author 芋道源码
 */
@Getter
@AllArgsConstructor
public enum ModbusExceptionCodeEnum {
    
    /**
     * 01 - 非法功能码
     * 请求的功能码不被从站支持
     */
    ILLEGAL_FUNCTION(0x01, "非法功能码", "请求的功能码不被从站支持"),
    
    /**
     * 02 - 非法数据地址
     * 请求的数据地址超出范围或不存在
     */
    ILLEGAL_DATA_ADDRESS(0x02, "非法数据地址", "请求的数据地址超出范围或不存在"),
    
    /**
     * 03 - 非法数据值
     * 请求的数据值超出允许范围
     */
    ILLEGAL_DATA_VALUE(0x03, "非法数据值", "请求的数据值超出允许范围"),
    
    /**
     * 04 - 从站设备故障
     * 从站设备在处理请求时发生不可恢复的错误
     */
    SLAVE_DEVICE_FAILURE(0x04, "从站设备故障", "从站设备在处理请求时发生不可恢复的错误"),
    
    /**
     * 05 - 确认
     * 从站已接受请求，正在处理中（长时间操作）
     */
    ACKNOWLEDGE(0x05, "确认", "从站已接受请求，正在处理中"),
    
    /**
     * 06 - 从站设备忙
     * 从站正在处理长时间的命令，请稍后重试
     */
    SLAVE_DEVICE_BUSY(0x06, "从站设备忙", "从站正在处理长时间的命令"),
    
    /**
     * 08 - 内存奇偶校验错误
     * 从站在读取扩展内存时检测到奇偶校验错误
     */
    MEMORY_PARITY_ERROR(0x08, "内存奇偶校验错误", "从站在读取扩展内存时检测到奇偶校验错误"),
    
    /**
     * 0A - 网关路径不可用
     * 网关无法为处理请求分配内部通信路径
     */
    GATEWAY_PATH_UNAVAILABLE(0x0A, "网关路径不可用", "网关无法为处理请求分配内部通信路径"),
    
    /**
     * 0B - 网关目标设备无响应
     * 网关目标设备未能响应
     */
    GATEWAY_TARGET_DEVICE_FAILED(0x0B, "网关目标设备无响应", "网关目标设备未能响应");
    
    /**
     * 异常码
     */
    private final int code;
    
    /**
     * 异常名称
     */
    private final String name;
    
    /**
     * 异常描述
     */
    private final String description;
    
    /**
     * 根据异常码获取枚举
     * 
     * @param code 异常码
     * @return 对应的枚举，如果不存在返回 null
     */
    public static ModbusExceptionCodeEnum fromCode(int code) {
        for (ModbusExceptionCodeEnum e : values()) {
            if (e.code == code) {
                return e;
            }
        }
        return null;
    }
    
    /**
     * 获取异常的完整描述
     * 
     * @return 格式：异常码(0xXX) - 异常名称：异常描述
     */
    public String getFullDescription() {
        return String.format("异常码(0x%02X) - %s：%s", code, name, description);
    }
}
