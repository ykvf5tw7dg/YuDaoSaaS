package cn.iocoder.yudao.module.iot.service.device.message;

import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePullMessageDO;

import java.util.List;

/**
 * IoT 设备待拉取消息 Service 接口
 *
 * @author 芋道源码
 */
public interface IotDevicePullMessageService {

    /**
     * 保存离线消息
     *
     * @param message 设备消息
     * @param device 设备信息
     */
    void savePullMessage(IotDeviceMessage message, IotDeviceDO device);

    /**
     * 拉取设备待处理消息（仅返回 PENDING 状态）
     *
     * @param deviceId 设备 ID
     * @param limit 拉取数量限制
     * @return 待拉取消息列表
     */
    List<IotDevicePullMessageDO> pullMessages(Long deviceId, Integer limit);

    /**
     * 确认消息已处理
     *
     * @param messageId 消息 ID（离线消息表的主键 ID）
     * @param deviceId 设备 ID
     */
    void confirmMessage(Long messageId, Long deviceId);

    /**
     * 重置超时的 PULLED 消息为 PENDING（定时任务调用）
     *
     * @return 重置的消息数量
     */
    int resetTimeoutPulledMessages();

    /**
     * 清理过期消息（定时任务调用）
     *
     * @return 清理的消息数量
     */
    int cleanExpiredMessages();

    /**
     * 获取设备离线消息列表（管理后台查询）
     *
     * @param deviceId 设备 ID
     * @param status 消息状态（可选）
     * @return 离线消息列表
     */
    List<IotDevicePullMessageDO> getPullMessageList(Long deviceId, Integer status);

    /**
     * 删除离线消息
     *
     * @param messageId 消息 ID（离线消息表的主键 ID）
     * @param deviceId 设备 ID
     */
    void deletePullMessage(Long messageId, Long deviceId);

}
