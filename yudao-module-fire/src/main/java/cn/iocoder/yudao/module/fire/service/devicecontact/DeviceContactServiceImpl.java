package cn.iocoder.yudao.module.fire.service.devicecontact;

import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import cn.iocoder.yudao.module.fire.controller.admin.devicecontact.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.fire.dal.mysql.devicecontact.DeviceContactMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 设备联系人 Service 实现类
 *
 * @author eli
 */
@Service
@Validated
public class DeviceContactServiceImpl implements DeviceContactService {

    private static final int MAX_CONTACT_COUNT = 14;

    @Resource
    private DeviceContactMapper deviceContactMapper;

    @Override
    public Long createDeviceContact(DeviceContactSaveReqVO createReqVO) {
        // 校验联系人数量不超过上限
        Long count = deviceContactMapper.selectCountByDeviceId(createReqVO.getDeviceId());
        if (count >= MAX_CONTACT_COUNT) {
            throw exception(DEVICE_CONTACT_MAX_LIMIT);
        }
        // 插入
        DeviceContactDO deviceContact = BeanUtils.toBean(createReqVO, DeviceContactDO.class);
        deviceContactMapper.insert(deviceContact);
        // 返回
        return deviceContact.getId();
    }

    @Override
    public void updateDeviceContact(DeviceContactSaveReqVO updateReqVO) {
        // 校验存在
        validateDeviceContactExists(updateReqVO.getId());
        // 更新
        DeviceContactDO updateObj = BeanUtils.toBean(updateReqVO, DeviceContactDO.class);
        deviceContactMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceContact(Long id) {
        // 校验存在
        validateDeviceContactExists(id);
        // 删除
        deviceContactMapper.deleteById(id);
    }

    private void validateDeviceContactExists(Long id) {
        if (deviceContactMapper.selectById(id) == null) {
            throw exception(DEVICE_CONTACT_NOT_EXISTS);
        }
    }

    @Override
    public DeviceContactDO getDeviceContact(Long id) {
        return deviceContactMapper.selectById(id);
    }

    @Override
    public List<DeviceContactDO> getDeviceContactListByDeviceId(Long deviceId) {
        return deviceContactMapper.selectListByDeviceId(deviceId);
    }

}
