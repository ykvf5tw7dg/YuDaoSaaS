package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import com.google.common.base.Objects;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * HEX 数据响应消息处理器
 * 
 * 处理 hex.response 消息，记录 Modbus 响应数据
 * 
 * @author 芋道源码
 */
@Component
@Order(600)
@Slf4j
public class HexResponseMessageProcessor implements IotDeviceMessageProcessor {

    @Override
    public boolean supports(IotDeviceMessageContext context) {
        return Objects.equal(context.getMessage().getMethod(), 
            IotDeviceMessageMethodEnum.HEX_RESPONSE.getMethod());
    }

    @Override
    public Object process(IotDeviceMessageContext context) {
        // TODO @芋艿：完善 Modbus 响应处理，关联到具体的属性
        // 当前只记录日志，后续需要根据请求-响应映射，将值更新到对应的属性
        log.info("[HexResponseMessageProcessor][收到 HEX 响应] 设备: {}, 数据: {}", 
            context.getDevice().getDeviceName(), context.getMessage().getParams());
        
        return null;
    }

    @Override
    public int getOrder() {
        return 600;
    }

}
