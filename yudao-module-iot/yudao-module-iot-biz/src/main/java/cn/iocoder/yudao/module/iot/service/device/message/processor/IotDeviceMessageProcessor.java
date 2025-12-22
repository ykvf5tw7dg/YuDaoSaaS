package cn.iocoder.yudao.module.iot.service.device.message.processor;

/**
 * IoT 设备消息处理器接口
 * 
 * 采用责任链模式，每个处理器负责处理特定类型的设备消息
 * 
 * @author 芋道源码
 */
public interface IotDeviceMessageProcessor {

    /**
     * 判断是否支持处理该消息
     * 
     * @param context 消息处理上下文
     * @return true-支持处理，false-不支持
     */
    boolean supports(IotDeviceMessageContext context);

    /**
     * 处理消息
     * 
     * @param context 消息处理上下文
     * @return 处理结果数据（可为 null）
     */
    Object process(IotDeviceMessageContext context);

    /**
     * 获取处理器优先级
     * 
     * 数字越小优先级越高，建议使用 100 的倍数便于插入新处理器
     * 
     * @return 优先级值
     */
    int getOrder();

}
