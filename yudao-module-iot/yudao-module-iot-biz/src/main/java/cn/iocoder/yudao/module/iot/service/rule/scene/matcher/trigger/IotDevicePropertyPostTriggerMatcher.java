package cn.iocoder.yudao.module.iot.service.rule.scene.matcher.trigger;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.rule.IotSceneRuleDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelNumericDataSpec;
import cn.iocoder.yudao.module.iot.enums.rule.IotSceneRuleTriggerTypeEnum;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotDataSpecsDataTypeEnum;

import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.rule.scene.matcher.IotSceneRuleMatcherHelper;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 设备属性上报触发器匹配器：处理设备属性数据上报的触发器匹配逻辑
 *
 * @author HUIHUI
 */
@Component
public class IotDevicePropertyPostTriggerMatcher implements IotSceneRuleTriggerMatcher {
    private static final Logger log = LoggerFactory.getLogger(IotDevicePropertyPostTriggerMatcher.class);

    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotDeviceService deviceService;

    @Override
    public IotSceneRuleTriggerTypeEnum getSupportedTriggerType() {
        return IotSceneRuleTriggerTypeEnum.DEVICE_PROPERTY_POST;
    }

    @Override
    public boolean matches(IotDeviceMessage message, IotSceneRuleDO.Trigger trigger) {
        // 【调试日志】输出完整的触发器配置
        log.info("[matches][触发器配置] triggerType: {}, productId: {}, deviceId: {}, identifier: {}, operator: {}, value: '{}', conditionGroups: {}",
                trigger.getType(), trigger.getProductId(), trigger.getDeviceId(),
                trigger.getIdentifier(), trigger.getOperator(), trigger.getValue(),
                trigger.getConditionGroups() != null ? trigger.getConditionGroups().size() : 0);

        // 1.1 基础参数校验
        if (!IotSceneRuleMatcherHelper.isBasicTriggerValid(trigger)) {
            IotSceneRuleMatcherHelper.logTriggerMatchFailure(message, trigger, "触发器基础参数无效");
            return false;
        }

        // 1.2 检查消息方法是否匹配
        if (!IotDeviceMessageMethodEnum.PROPERTY_POST.getMethod().equals(message.getMethod())) {
            IotSceneRuleMatcherHelper.logTriggerMatchFailure(message, trigger, "消息方法不匹配，期望: " +
                    IotDeviceMessageMethodEnum.PROPERTY_POST.getMethod() + ", 实际: " + message.getMethod());
            return false;
        }

        // 1.2.1 检查设备ID是否匹配（如果触发器指定了设备ID）
        if (trigger.getDeviceId() != null && !trigger.getDeviceId().equals(message.getDeviceId())) {
            IotSceneRuleMatcherHelper.logTriggerMatchFailure(message, trigger,
                    String.format("设备ID不匹配 - 期望: %d, 实际: %d", trigger.getDeviceId(), message.getDeviceId()));
            return false;
        }

        // 1.3 检查标识符是否匹配（可能在 trigger.identifier 或 conditionGroups 中）
        String triggerIdentifier = trigger.getIdentifier();
        String messageIdentifier = IotDeviceMessageUtils.getIdentifier(message);

        // 如果 trigger 级别没有 identifier，尝试从 conditionGroups 中获取
        if (StrUtil.isBlank(triggerIdentifier) && trigger.getConditionGroups() != null) {
            triggerIdentifier = extractIdentifierFromConditionGroups(trigger.getConditionGroups());
        }

        if (!IotSceneRuleMatcherHelper.isIdentifierMatched(triggerIdentifier, messageIdentifier)) {
            IotSceneRuleMatcherHelper.logTriggerMatchFailure(message, trigger, "标识符不匹配，期望: " +
                    triggerIdentifier + ", 实际: " + messageIdentifier);
            return false;
        }

        // 1.4 获取操作符和值（可能在 trigger 级别或 conditionGroups 中）
        String operator = trigger.getOperator();
        String value = trigger.getValue();

        // 如果 trigger 级别没有 operator/value，尝试从 conditionGroups 中获取
        if (!IotSceneRuleMatcherHelper.isTriggerOperatorAndValueValid(trigger) && trigger.getConditionGroups() != null) {
            Map<String, String> operatorAndValue = extractOperatorAndValueFromConditionGroups(
                    trigger.getConditionGroups(), triggerIdentifier);
            if (operatorAndValue != null) {
                operator = operatorAndValue.get("operator");
                value = operatorAndValue.get("value");
                log.info("[matches][从conditionGroups提取] identifier: {}, operator: {}, value: {}",
                        triggerIdentifier, operator, value);
            }
        }

        // 检查操作符和值是否有效
        if (StrUtil.isBlank(operator) || StrUtil.isBlank(value)) {
            IotSceneRuleMatcherHelper.logTriggerMatchFailure(message, trigger,
                    String.format("操作符或值无效 - operator: %s, value: %s, identifier: %s",
                            operator, value, triggerIdentifier));
            return false;
        }

        // 2.1 获取属性值 - 使用工具类方法正确提取属性值
        Object propertyValue = IotDeviceMessageUtils.extractPropertyValue(message, triggerIdentifier);
        if (propertyValue == null) {
            IotSceneRuleMatcherHelper.logTriggerMatchFailure(message, trigger, "消息中属性值为空或未找到指定属性");
            return false;
        }

        // 2.2 应用 Modbus 步长转换（与属性保存时使用相同的逻辑）
        Object convertedValue = applyModbusStepConversion(message, triggerIdentifier, propertyValue);

        // 2.3 使用条件评估器进行匹配（使用转换后的值）
        boolean matched = IotSceneRuleMatcherHelper.evaluateCondition(convertedValue, operator, value);
        if (matched) {
            IotSceneRuleMatcherHelper.logTriggerMatchSuccess(message, trigger);
        } else {
            IotSceneRuleMatcherHelper.logTriggerMatchFailure(message, trigger,
                    String.format("属性值条件不匹配 - 实际值: %s, 期望: %s %s", convertedValue, operator, value));
        }
        return matched;
    }

