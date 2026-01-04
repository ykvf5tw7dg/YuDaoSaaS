package cn.iocoder.yudao.module.iot.service.device;

/**
 * IoT 设备轮询 Service 接口
 * 
 * @author 芋道源码
 */
public interface IotDevicePollingService {

    /**
     * 启动设备轮询
     * 
     * @param deviceId 设备ID
     */
    void startDevicePolling(Long deviceId);

    /**
     * 停止设备轮询
     * 
     * @param deviceId 设备ID
     */
    void stopDevicePolling(Long deviceId);

    /**
     * 更新设备轮询间隔
     * 
     * @param deviceId 设备ID
     * @param pollingInterval 轮询间隔（秒）
     */
    void updateDevicePollingInterval(Long deviceId, Integer pollingInterval);

    /**
     * 执行单个设备的轮询任务
     * 
     * @param deviceId 设备ID
     */
    void pollDevice(Long deviceId);

    /**
     * 执行单个设备指定属性的轮询任务
     * 
     * @param deviceId 设备ID
     * @param propertyIdentifier 属性标识符，为null时轮询所有属性
     */
    void pollDevice(Long deviceId, String propertyIdentifier);

    /**
     * 处理设备状态变更事件
     * 
     * @param event 设备状态变更事件
     */
    void handleDeviceStateChanged(cn.iocoder.yudao.module.iot.service.device.event.IotDeviceStateChangedEvent event);

}
