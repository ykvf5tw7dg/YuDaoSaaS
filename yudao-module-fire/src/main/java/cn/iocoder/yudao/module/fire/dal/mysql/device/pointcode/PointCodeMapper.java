package cn.iocoder.yudao.module.fire.dal.mysql.device.pointcode;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.pointcode.PointCodeDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.fire.controller.admin.device.pointcode.vo.*;

/**
 * 消防主机点位点码表 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface PointCodeMapper extends BaseMapperX<PointCodeDO> {

    default PageResult<PointCodeDO> selectPage(PointCodePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<PointCodeDO>()
                .eqIfPresent(PointCodeDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(PointCodeDO::getDeviceCode, reqVO.getDeviceCode())
                .eqIfPresent(PointCodeDO::getDeviceAddr, reqVO.getDeviceAddr())
                .eqIfPresent(PointCodeDO::getLoopAddr, reqVO.getLoopAddr())
                .eqIfPresent(PointCodeDO::getTotalThread, reqVO.getTotalThread())
                .eqIfPresent(PointCodeDO::getMultiThread, reqVO.getMultiThread())
                .orderByDesc(PointCodeDO::getId));
    }

}
