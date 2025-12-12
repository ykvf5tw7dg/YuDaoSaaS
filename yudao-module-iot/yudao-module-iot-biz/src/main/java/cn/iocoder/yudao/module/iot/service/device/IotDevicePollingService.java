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

}
