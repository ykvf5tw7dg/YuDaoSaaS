package cn.iocoder.yudao.module.fire.dal.mysql.devicecontact;

import java.util.List;

import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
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

    /**
     * 根据设备编号和企业联系人编号查询（仅未删除的，用于重复关联校验）
     */
    default DeviceContactDO selectByDeviceIdAndCompanyContactId(Long deviceId, Long companyContactId) {
        return selectOne(new LambdaQueryWrapperX<DeviceContactDO>()
                .eqIfPresent(DeviceContactDO::getDeviceId, deviceId)
                .eqIfPresent(DeviceContactDO::getCompanyContactId, companyContactId));
    }

    /**
     * 统计引用某企业联系人的设备数量（删除企业联系人前校验）
     */
    default Long selectCountByCompanyContactId(Long companyContactId) {
        return selectCount(new LambdaQueryWrapperX<DeviceContactDO>()
                .eqIfPresent(DeviceContactDO::getCompanyContactId, companyContactId));
    }

    /**
     * 企业联系人更新后，刷新所有引用该企业联系人的设备联系人快照（name/phone）
     */
    default int updateSnapshotByCompanyContactId(Long companyContactId, String name, String phone) {
        LambdaUpdateWrapper<DeviceContactDO> updateWrapper = new LambdaUpdateWrapper<DeviceContactDO>()
                .eq(DeviceContactDO::getCompanyContactId, companyContactId)
                .set(DeviceContactDO::getName, name)
                .set(DeviceContactDO::getPhone, phone);
        return update(null, updateWrapper);
    }

    /**
     * 物理删除（绕过 @TableLogic 的逻辑删除）
     */
    @org.apache.ibatis.annotations.Delete("DELETE FROM fire_device_contact WHERE id = #{id}")
    int deleteByIdPhysical(@org.apache.ibatis.annotations.Param("id") Long id);

}
