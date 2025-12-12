package cn.iocoder.yudao.module.iot.service.device.property;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.ObjectUtils;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.property.IotDevicePropertyHistoryListReqVO;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.property.IotDevicePropertyRespVO;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePropertyDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelDateOrTextDataSpecs;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.dataType.ThingModelNumericDataSpec;
import cn.iocoder.yudao.module.iot.dal.redis.device.DevicePropertyRedisDAO;
import cn.iocoder.yudao.module.iot.dal.redis.device.DeviceReportTimeRedisDAO;
import cn.iocoder.yudao.module.iot.dal.redis.device.DeviceServerIdRedisDAO;
import cn.iocoder.yudao.module.iot.dal.tdengine.IotDevicePropertyMapper;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotDataSpecsDataTypeEnum;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelTypeEnum;
import cn.iocoder.yudao.module.iot.framework.tdengine.core.TDengineTableField;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.*;

/**
 * IoT 设备【属性】数据 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Slf4j
public class IotDevicePropertyServiceImpl implements IotDevicePropertyService {

    /**
     * 物模型的数据类型，与 TDengine 数据类型的映射关系
     *
     * @see <a href="https://docs.taosdata.com/reference/taos-sql/data-type/">TDEngine 数据类型</a>
     */
    private static final Map<String, String> TYPE_MAPPING = MapUtil.<String, String>builder()
            .put(IotDataSpecsDataTypeEnum.INT.getDataType(), TDengineTableField.TYPE_INT)
            .put(IotDataSpecsDataTypeEnum.FLOAT.getDataType(), TDengineTableField.TYPE_FLOAT)
            .put(IotDataSpecsDataTypeEnum.DOUBLE.getDataType(), TDengineTableField.TYPE_DOUBLE)
            .put(IotDataSpecsDataTypeEnum.ENUM.getDataType(), TDengineTableField.TYPE_TINYINT)
            .put(IotDataSpecsDataTypeEnum.BOOL.getDataType(), TDengineTableField.TYPE_TINYINT)
            .put(IotDataSpecsDataTypeEnum.TEXT.getDataType(), TDengineTableField.TYPE_VARCHAR)
            .put(IotDataSpecsDataTypeEnum.DATE.getDataType(), TDengineTableField.TYPE_TIMESTAMP)
            .put(IotDataSpecsDataTypeEnum.STRUCT.getDataType(), TDengineTableField.TYPE_VARCHAR)
            .put(IotDataSpecsDataTypeEnum.ARRAY.getDataType(), TDengineTableField.TYPE_VARCHAR)
            .build();

    @Resource
    private IotThingModelService thingModelService;
    @Resource
    @Lazy  // 延迟加载，解决循环依赖
    private IotProductService productService;

    @Resource
    private DevicePropertyRedisDAO deviceDataRedisDAO;
    @Resource
    private DeviceReportTimeRedisDAO deviceReportTimeRedisDAO;
    @Resource
    private DeviceServerIdRedisDAO deviceServerIdRedisDAO;

    @Resource
    private IotDevicePropertyMapper devicePropertyMapper;

    // ========== 设备属性相关操作 ==========

    @Override
    public void defineDevicePropertyData(Long productId) {
        // 1.1 查询产品和物模型
        IotProductDO product = productService.validateProductExists(productId);
        List<IotThingModelDO> thingModels = filterList(thingModelService.getThingModelListByProductId(productId),
                thingModel -> IotThingModelTypeEnum.PROPERTY.getType().equals(thingModel.getType()));
        // 1.2 解析 DB 里的字段
        List<TDengineTableField> oldFields = new ArrayList<>();
        try {
            oldFields.addAll(devicePropertyMapper.getProductPropertySTableFieldList(product.getId()));
        } catch (Exception e) {
            if (!e.getMessage().contains("Table does not exist")) {
                throw e;
            }
        }

        // 2.1 情况一：如果是新增的时候，需要创建表
        List<TDengineTableField> newFields = buildTableFieldList(thingModels);
        if (CollUtil.isEmpty(oldFields)) {
            if (CollUtil.isEmpty(newFields)) {
                log.info("[defineDevicePropertyData][productId({}) 没有需要定义的属性]", productId);
                return;
            }
            devicePropertyMapper.createProductPropertySTable(product.getId(), newFields);
            return;
        }
        // 2.2 情况二：如果是修改的时候，需要更新表
        devicePropertyMapper.alterProductPropertySTable(product.getId(), oldFields, newFields);
    }

    private List<TDengineTableField> buildTableFieldList(List<IotThingModelDO> thingModels) {
        return convertList(thingModels, thingModel -> {
            TDengineTableField field = new TDengineTableField(
                    StrUtil.toUnderlineCase(thingModel.getIdentifier()), // TDengine 字段默认都是小写
                    TYPE_MAPPING.get(thingModel.getProperty().getDataType()));
            String dataType = thingModel.getProperty().getDataType();
            if (Objects.equals(dataType, IotDataSpecsDataTypeEnum.TEXT.getDataType())) {
                field.setLength(((ThingModelDateOrTextDataSpecs) thingModel.getProperty().getDataSpecs()).getLength());
            } else if (ObjectUtils.equalsAny(dataType, IotDataSpecsDataTypeEnum.STRUCT.getDataType(),
                    IotDataSpecsDataTypeEnum.ARRAY.getDataType())) {
                field.setLength(TDengineTableField.LENGTH_VARCHAR);
            }
            return field;
        });
    }

    @Override
    public void saveDeviceProperty(IotDeviceDO device, IotDeviceMessage message) {
        if (!(message.getParams() instanceof Map)) {
            log.error("[saveDeviceProperty][消息内容({}) 的 data 类型不正确]", message);
            return;
        }

        // 1. 根据物模型，拼接合法的属性
        // TODO @芋艿：【待定 004】赋能后，属性到底以 thingModel 为准（ik），还是 db 的表结构为准（tl）？
        List<IotThingModelDO> thingModels = thingModelService.getThingModelListByProductIdFromCache(device.getProductId());
        Map<String, Object> properties = new HashMap<>();
        ((Map<?, ?>) message.getParams()).forEach((key, value) -> {
            IotThingModelDO thingModel = CollUtil.findOne(thingModels, o -> o.getIdentifier().equals(key));
            if (thingModel == null || thingModel.getProperty() == null) {
                log.error("[saveDeviceProperty][消息({}) 的属性({}) 不存在]", message, key);
                return;
            }
            
            // 处理属性值：应用 Modbus 步长转换（如果有）
            Object processedValue = applyModbusStepConversion(value, thingModel);
            
            if (ObjectUtils.equalsAny(thingModel.getProperty().getDataType(),
                    IotDataSpecsDataTypeEnum.STRUCT.getDataType(), IotDataSpecsDataTypeEnum.ARRAY.getDataType())) {
                // 特殊：STRUCT 和 ARRAY 类型，在 TDengine 里，有没对应数据类型，只能通过 JSON 来存储
                properties.put((String) key, JsonUtils.toJsonString(processedValue));
            } else {
                properties.put((String) key, processedValue);
            }
        });
        if (CollUtil.isEmpty(properties)) {
            log.error("[saveDeviceProperty][消息({}) 没有合法的属性]", message);
            return;
        }

        // 2.1 保存设备属性【数据】
        try {
            devicePropertyMapper.insert(device, properties, LocalDateTimeUtil.toEpochMilli(message.getReportTime()));
        } catch (Throwable e) {
            // 如果表不存在，自动创建表后重试
            if (isTableNotExistException(e)) {
                log.warn("[saveDeviceProperty][TDengine 表不存在，自动创建表] 产品ID: {}, 设备ID: {}, 异常类型: {}", 
                        device.getProductId(), device.getId(), e.getClass().getName());
                try {
                    // 自动创建表
                    defineDevicePropertyData(device.getProductId());
                    // 重试插入
                    devicePropertyMapper.insert(device, properties, LocalDateTimeUtil.toEpochMilli(message.getReportTime()));
                    log.info("[saveDeviceProperty][表创建成功，数据已保存] 产品ID: {}, 设备ID: {}", 
                            device.getProductId(), device.getId());
                } catch (Throwable retryException) {
                    log.error("[saveDeviceProperty][创建表或重试插入失败] 产品ID: {}, 设备ID: {}", 
                            device.getProductId(), device.getId(), retryException);
                    throw retryException;
                }
            } else {
                // 其他异常直接抛出
                log.error("[saveDeviceProperty][保存设备属性失败，非表不存在错误] 产品ID: {}, 设备ID: {}, 异常类型: {}, 异常消息: {}", 
                        device.getProductId(), device.getId(), e.getClass().getName(), e.getMessage());
                throw e;
            }
        }

        // 2.2 保存设备属性【日志】
        Map<String, IotDevicePropertyDO> properties2 = convertMap(properties.entrySet(), Map.Entry::getKey, entry ->
                IotDevicePropertyDO.builder().value(entry.getValue()).updateTime(message.getReportTime()).build());
        deviceDataRedisDAO.putAll(device.getId(), properties2);
    }

    @Override
    public Map<String, IotDevicePropertyDO> getLatestDeviceProperties(Long deviceId) {
        return deviceDataRedisDAO.get(deviceId);
    }

    @Override
    public List<IotDevicePropertyRespVO> getHistoryDevicePropertyList(IotDevicePropertyHistoryListReqVO listReqVO) {
        try {
            return devicePropertyMapper.selectListByHistory(listReqVO);
        } catch (Exception exception) {
            if (isTableNotExistException(exception)) {
                return Collections.emptyList();
            }
            throw exception;
        }
    }

    /**
     * 检查异常是否为 "表不存在" 错误
     * <p>
     * TDengine 的表不存在错误可能被包装在多层异常中，需要检查整个异常链
     *
     * @param e 异常对象
     * @return 如果是表不存在错误，返回 true；否则返回 false
     */
    private boolean isTableNotExistException(Throwable e) {
        if (e == null) {
            return false;
        }
        
        // 检查当前异常的消息
        String message = e.getMessage();
        if (message != null && message.contains("Table does not exist")) {
            log.debug("[isTableNotExistException][匹配到表不存在错误] 异常类型: {}, 消息: {}", 
                    e.getClass().getName(), message);
            return true;
        }
        
        // 检查异常链中的所有原因异常
        Throwable cause = e.getCause();
        int depth = 0;
        while (cause != null && depth < 10) { // 限制深度，防止无限循环
            String causeMessage = cause.getMessage();
            if (causeMessage != null && causeMessage.contains("Table does not exist")) {
                log.debug("[isTableNotExistException][在异常链中匹配到表不存在错误] 深度: {}, 异常类型: {}, 消息: {}", 
                        depth, cause.getClass().getName(), causeMessage);
                return true;
            }
            cause = cause.getCause();
            depth++;
        }
        
        return false;
    }

    /**
     * 应用 Modbus 步长转换
     * <p>
     * 对于 Modbus 设备，解析后的原始值需要按照步长（step）进行转换
     * 例如：原始值 2400，步长 0.1，转换后为 240.0
     *
     * @param value      属性值
     * @param thingModel 物模型
     * @return 转换后的值
     */
    private Object applyModbusStepConversion(Object value, IotThingModelDO thingModel) {
        try {
            // 1. 检查是否有 Modbus 配置
            if (thingModel.getProperty() == null || thingModel.getProperty().getModbusConfig() == null) {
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
                log.warn("[applyModbusStepConversion][无法转换的值类型] 属性: {}, 值类型: {}",
                        thingModel.getIdentifier(), value.getClass().getName());
                return value;
            }

            // 6. 应用步长：原始值 * 步长
            double convertedValue = numericValue * step;

            log.info("[applyModbusStepConversion][应用步长转换] 属性: {}, 原始值: {}, 步长: {}, 转换后: {}",
                    thingModel.getIdentifier(), numericValue, step, convertedValue);

            // 7. 根据数据类型返回对应的类型
            if (IotDataSpecsDataTypeEnum.INT.getDataType().equals(dataType)) {
                return (int) Math.round(convertedValue);
            } else if (IotDataSpecsDataTypeEnum.FLOAT.getDataType().equals(dataType)) {
                return (float) convertedValue;
            } else {
                return convertedValue; // DOUBLE
            }

        } catch (Exception e) {
            log.error("[applyModbusStepConversion][应用步长转换失败] 属性: {}, 值: {}",
                    thingModel.getIdentifier(), value, e);
            return value; // 转换失败时返回原始值
        }
    }

    // ========== 设备时间相关操作 ==========

    @Override
    public Set<Long> getDeviceIdListByReportTime(LocalDateTime maxReportTime) {
        return deviceReportTimeRedisDAO.range(maxReportTime);
    }

    @Override
    @Async
    public void updateDeviceReportTimeAsync(Long id, LocalDateTime reportTime) {
        deviceReportTimeRedisDAO.update(id, reportTime);
    }

    @Override
    public void updateDeviceServerIdAsync(Long id, String serverId) {
        if (StrUtil.isEmpty(serverId)) {
            return;
        }
        deviceServerIdRedisDAO.update(id, serverId);
    }

    @Override
    public String getDeviceServerId(Long id) {
        return deviceServerIdRedisDAO.get(id);
    }

}