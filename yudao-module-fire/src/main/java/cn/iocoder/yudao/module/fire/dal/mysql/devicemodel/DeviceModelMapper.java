package cn.iocoder.yudao.module.fire.dal.mysql.devicemodel;

import java.util.*;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicemodel.DeviceModelDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 设备型号分类 Mapper
 *
 * @author eli
 */
@Mapper
public interface DeviceModelMapper extends BaseMapperX<DeviceModelDO> {

    default List<DeviceModelDO> selectListByStatus(Integer status) {
        return selectList(new LambdaQueryWrapperX<DeviceModelDO>()
                .eqIfPresent(DeviceModelDO::getStatus, status)
                .orderByAsc(DeviceModelDO::getOrderNum));
    }

}
