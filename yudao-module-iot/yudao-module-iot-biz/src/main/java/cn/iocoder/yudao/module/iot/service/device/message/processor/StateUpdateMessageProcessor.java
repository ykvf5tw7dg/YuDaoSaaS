package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.hutool.core.lang.Assert;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import com.google.common.base.Objects;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * 设备状态更新消息处理器
 * 
 * 处理 thing.state.update 消息，更新设备在线/离线状态
 * 
 * @author 芋道源码
 */
@Component
@Order(100)
@Slf4j
public class StateUpdateMessageProcessor implements IotDeviceMessageProcessor {

    @Resource
    private IotDeviceService deviceService;

    @Override
    public boolean supports(IotDeviceMessageContext context) {
        return Objects.equal(context.getMessage().getMethod(), 
            IotDeviceMessageMethodEnum.STATE_UPDATE.getMethod());
    }

    @Override
    public Object process(IotDeviceMessageContext context) {
        String stateStr = IotDeviceMessageUtils.getIdentifier(context.getMessage());
        Assert.notEmpty(stateStr, "设备状态不能为空");
        
        deviceService.updateDeviceState(context.getDevice(), Integer.valueOf(stateStr));
        
        log.debug("[StateUpdateMessageProcessor][设备状态更新] deviceId={}, state={}", 
            context.getDevice().getId(), stateStr);
        
        // TODO 芋艿：子设备的关联
        return null;
    }

    @Override
    public int getOrder() {
        return 100;
    }

}
