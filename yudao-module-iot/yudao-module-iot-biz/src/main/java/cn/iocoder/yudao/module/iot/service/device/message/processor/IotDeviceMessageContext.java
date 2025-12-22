package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import lombok.Data;

/**
 * IoT 设备消息处理上下文
 * 
 * 封装消息处理过程中需要的所有信息
 * 
 * @author 芋道源码
 */
@Data
public class IotDeviceMessageContext {

    /**
     * 设备消息
     */
    private IotDeviceMessage message;

    /**
     * 设备信息
     */
    private IotDeviceDO device;

    /**
     * 处理结果
     */
    private Object result;

    /**
     * 是否停止传播（中断责任链）
     * 
     * 默认 false，如果设置为 true，则后续处理器不再执行
     */
    private boolean stopPropagation = false;

    public IotDeviceMessageContext(IotDeviceMessage message, IotDeviceDO device) {
        this.message = message;
        this.device = device;
    }

}
