package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import com.google.common.base.Objects;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 事件上报消息处理器
 * 
 * 处理 thing.event.post 消息，记录设备事件
 * 
 * @author 芋道源码
 */
@Component
@Order(300)
@Slf4j
public class EventPostMessageProcessor implements IotDeviceMessageProcessor {

    @Override
    public boolean supports(IotDeviceMessageContext context) {
        return Objects.equal(context.getMessage().getMethod(), 
            IotDeviceMessageMethodEnum.EVENT_POST.getMethod());
    }

    @Override
    public Object process(IotDeviceMessageContext context) {
        // TODO 芋艿：后续可扩展事件存储和规则引擎触发
        log.info("[EventPostMessageProcessor][事件上报] deviceId={}, params={}", 
            context.getDevice().getId(), context.getMessage().getParams());
        
        return null;
    }

    @Override
    public int getOrder() {
        return 300;
    }

}
