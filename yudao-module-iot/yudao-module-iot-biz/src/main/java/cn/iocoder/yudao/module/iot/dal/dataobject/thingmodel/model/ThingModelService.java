package cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelServiceCallTypeEnum;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.List;

/**
 * IoT 物模型中的服务
 *
 * @author HUIHUI
 */
@Data
public class ThingModelService {

    /**
     * 服务标识符
     */
    @NotEmpty(message = "服务标识符不能为空")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9_]{0,31}$", message = "服务标识符只能由字母、数字和下划线组成，必须以字母开头，长度不超过 32 个字符")
    private String identifier;
    /**
     * 服务名称
     */
    @NotEmpty(message = "服务名称不能为空")
    private String name;
    /**
     * 是否是标准品类的必选服务
     */
    private Boolean required;
    /**
     * 调用类型
     *
     * 枚举 {@link IotThingModelServiceCallTypeEnum}
     */
    @NotEmpty(message = "调用类型不能为空")
    @InEnum(IotThingModelServiceCallTypeEnum.class)
    private String callType;
    /**
     * 服务的输入参数
     *
     * 输入参数定义服务调用时所需提供的信息，用于控制设备行为或执行特定任务
     */
    @Valid
    private List<ThingModelParam> inputParams;
    /**
     * 服务的输出参数
     *
     * 输出参数定义服务调用后返回的结果或反馈信息，用于确认操作结果或提供额外的信息。
     */
    @Valid
    private List<ThingModelParam> outputParams;
    /**
     * 标识设备需要执行的具体操作
     */
    private String method;
    /**
     * Modbus 配置
     * <p>
     * 用于配置服务的 Modbus 命令参数
     */
    @Valid
    private ModbusConfig modbusConfig;

    /**
     * Modbus 配置类
     */
    @Data
    public static class ModbusConfig {
        /**
         * 功能码
         * <p>
         * 常用功能码：
         * - 05 (0x05): 写单个线圈（用于继电器开关）
         * - 06 (0x06): 写单个保持寄存器
         * - 15 (0x0F): 写多个线圈
         * - 16 (0x10): 写多个保持寄存器
         */
        private Integer functionCode;

        /**
         * 寄存器地址
         * <p>
         * 要操作的寄存器起始地址
         */
        private Integer registerAddress;

        /**
         * 写入值
         * <p>
         * 功能码 05：0xFF00(闭合) 或 0x0000(断开)
         * 功能码 06：实际要写入的值
         */
        private Integer writeValue;

        /**
         * 寄存器数量
         * <p>
         * 功能码 15、16 时使用
         */
        private Integer registerCount;

        /**
         * 字节序
         * <p>
         * 枚举 {@link cn.iocoder.yudao.module.iot.enums.modbus.ModbusByteOrderEnum}
         * 1-大端模式（Big Endian，高位字节在前），2-小端模式（Little Endian，低位字节在前）
         * <p>
         * 默认值：1（大端模式，Modbus 标准）
         */
        private Integer byteOrder;

        /**
         * 完整帧（十六进制字符串）
         * <p>
         * 如果配置了完整帧，则直接使用该帧，忽略其他字段
         * 例如："40050000FF008 3 2B"
         */
        private String fullFrame;

        /**
         * CRC 校验（十六进制）
         * <p>
         * 预先计算的 CRC 校验码，可选
         */
        private String crcHex;
    }

}
