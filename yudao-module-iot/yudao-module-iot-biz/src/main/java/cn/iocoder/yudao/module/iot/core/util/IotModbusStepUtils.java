package cn.iocoder.yudao.module.iot.core.util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelNumericDataSpec;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotDataSpecsDataTypeEnum;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * IoT Modbus 步长转换工具类
 * <p>
 * 用于统一处理 Modbus 设备属性值的步长转换逻辑
 * 对于 Modbus 设备，解析后的原始值需要按照步长（step）进行转换
 * 例如：原始值 2400，步长 0.1，转换后为 240.0
 *
 * @author 芋道源码
 */
@Slf4j
public class IotModbusStepUtils {

    /**
     * 应用 Modbus 步长转换
     * <p>
     * 对于 Modbus 设备，解析后的原始值需要按照步长（step）进行转换
     * 该方法提供统一的转换逻辑，确保在不同场景下使用的值保持一致
     *
     * @param value           属性值
     * @param thingModel      物模型
     * @param identifierForLog 属性标识符（用于日志）
     * @return 转换后的值
     */
    public static Object applyStepConversion(Object value, IotThingModelDO thingModel, String identifierForLog) {
        try {
            // 1. 检查是否有 Modbus 配置
            if (thingModel == null || thingModel.getProperty() == null 
                    || thingModel.getProperty().getModbusConfig() == null) {
                return value;
            }

            // 2. 检查数据类型是否为数值型（只有数值型才需要应用步长）
            String dataType = thingModel.getProperty().getDataType();
            if (!ObjectUtils.equalsAny(dataType,
                    IotDataSpecsDataTypeEnum.INT.getDataType(),
                    IotDataSpecsDataTypeEnum.FLOAT.getDataType(),
                    IotDataSpecsDataTypeEnum.DOUBLE.getDataType())) {
                return value;
            }

            // 3. 获取步长配置（只有数值类型才有 step 字段）
            if (thingModel.getProperty().getDataSpecs() == null) {
                return value;
            }

            // 数值类型的 dataSpecs 应该是 ThingModelNumericDataSpec 类型
            if (!(thingModel.getProperty().getDataSpecs() instanceof ThingModelNumericDataSpec)) {
                return value;
            }

            ThingModelNumericDataSpec numericSpec = (ThingModelNumericDataSpec) thingModel.getProperty().getDataSpecs();
            String stepStr = numericSpec.getStep();
            if (StrUtil.isBlank(stepStr)) {
                return value; // 没有配置步长，不进行转换
            }

            // 4. 解析步长并进行转换
            double step = Double.parseDouble(stepStr);
            if (step == 1.0) {
                return value; // 步长为 1，不需要转换
            }

            // 5. 将值转换为数值类型
            double numericValue;
            if (value instanceof Number) {
                numericValue = ((Number) value).doubleValue();
            } else if (value instanceof String) {
                numericValue = Double.parseDouble((String) value);
            } else {
                log.warn("[applyStepConversion][无法转换的值类型] 属性: {}, 值类型: {}",
                        identifierForLog, value.getClass().getName());
                return value;
            }

            // 6. 应用步长：原始值 * 步长
            double convertedValue = numericValue * step;

            log.debug("[applyStepConversion][应用步长转换] 属性: {}, 原始值: {}, 步长: {}, 转换后: {}",
                    identifierForLog, numericValue, step, convertedValue);

            // 7. 根据数据类型返回对应的类型
            if (IotDataSpecsDataTypeEnum.INT.getDataType().equals(dataType)) {
                return (int) Math.round(convertedValue);
            } else if (IotDataSpecsDataTypeEnum.FLOAT.getDataType().equals(dataType)) {
                return (float) convertedValue;
            } else {
                return convertedValue; // DOUBLE
            }

        } catch (Exception e) {
            log.error("[applyStepConversion][应用步长转换失败] 属性: {}, 值: {}",
                    identifierForLog, value, e);
            return value; // 转换失败时返回原始值
        }
    }

    /**
     * 应用 Modbus 步长转换（通过物模型列表查找）
     * <p>
     * 从物模型列表中查找指定标识符的物模型，然后应用步长转换
     *
     * @param value        属性值
     * @param thingModels  物模型列表
     * @param identifier   属性标识符
     * @return 转换后的值
     */
    public static Object applyStepConversion(Object value, List<IotThingModelDO> thingModels, String identifier) {
        if (CollUtil.isEmpty(thingModels) || StrUtil.isBlank(identifier)) {
            return value;
        }

        // 查找匹配的物模型
        IotThingModelDO thingModel = CollUtil.findOne(thingModels,
                model -> identifier.equals(model.getIdentifier()));

        if (thingModel == null) {
            return value;
        }

        return applyStepConversion(value, thingModel, identifier);
    }
}
