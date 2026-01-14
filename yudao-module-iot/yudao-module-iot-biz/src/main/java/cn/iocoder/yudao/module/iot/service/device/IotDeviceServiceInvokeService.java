package cn.iocoder.yudao.module.iot.service.device;

/**
 * IoT 设备服务调用 Service 接口
 *
 * @author 芋道源码
 */
public interface IotDeviceServiceInvokeService {

    /**
     * 调用设备服务（支持 Modbus RTU 协议）
     *
     * @param deviceId 设备ID
     * @param serviceIdentifier 服务标识符
     * @param inputParams 输入参数
     * @return 服务调用结果消息ID
     */
    String invokeDeviceService(Long deviceId, String serviceIdentifier, Object inputParams);

}