    /**
     * 应用 Modbus 步长转换
     * <p>
     * 该方法与 {@link cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyServiceImpl#applyModbusStepConversion}
     * 使用相同的逻辑，确保触发器匹配时使用的值与数据库保存的值一致
     *
     * @param message        设备消息
     * @param identifier     属性标识符
     * @param originalValue  原始属性值
     * @return 转换后的值
     */
    private Object applyModbusStepConversion(IotDeviceMessage message, String identifier, Object originalValue) {
        try {
            // 1. 获取设备信息（用于查询物模型）
            var device = deviceService.getDevice(message.getDeviceId());
            if (device == null || device.getProductId() == null) {
                return originalValue;
            }

            // 2. 获取物模型配置（从缓存中获取列表，然后查找匹配的）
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

            // 6. 解析步长值
            BigDecimal step = NumberUtil.toBigDecimal(stepStr);

            // 7. 转换原始值为 BigDecimal
            BigDecimal originalValueBd;
            if (originalValue instanceof Number) {
                originalValueBd = NumberUtil.toBigDecimal((Number) originalValue);
            } else {
                log.warn("[applyModbusStepConversion][无法转换的值类型] 设备: {}, 属性: {}, 值类型: {}",
                        message.getDeviceId(), identifier, originalValue.getClass().getName());
                return originalValue;
            }

            // 8. 应用步长转换：转换后的值 = 原始值 × 步长
            BigDecimal convertedValueBd = originalValueBd.multiply(step);

            // 9. 根据数据类型返回合适的数值类型
            Object convertedValue = IotDataSpecsDataTypeEnum.INT.getDataType().equals(dataType)
                    ? convertedValueBd.intValue() : convertedValueBd.floatValue();

            log.debug("[applyModbusStepConversion][应用步长转换] 设备: {}, 属性: {}, 原始值: {}, 步长: {}, 转换后: {}",
                    message.getDeviceId(), identifier, originalValue, step, convertedValue);

            return convertedValue;

        } catch (Exception e) {
            log.error("[applyModbusStepConversion][应用步长转换失败] 设备: {}, 属性: {}, 值: {}",
                    message.getDeviceId(), identifier, originalValue, e);
            return originalValue; // 转换失败时返回原始值
        }
    }

    /**
     * 从条件组中提取标识符
     */
    private String extractIdentifierFromConditionGroups(List<List<IotSceneRuleDO.TriggerCondition>> conditionGroups) {
        if (conditionGroups == null || conditionGroups.isEmpty()) {
            return null;
        }
        for (List<IotSceneRuleDO.TriggerCondition> group : conditionGroups) {
            if (group != null && !group.isEmpty()) {
                IotSceneRuleDO.TriggerCondition condition = group.get(0);
                if (StrUtil.isNotBlank(condition.getIdentifier())) {
                    return condition.getIdentifier();
                }
            }
        }
        return null;
    }

    /**
     * 从条件组中提取操作符和值
     */
    private Map<String, String> extractOperatorAndValueFromConditionGroups(
            List<List<IotSceneRuleDO.TriggerCondition>> conditionGroups, String targetIdentifier) {
        if (conditionGroups == null || conditionGroups.isEmpty() || StrUtil.isBlank(targetIdentifier)) {
            return null;
        }
        for (List<IotSceneRuleDO.TriggerCondition> group : conditionGroups) {
            if (group != null && !group.isEmpty()) {
                for (IotSceneRuleDO.TriggerCondition condition : group) {
                    if (targetIdentifier.equals(condition.getIdentifier())) {
                        Map<String, String> result = new HashMap<>();
                        result.put("operator", condition.getOperator());
                        result.put("value", condition.getParam());
                        return result;
                    }
                }
            }
        }
        return null;
    }

    @Override
    public int getPriority() {
        return 20; // 中等优先级
    }

}
