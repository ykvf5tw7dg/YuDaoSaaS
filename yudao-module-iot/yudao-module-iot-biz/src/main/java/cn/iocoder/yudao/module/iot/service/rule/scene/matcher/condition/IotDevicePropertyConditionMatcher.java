package cn.iocoder.yudao.module.iot.service.rule.scene.matcher.condition;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePropertyDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.rule.IotSceneRuleDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelNumericDataSpec;
import cn.iocoder.yudao.module.iot.enums.rule.IotSceneRuleConditionTypeEnum;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotDataSpecsDataTypeEnum;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyService;
import cn.iocoder.yudao.module.iot.service.rule.scene.matcher.IotSceneRuleMatcherHelper;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;


/**
 * 设备属性条件匹配器：处理设备属性相关的子条件匹配逻辑
 *
 * @author HUIHUI
 */
@Component
@Slf4j
public class IotDevicePropertyConditionMatcher implements IotSceneRuleConditionMatcher {

    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotDeviceService deviceService;
    @Resource
    private IotDevicePropertyService devicePropertyService;

    @Override
    public IotSceneRuleConditionTypeEnum getSupportedConditionType() {
        return IotSceneRuleConditionTypeEnum.DEVICE_PROPERTY;
    }

    @Override
    public boolean matches(IotDeviceMessage message, IotSceneRuleDO.TriggerCondition condition) {
        // 1.1 基础参数校验
        if (!IotSceneRuleMatcherHelper.isBasicConditionValid(condition)) {
            IotSceneRuleMatcherHelper.logConditionMatchFailure(message, condition, "条件基础参数无效");
            return false;
        }

        // 1.2 检查操作符和参数是否有效
        if (!IotSceneRuleMatcherHelper.isConditionOperatorAndParamValid(condition)) {
            IotSceneRuleMatcherHelper.logConditionMatchFailure(message, condition, "操作符或参数无效");
            return false;
        }

        // 2. 获取属性值（优先从 Redis 获取已保存的转换后的值）
        Object propertyValue = getPropertyValueFromRedisOrMessage(message, condition.getIdentifier());
        if (propertyValue == null) {
            // 如果提取不到值，说明消息中没有该属性，匹配失败
            IotSceneRuleMatcherHelper.logConditionMatchFailure(message, condition, 
                    "消息中未找到属性: " + condition.getIdentifier());
            return false;
        }

        // 3. 使用条件评估器进行匹配（使用 Redis 中已转换的值或消息中的转换值）
        boolean matched = IotSceneRuleMatcherHelper.evaluateCondition(propertyValue, condition.getOperator(), condition.getParam());
        if (matched) {
            IotSceneRuleMatcherHelper.logConditionMatchSuccess(message, condition);
        } else {
            IotSceneRuleMatcherHelper.logConditionMatchFailure(message, condition, "设备属性条件不匹配");
        }
        return matched;
    }

    /**
     * 从消息中获取属性值并应用步长转换
     * <p>
     * 策略说明：
     * 由于属性保存和场景规则匹配是并行执行的，Redis 中可能还没有最新数据。
     * 因此直接从消息中提取原始值，并应用与属性保存相同的步长转换逻辑，
     * 确保场景规则匹配使用的值与数据库保存的值完全一致。
     * <p>
     * 优势：
     * - 不依赖 Redis 数据的保存时序
     * - 确保与数据库保存的值完全一致（使用相同的转换逻辑）
     * - 支持多属性上报场景
     * - 避免并发问题导致的匹配失败
     *
     * @param message    设备消息
     * @param identifier 属性标识符
     * @return 属性值（已转换），如果不存在则返回 null
     */
    private Object getPropertyValueFromRedisOrMessage(IotDeviceMessage message, String identifier) {
        try {
            // 从消息中提取原始值
            Object rawValue = IotDeviceMessageUtils.extractPropertyValue(message, identifier);
            if (rawValue == null) {
                log.debug("[getPropertyValueFromRedisOrMessage][消息中未找到属性] 设备: {}, 属性: {}",
                        message.getDeviceId(), identifier);
                return null;
            }

            // 应用 Modbus 步长转换（与属性保存时使用相同的逻辑）
            Object convertedValue = applyModbusStepConversion(message, identifier, rawValue);
            log.debug("[getPropertyValueFromRedisOrMessage][从消息提取并转换] 设备: {}, 属性: {}, 原始值: {}, 转换后: {}",
                    message.getDeviceId(), identifier, rawValue, convertedValue);
            return convertedValue;

        } catch (Exception e) {
            log.error("[getPropertyValueFromRedisOrMessage][获取属性值失败] 设备: {}, 属性: {}",
                    message.getDeviceId(), identifier, e);
            // 出错时尝试直接从消息中提取
            return IotDeviceMessageUtils.extractPropertyValue(message, identifier);
        }
    }

