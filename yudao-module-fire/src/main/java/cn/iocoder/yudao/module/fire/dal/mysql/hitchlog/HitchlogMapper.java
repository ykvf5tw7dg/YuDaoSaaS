package cn.iocoder.yudao.module.fire.dal.mysql.hitchlog;

import java.time.LocalDateTime;
import java.util.*;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.HitchlogAggregateRespVO;
import cn.iocoder.yudao.module.fire.controller.admin.hitchlog.vo.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 主机点位故障日志 Mapper
 *
 * @author eli
 */
@Mapper
public interface HitchlogMapper extends BaseMapperX<HitchlogDO> {

    default PageResult<HitchlogDO> selectPage(HitchlogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<HitchlogDO>()
                .eqIfPresent(HitchlogDO::getDeviceId, reqVO.getDeviceId())
                .eqIfPresent(HitchlogDO::getHitchStatus, reqVO.getHitchStatus())
                .betweenIfPresent(HitchlogDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(HitchlogDO::getId));
    }

    /**
     * 故障聚合查询：按 device_addr + loop_addr + point_addr + ctrl_no 分组
     * 返回首次上报时间、最后上报时间、上报次数
     */
    List<HitchlogAggregateRespVO> selectAggregateList(@Param("deviceId") Long deviceId,
                                                      @Param("startTime") LocalDateTime startTime,
                                                      @Param("endTime") LocalDateTime endTime);

    /**
     * 按设备 + 点位查询故障日志列表（故障详情查询）
     */
    default List<HitchlogDO> selectListByDeviceAndPoint(Long deviceId, Integer deviceAddr, Integer loopAddr,
                                                        Integer pointAddr, Integer ctrlNo) {
        return selectList(new LambdaQueryWrapperX<HitchlogDO>()
                .eqIfPresent(HitchlogDO::getDeviceId, deviceId)
                .eqIfPresent(HitchlogDO::getDeviceAddr, deviceAddr)
                .eqIfPresent(HitchlogDO::getLoopAddr, loopAddr)
                .eqIfPresent(HitchlogDO::getPointAddr, pointAddr)
                .eqIfPresent(HitchlogDO::getCtrlNo, ctrlNo)
                .orderByDesc(HitchlogDO::getCreateTime));
    }

}
