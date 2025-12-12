package cn.iocoder.yudao.module.iot.service.device;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.mq.producer.IotDeviceMessageProducer;
import cn.iocoder.yudao.module.iot.core.util.ModbusUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.ThingModelService;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelTypeEnum;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * IoT 设备服务调用 Service 实现类
 *
 * @author 芋道源码
 */
@Slf4j
@Service
public class IotDeviceServiceInvokeServiceImpl implements IotDeviceServiceInvokeService {

    @Resource
    private IotDeviceService deviceService;
    @Resource
    private IotProductService productService;
    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotDeviceMessageProducer deviceMessageProducer;

    /**
     * 默认网关 serverId（从配置文件中读取）
     */
    @Value("${iot.gateway.default-server-id:}")
    private String defaultServerId;

    @Override
    public String invokeDeviceService(Long deviceId, String serviceIdentifier, Object inputParams) {
        try {
            // 1. 获取设备信息
            IotDeviceDO device = deviceService.getDevice(deviceId);
            if (device == null) {
                log.warn("[invokeDeviceService][设备不存在] deviceId: {}", deviceId);
                throw new IllegalArgumentException("设备不存在");
            }

            // 2. 获取产品信息
            IotProductDO product = productService.getProduct(device.getProductId());
            if (product == null) {
                log.warn("[invokeDeviceService][产品不存在] deviceId: {}, productId: {}", deviceId, device.getProductId());
                throw new IllegalArgumentException("产品不存在");
            }

            // 3. 获取物模型服务定义
            List<IotThingModelDO> thingModels = thingModelService.getThingModelListByProductId(product.getId());
            IotThingModelDO serviceModel = thingModels.stream()
                    .filter(model -> IotThingModelTypeEnum.SERVICE.getType().equals(model.getType()))
                    .filter(model -> serviceIdentifier.equals(model.getIdentifier()))
                    .findFirst()
                    .orElse(null);

            if (serviceModel == null || serviceModel.getService() == null) {
                log.warn("[invokeDeviceService][服务不存在] deviceId: {}, serviceIdentifier: {}", deviceId, serviceIdentifier);
                throw new IllegalArgumentException("服务不存在: " + serviceIdentifier);
            }

            ThingModelService service = serviceModel.getService();

            // 4. 检查是否配置了 Modbus
            if (service.getModbusConfig() != null) {
                // 使用 Modbus 协议调用服务
                return invokeServiceByModbus(device, product, service, serviceIdentifier);
            } else {
                // 使用标准 MQTT 消息调用服务
                return invokeServiceByMqtt(device, service, serviceIdentifier, inputParams);
            }

        } catch (Exception e) {
            log.error("[invokeDeviceService][调用设备服务异常] deviceId: {}, serviceIdentifier: {}", 
                    deviceId, serviceIdentifier, e);
            throw new RuntimeException("服务调用失败: " + e.getMessage(), e);
        }
    }

    /**
     * 通过 Modbus 协议调用服务
     */
    private String invokeServiceByModbus(IotDeviceDO device, IotProductDO product, 
                                         ThingModelService service, String serviceIdentifier) {
        ThingModelService.ModbusConfig modbusConfig = service.getModbusConfig();

        // 1. 生成 Modbus 命令
        String command;
        if (StrUtil.isNotBlank(modbusConfig.getFullFrame())) {
            // 使用完整帧（优先）
            command = modbusConfig.getFullFrame().replaceAll("\\s+", ""); // 移除空格
            log.info("[invokeServiceByModbus][使用完整帧] device: {}, service: {}, command: {}", 
                    device.getDeviceName(), serviceIdentifier, command);
        } else {
            // 根据功能码、地址、值生成命令
            Integer functionCode = modbusConfig.getFunctionCode();
            Integer registerAddress = modbusConfig.getRegisterAddress();
            Integer writeValue = modbusConfig.getWriteValue();

            if (functionCode == null || registerAddress == null || writeValue == null) {
                log.error("[invokeServiceByModbus][Modbus配置不完整] device: {}, service: {}, config: {}", 
                        device.getDeviceName(), serviceIdentifier, modbusConfig);
                throw new IllegalArgumentException("Modbus 配置不完整，请配置完整帧或功能码、地址、写入值");
            }

            // 生成写命令
            ModbusUtils.ModbusCommand modbusCommand;
            if (functionCode == 5 || functionCode == 6) {
                // 功能码 05/06: 写单个线圈/寄存器
                modbusCommand = ModbusUtils.generateWriteSingleCommand(
                        product.getModbusSlaveId(),
                        functionCode,
                        registerAddress,
                        writeValue
                );
            } else if (functionCode == 15 || functionCode == 16) {
                // 功能码 15/16: 写多个线圈/寄存器
                Integer registerCount = modbusConfig.getRegisterCount() != null ? modbusConfig.getRegisterCount() : 1;
                modbusCommand = ModbusUtils.generateWriteMultipleCommand(
                        product.getModbusSlaveId(),
                        functionCode,
                        registerAddress,
                        registerCount,
                        new byte[]{(byte) (writeValue >> 8), (byte) (writeValue & 0xFF)}
                );
            } else {
                throw new IllegalArgumentException("不支持的 Modbus 功能码: " + functionCode);
            }

            command = modbusCommand.getFullFrame();
            log.info("[invokeServiceByModbus][生成命令] device: {}, service: {}, command: {}", 
                    device.getDeviceName(), serviceIdentifier, command);
        }

        // 2. 发送 Modbus 命令到设备
        return sendModbusCommandToDevice(device, command, serviceIdentifier, modbusConfig);
    }