    @Override
    public int getPriority() {
        return 25; // 中等优先级
    }

    /**
     * 应用 Modbus 步长转换
     * <p>
     * 对于 Modbus 设备，解析后的原始值需要按照步长（step）进行转换
     * 该方法与 {@link cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyServiceImpl#applyModbusStepConversion}
     * 保持一致的转换逻辑，确保场景规则匹配时使用的值与保存到数据库的值相同
     *
     * @param message        设备消息
     * @param identifier     属性标识符
     * @param originalValue  原始属性值
     * @return 转换后的值
     */
    private Object applyModbusStepConversion(IotDeviceMessage message, String identifier, Object originalValue) {
        try {
            // 1. 获取设备信息
            IotDeviceDO device = deviceService.getDeviceFromCache(message.getDeviceId());
            if (device == null) {
                return originalValue;
            }

            // 2. 获取物模型配置
            List<IotThingModelDO> thingModels = thingModelService.getThingModelListByProductIdFromCache(device.getProductId());
            IotThingModelDO thingModel = CollUtil.findOne(thingModels, 
                    model -> identifier.equals(model.getIdentifier()));
            if (thingModel == null || thingModel.getProperty() == null) {
                return originalValue;
            }

            // 3. 检查是否有 Modbus 配置
            if (thingModel.getProperty().getModbusConfig() == null) {
                return originalValue;
            }

            // 4. 检查数据类型是否为数值型（只有数值型才需要应用步长）
            String dataType = thingModel.getProperty().getDataType();
            if (!ObjectUtils.equalsAny(dataType,
                    IotDataSpecsDataTypeEnum.INT.getDataType(),
                    IotDataSpecsDataTypeEnum.FLOAT.getDataType(),
                    IotDataSpecsDataTypeEnum.DOUBLE.getDataType())) {
                return originalValue;
            }

            // 5. 获取步长配置（只有数值类型才有 step 字段）
            if (thingModel.getProperty().getDataSpecs() == null) {
                return originalValue;
            }

            // 数值类型的 dataSpecs 应该是 ThingModelNumericDataSpec 类型
            if (!(thingModel.getProperty().getDataSpecs() instanceof ThingModelNumericDataSpec)) {
                return originalValue;
            }

            ThingModelNumericDataSpec numericSpec = (ThingModelNumericDataSpec) thingModel.getProperty().getDataSpecs();
            String stepStr = numericSpec.getStep();
            if (StrUtil.isBlank(stepStr)) {
                return originalValue; // 没有配置步长，不进行转换
            }

            // 6. 解析步长并进行转换
            double step = Double.parseDouble(stepStr);
            if (step == 1.0) {
                return originalValue; // 步长为 1，不需要转换
            }

            // 7. 将值转换为数值类型
            double numericValue;
            if (originalValue instanceof Number) {
                numericValue = ((Number) originalValue).doubleValue();
            } else if (originalValue instanceof String) {
                numericValue = Double.parseDouble((String) originalValue);
            } else {
                log.warn("[applyModbusStepConversion][无法转换的值类型] 属性: {}, 值类型: {}",
                        identifier, originalValue.getClass().getName());
                return originalValue;
            }

            // 8. 应用步长：原始值 * 步长
            double convertedValue = numericValue * step;

            log.debug("[applyModbusStepConversion][应用步长转换] 设备: {}, 属性: {}, 原始值: {}, 步长: {}, 转换后: {}",
                    device.getDeviceName(), identifier, numericValue, step, convertedValue);

            // 9. 根据数据类型返回对应的类型
            if (IotDataSpecsDataTypeEnum.INT.getDataType().equals(dataType)) {
                return (int) Math.round(convertedValue);
            } else if (IotDataSpecsDataTypeEnum.FLOAT.getDataType().equals(dataType)) {
                return (float) convertedValue;
            } else {
                return convertedValue; // DOUBLE
            }

        } catch (Exception e) {
            log.error("[applyModbusStepConversion][应用步长转换失败] 设备: {}, 属性: {}, 值: {}",
                    message.getDeviceId(), identifier, originalValue, e);
            return originalValue; // 转换失败时返回原始值
        }
    }

}
