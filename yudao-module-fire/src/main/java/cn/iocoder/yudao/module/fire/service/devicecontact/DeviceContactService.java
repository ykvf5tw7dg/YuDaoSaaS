package cn.iocoder.yudao.module.fire.service.devicecontact;

import jakarta.validation.*;
import java.util.List;
import cn.iocoder.yudao.module.fire.controller.admin.devicecontact.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;

/**
 * 设备联系人 Service 接口
 *
 * @author eli
 */
public interface DeviceContactService {

    /**
     * 创建设备联系人
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createDeviceContact(@Valid DeviceContactSaveReqVO createReqVO);

    /**
     * 批量创建设备联系人
     *
     * @param deviceId 设备编号
     * @param list     联系人列表
     * @return 成功数量
     */
    int batchCreateDeviceContact(Long deviceId, @Valid List<DeviceContactBatchReqVO> list);

    /**
     * 更新设备联系人（仅更新设备级 smsNotify/phoneNotify）
     *
     * @param updateReqVO 更新信息
     */
    void updateDeviceContact(@Valid DeviceContactSaveReqVO updateReqVO);

    /**
     * 删除设备联系人
     *
     * @param id 编号
     */
    void deleteDeviceContact(Long id);

    /**
     * 获得设备联系人
     *
     * @param id 编号
     * @return 设备联系人
     */
    DeviceContactDO getDeviceContact(Long id);

    /**
     * 获得设备联系人列表（按设备编号）
     *
     * @param deviceId 设备编号
     * @return 设备联系人列表
     */
    List<DeviceContactDO> getDeviceContactListByDeviceId(Long deviceId);

    /**
     * 获得设备联系人列表（按设备编号，含企业级开关）
     *
     * @param deviceId 设备编号
     * @return 设备联系人 RespVO 列表（含 companySmsNotify/companyPhoneNotify）
     */
    List<DeviceContactRespVO> getDeviceContactRespListByDeviceId(Long deviceId);

}