    /**
     * 通过 MQTT 消息调用服务（标准协议）
     */
    private String invokeServiceByMqtt(IotDeviceDO device, ThingModelService service, 
                                       String serviceIdentifier, Object inputParams) {
        try {
            // 构建服务调用参数
            Map<String, Object> params = new HashMap<>();
            params.put("identifier", serviceIdentifier);
            params.put("params", inputParams != null ? inputParams : Map.of());

            // 创建设备消息
            String requestId = cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils.generateMessageId();
            IotDeviceMessage message = IotDeviceMessage.requestOf(
                    requestId,
                    IotDeviceMessageMethodEnum.SERVICE_INVOKE.getMethod(),
                    params
            );
            message.setDeviceId(device.getId());
            message.setTenantId(device.getTenantId());
            message.setReportTime(LocalDateTime.now());

            // 设置 serverId
            String serverId = buildServerId(device);
            message.setServerId(serverId);

            // 发送消息到网关
            deviceMessageProducer.sendDeviceMessageToGateway(serverId, message);

            log.info("[invokeServiceByMqtt][发送服务调用] device: {}, service: {}, messageId: {}", 
                    device.getDeviceName(), serviceIdentifier, requestId);

            return requestId;
        } catch (Exception e) {
            log.error("[invokeServiceByMqtt][发送服务调用异常] device: {}, service: {}", 
                    device.getDeviceName(), serviceIdentifier, e);
            throw new RuntimeException("发送服务调用失败", e);
        }
    }

    /**
     * 发送 Modbus 命令到设备
     */
    private String sendModbusCommandToDevice(IotDeviceDO device, String hexCommand, 
                                            String serviceIdentifier, ThingModelService.ModbusConfig config) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("hexCommand", hexCommand);
            params.put("serviceIdentifier", serviceIdentifier);

            String requestId = cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils.generateMessageId();
            IotDeviceMessage message = IotDeviceMessage.requestOf(
                    requestId,
                    "modbus.service.invoke", // 新增方法类型
                    params
            );
            message.setDeviceId(device.getId());
            message.setTenantId(device.getTenantId());
            message.setReportTime(LocalDateTime.now());

            // 设置 serverId
            String serverId = buildServerId(device);
            message.setServerId(serverId);

            // 发送消息到网关
            deviceMessageProducer.sendDeviceMessageToGateway(serverId, message);

            log.info("[sendModbusCommandToDevice][发送Modbus服务命令] device: {}, service: {}, command: {}, serverId: {}, messageId: {}",
                    device.getDeviceName(), serviceIdentifier, hexCommand, serverId, requestId);

            return requestId;
        } catch (Exception e) {
            log.error("[sendModbusCommandToDevice][发送Modbus命令异常] device: {}, service: {}", 
                    device.getDeviceName(), serviceIdentifier, e);
            throw new RuntimeException("发送 Modbus 命令失败", e);
        }
    }

    /**
     * 构建 serverId
     */
    private String buildServerId(IotDeviceDO device) {
        // 策略1：使用配置的默认 serverId（推荐）
        if (StrUtil.isNotBlank(defaultServerId)) {
            return defaultServerId;
        }

        // 策略2：从设备配置中获取
        if (StrUtil.isNotBlank(device.getConfig())) {
            try {
                Map<String, Object> config = cn.iocoder.yudao.framework.common.util.json.JsonUtils.parseObject(
                        device.getConfig(), Map.class);
                if (config != null && config.containsKey("gatewayServerId")) {
                    String serverId = String.valueOf(config.get("gatewayServerId"));
                    if (StrUtil.isNotBlank(serverId)) {
                        return serverId;
                    }
                }
            } catch (Exception e) {
                log.warn("[buildServerId][解析设备配置失败] device: {}", device.getDeviceName(), e);
            }
        }

        // 策略3：返回 null，广播到所有网关
        log.warn("[buildServerId][未配置serverId，将广播到所有网关] device: {}", device.getDeviceName());
        return null;
    }

}
