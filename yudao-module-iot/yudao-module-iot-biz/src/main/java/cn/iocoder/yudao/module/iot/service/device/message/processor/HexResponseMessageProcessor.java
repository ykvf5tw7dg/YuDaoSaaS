package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.hutool.core.map.MapUtil;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.util.ModbusUtils;
import cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyService;
import com.google.common.base.Objects;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * HEX 数据响应消息处理器（兜底处理器）
 * <p>
 * 处理 hex.response 消息。正常情况下，网关会在发送到消息总线前将 hex.response 转换为 thing.property.post。
 * 此处理器仅在网关转换失败时作为兜底处理，记录异常情况。
 * <p>
 * 如果消息中没有 propertyIdentifier（网关转换失败的典型情况），则直接丢弃消息并记录警告日志。
 * 
 * @author 芋道源码
 */
@Component
@Order(600)
@Slf4j
public class HexResponseMessageProcessor implements IotDeviceMessageProcessor {

    @Resource
    private IotDevicePropertyService devicePropertyService;

    @Override
    public boolean supports(IotDeviceMessageContext context) {
        return Objects.equal(context.getMessage().getMethod(), 
            IotDeviceMessageMethodEnum.HEX_RESPONSE.getMethod());
    }

    @Override
    public Object process(IotDeviceMessageContext context) {
        try {
            IotDeviceMessage message = context.getMessage();
            Map<String, Object> params = (Map<String, Object>) message.getParams();
            
            // 1. 参数校验
            if (params == null || params.isEmpty()) {
                log.warn("[HexResponseMessageProcessor][兜底处理器触发][消息参数为空，丢弃消息] deviceId: {}", 
                    context.getDevice().getId());
                return null;
            }
            
            // 2. 提取 HEX 响应数据
            String hexResponse = (String) params.get("hexResponse");
            String hexData = (String) params.get("hexData"); // 兼容网关解码器的字段名
            String actualHexResponse = hexResponse != null ? hexResponse : hexData;
            
            if (actualHexResponse == null || actualHexResponse.isEmpty()) {
                log.warn("[HexResponseMessageProcessor][兜底处理器触发][HEX 响应数据为空，丢弃消息] deviceId: {}, params: {}", 
                    context.getDevice().getId(), params);
                return null;
            }
            
            // 3. 提取属性标识符
            String propertyIdentifier = (String) params.get("propertyIdentifier");
            
            // 4. 如果没有 propertyIdentifier，说明网关转换失败，直接丢弃
            if (propertyIdentifier == null || propertyIdentifier.isEmpty()) {
                log.warn("[HexResponseMessageProcessor][兜底处理器触发][网关转换失败，无属性标识符，丢弃消息] " +
                        "设备: {}, deviceId: {}, hexResponse: {}, 原因: 网关未能将 hex.response 转换为 thing.property.post", 
                    context.getDevice().getDeviceName(), context.getDevice().getId(), actualHexResponse);
                return null;
            }
            
            // 5. 如果有 propertyIdentifier（理论上不应该到达这里，因为网关应该已经转换），则进行处理
            log.info("[HexResponseMessageProcessor][兜底处理器触发][收到带属性标识符的 HEX 响应] 设备: {}, 属性: {}, 数据: {}", 
                context.getDevice().getDeviceName(), propertyIdentifier, actualHexResponse);
            
            // 6. 解析 Modbus 响应数据
            Integer value = ModbusUtils.parseResponse(actualHexResponse);
            
            log.info("[HexResponseMessageProcessor][解析成功] 设备: {}, 属性: {}, 值: {}", 
                context.getDevice().getDeviceName(), propertyIdentifier, value);
            
            // 7. 构造属性上报消息并保存
            Map<String, Object> propertyData = MapUtil.of(propertyIdentifier, value);
            IotDeviceMessage propertyMessage = IotDeviceMessage.requestOf(
                IotDeviceMessageMethodEnum.PROPERTY_POST.getMethod(), 
                propertyData
            );
            propertyMessage.setDeviceId(context.getDevice().getId());
            propertyMessage.setTenantId(context.getDevice().getTenantId());
            propertyMessage.setReportTime(message.getReportTime());
            
            // 8. 保存设备属性
            devicePropertyService.saveDeviceProperty(context.getDevice(), propertyMessage);
            
            log.info("[HexResponseMessageProcessor][属性保存成功] 设备: {}, 属性: {}, 值: {}", 
                context.getDevice().getDeviceName(), propertyIdentifier, value);
            
            return value;
            
        } catch (Exception e) {
            log.error("[HexResponseMessageProcessor][处理 HEX 响应失败] 设备: {}, 消息: {}", 
                context.getDevice().getDeviceName(), context.getMessage(), e);
            return null;
        }
    }

    @Override
    public int getOrder() {
        return 600;
    }

}
