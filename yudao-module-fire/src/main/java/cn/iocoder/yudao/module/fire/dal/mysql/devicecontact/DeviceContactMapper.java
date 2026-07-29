package cn.iocoder.yudao.module.fire.dal.mysql.devicecontact;

import java.util.List;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备联系人 Mapper
 *
 * @author eli
 */
@Mapper
public interface DeviceContactMapper extends BaseMapperX<DeviceContactDO> {

    default List<DeviceContactDO> selectListByDeviceId(Long deviceId) {
        return selectList(new LambdaQueryWrapperX<DeviceContactDO>()
                .eqIfPresent(DeviceContactDO::getDeviceId, deviceId)
                .orderByDesc(DeviceContactDO::getId));
    }

    default Long selectCountByDeviceId(Long deviceId) {
        return selectCount(new LambdaQueryWrapperX<DeviceContactDO>()
                .eqIfPresent(DeviceContactDO::getDeviceId, deviceId));
    }

}
