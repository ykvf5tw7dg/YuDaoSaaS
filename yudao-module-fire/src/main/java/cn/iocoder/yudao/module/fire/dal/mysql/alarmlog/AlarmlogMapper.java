package cn.iocoder.yudao.module.fire.dal.mysql.alarmlog;

import java.time.LocalDateTime;
import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.*;

/**
 * 报警日志 Mapper
 *
 * @author albert
 */
@Mapper
public interface AlarmlogMapper extends BaseMapperX<AlarmlogDO> {

    default PageResult<AlarmlogDO> selectPage(AlarmlogPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<AlarmlogDO>()
                .eqIfPresent(AlarmlogDO::getDeviceId, reqVO.getDeviceId())
                .likeIfPresent(AlarmlogDO::getCompanyName, reqVO.getCompanyName())
                .eqIfPresent(AlarmlogDO::getAlarmTypeName, reqVO.getAlarmTypeName())
                .betweenIfPresent(AlarmlogDO::getAlarmTime, reqVO.getAlarmTime())
                .eqIfPresent(AlarmlogDO::getAlarmStatus, reqVO.getAlarmStatus())
                .eqIfPresent(AlarmlogDO::getConfirmStatus, reqVO.getConfirmStatus())
                .orderByDesc(AlarmlogDO::getId));
    }

    /**
     * 按设备 + 时间范围查询报警日志列表（设备详情 tab 用）
     */
    default List<AlarmlogDO> selectListByDeviceIdAndTimeRange(Long deviceId, LocalDateTime startTime, LocalDateTime endTime) {
        return selectList(new LambdaQueryWrapperX<AlarmlogDO>()
                .eqIfPresent(AlarmlogDO::getDeviceId, deviceId)
                .geIfPresent(AlarmlogDO::getAlarmTime, startTime)
                .leIfPresent(AlarmlogDO::getAlarmTime, endTime)
                .orderByDesc(AlarmlogDO::getAlarmTime));
    }

}
