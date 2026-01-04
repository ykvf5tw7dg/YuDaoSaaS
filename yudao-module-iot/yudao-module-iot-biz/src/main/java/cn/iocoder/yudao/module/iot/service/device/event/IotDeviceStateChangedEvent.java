package cn.iocoder.yudao.module.iot.service.device.event;

import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

/**
 * IoT 设备状态变更事件
 * 
 * 用于解耦设备服务和轮询服务，当设备状态发生变更时发布此事件
 * 
 * @author 芋道源码
 */
@Getter
public class IotDeviceStateChangedEvent extends ApplicationEvent {

    /**
     * 设备 ID
     */
    private final Long deviceId;

    /**
     * 旧状态
     */
    private final Integer oldState;

    /**
     * 新状态
     */
    private final Integer newState;

    /**
     * 设备信息
     */
    private final IotDeviceDO device;

    public IotDeviceStateChangedEvent(Object source, IotDeviceDO device, Integer oldState, Integer newState) {
        super(source);
        this.device = device;
        this.deviceId = device.getId();
        this.oldState = oldState;
        this.newState = newState;
    }
}
