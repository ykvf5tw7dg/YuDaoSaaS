package cn.iocoder.yudao.module.system.dal.mysql.device;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.system.dal.dataobject.device.SystemDeviceDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.system.controller.admin.device.vo.*;

/**
 * 系统设备 Mapper
 *
 * @author 管理员
 */
@Mapper
public interface SystemDeviceMapper extends BaseMapperX<SystemDeviceDO> {

    default PageResult<SystemDeviceDO> selectPage(SystemDevicePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SystemDeviceDO>()
                .likeIfPresent(SystemDeviceDO::getName, reqVO.getName())
                .likeIfPresent(SystemDeviceDO::getSn, reqVO.getSn())
                .likeIfPresent(SystemDeviceDO::getBrand, reqVO.getBrand())
                .likeIfPresent(SystemDeviceDO::getModel, reqVO.getModel())
                .eqIfPresent(SystemDeviceDO::getAllowed, reqVO.getAllowed())
                .eqIfPresent(SystemDeviceDO::getStatus, reqVO.getStatus())
                .eqIfPresent(SystemDeviceDO::getRemark, reqVO.getRemark())
                .betweenIfPresent(SystemDeviceDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(SystemDeviceDO::getId));
    }

}