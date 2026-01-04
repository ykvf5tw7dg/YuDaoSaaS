package cn.iocoder.yudao.module.iot.service.device;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceGroupDO;
import cn.iocoder.yudao.module.iot.dal.mysql.device.IotDeviceGroupMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Set;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.iot.enums.ErrorCodeConstants.DEVICE_GROUP_NOT_EXISTS;

/**
 * IoT 设备验证服务
 * 
 * 提供设备相关的验证功能，避免服务间的循环依赖
 * 
 * @author 芋道源码
 */
@Service
public class IotDeviceValidationService {

    @Resource
    private IotDeviceGroupMapper deviceGroupMapper;

    /**
     * 验证设备分组是否存在
     *
     * @param groupIds 分组 ID 集合
     */
    public void validateDeviceGroupExists(Set<Long> groupIds) {
        if (CollUtil.isEmpty(groupIds)) {
            return;
        }
        List<IotDeviceGroupDO> groups = deviceGroupMapper.selectByIds(groupIds);
        if (groups.size() != groupIds.size()) {
            throw exception(DEVICE_GROUP_NOT_EXISTS);
        }
    }

    /**
     * 根据名称获取设备分组
     *
     * @param name 分组名称
     * @return 设备分组
     */
    public IotDeviceGroupDO getDeviceGroupByName(String name) {
        return deviceGroupMapper.selectByName(name);
    }

    /**
     * 根据分组名称列表批量获取分组
     *
     * @param groupNames 分组名称列表
     * @return 分组列表
     */
    public List<IotDeviceGroupDO> getDeviceGroupListByNames(Collection<String> groupNames) {
        return deviceGroupMapper.selectByGroupNames(groupNames);
    }
}
