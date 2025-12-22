package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyService;
import com.google.common.base.Objects;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 属性上报消息处理器
 * 
 * 处理 thing.property.post 消息，保存设备属性数据
 * 
 * @author 芋道源码
 */
@Component
@Order(200)
@Slf4j
public class PropertyPostMessageProcessor implements IotDeviceMessageProcessor {

    @Resource
    private IotDevicePropertyService devicePropertyService;

    @Override
    public boolean supports(IotDeviceMessageContext context) {
        return Objects.equal(context.getMessage().getMethod(), 
            IotDeviceMessageMethodEnum.PROPERTY_POST.getMethod());
    }

    @Override
    public Object process(IotDeviceMessageContext context) {
        devicePropertyService.saveDeviceProperty(context.getDevice(), context.getMessage());
        
        log.debug("[PropertyPostMessageProcessor][属性上报] deviceId={}, params={}", 
            context.getDevice().getId(), context.getMessage().getParams());
        
        return null;
    }

    @Override
    public int getOrder() {
        return 200;
    }

}
