package cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelDataSpecs;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotDataSpecsDataTypeEnum;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelAccessModeEnum;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.List;

/**
 * IoT 物模型中的属性
 *
 * dataSpecs 和 dataSpecsList 之中必须传入且只能传入一个
 *
 * @author HUIHUI
 */
@Data
public class ThingModelProperty {

    /**
     * 属性标识符
     */
    @NotEmpty(message = "属性标识符不能为空")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9_]{0,31}$", message = "属性标识符只能由字母、数字和下划线组成，必须以字母开头，长度不超过 32 个字符")
    private String identifier;
    /**
     * 属性名称
     */
    @NotEmpty(message = "属性名称不能为空")
    private String name;
    /**
     * 云端可以对该属性进行的操作类型
     *
     * 枚举 {@link IotThingModelAccessModeEnum}
     */
    @NotEmpty(message = "操作类型不能为空")
    @InEnum(IotThingModelAccessModeEnum.class)
    private String accessMode;
    /**
     * 是否是标准品类的必选服务
     */
    private Boolean required;
    /**
     * 参数值的数据类型，与 dataSpecs 的 dataType 保持一致
     *
     * 枚举 {@link IotDataSpecsDataTypeEnum}
     */
    @NotEmpty(message = "数据类型不能为空")
    @InEnum(IotDataSpecsDataTypeEnum.class)
    private String dataType;
    /**
     * 数据类型（dataType）为非列表型（int、float、double、text、date、array）的数据规范存储在 dataSpecs 中
     */
    private ThingModelDataSpecs dataSpecs;
    /**
     * 数据类型（dataType）为列表型（enum、bool、struct）的数据规范存储在 dataSpecsList 中
     */
    private List<ThingModelDataSpecs> dataSpecsList;

    /**
     * Modbus 配置（仅当产品协议类型为 Modbus 时有效）
     */
    private ModbusConfig modbusConfig;

    /**
     * Modbus 寄存器配置
     */
    @Data
    public static class ModbusConfig {

        /**
         * 数据采集模式
         * <p>
         * 枚举 {@link cn.iocoder.yudao.module.iot.enums.thingmodel.IotModbusCollectionModeEnum}
         * 1-定时轮询，2-主动上报
         * <p>
         * 默认值：1（定时轮询）
         */
        private Integer collectionMode;

        /**
         * 功能码
         * <p>
         * 常用功能码：
         * 0x03 - 读保持寄存器（Read Holding Registers）
         * 0x04 - 读输入寄存器（Read Input Registers）
         * 0x01 - 读线圈（Read Coils）
         * 0x02 - 读离散输入（Read Discrete Inputs）
         * <p>
         * 默认值：3（读保持寄存器）
         */
        private Integer functionCode;

        /**
         * 寄存器地址（低位字节）
         */
        private Integer registerAddress;

        /**
         * 寄存器数量 / 线圈数量
         * <p>
         * 表示要读取的寄存器或线圈的数量
         * <p>
         * 默认值：1（读取 1 个寄存器/线圈）
         */
        private Integer registerCount;

        /**
         * 采集频率（秒）
         * <p>
         * 物模型属性级的轮询周期，单位：秒
         * <p>
         * 例如：60 表示每 60 秒轮询一次该属性
         * <p>
         * 默认值：300（5分钟）
         * <p>
         * 注意：仅在 collectionMode 为定时轮询时有效
         */
        private Integer pollingInterval;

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
         * 完整的数据帧（自动生成的HEX字符串，用于发送）
         */
        private String fullFrame;

        /**
         * CRC 校验码（自动生成的HEX字符串）
         */
        private String crcHex;

    }

}
