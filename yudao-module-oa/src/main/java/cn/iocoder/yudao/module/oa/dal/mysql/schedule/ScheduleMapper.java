package cn.iocoder.yudao.module.oa.dal.mysql.schedule;

import java.util.*;
import java.time.LocalDateTime;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.oa.dal.dataobject.schedule.ScheduleDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.*;

/**
 * 日程管理 Mapper
 *
 * @author gnomeshgh
 */
@Mapper
public interface ScheduleMapper extends BaseMapperX<ScheduleDO> {

    default PageResult<ScheduleDO> selectPage(SchedulePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ScheduleDO>()
                .likeIfPresent(ScheduleDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ScheduleDO::getScheduleType, reqVO.getScheduleType())
                .betweenIfPresent(ScheduleDO::getStartTime, reqVO.getStartTime())
                .betweenIfPresent(ScheduleDO::getEndTime, reqVO.getEndTime())
                .betweenIfPresent(ScheduleDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(ScheduleDO::getId));
    }

    /**
     * 查询指定时间范围内的日程（用于冲突检测和日历视图）
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @param userId    用户ID（creator，用于冲突检测）
     * @return 日程列表
     */
    default List<ScheduleDO> selectListByTimeRange(LocalDateTime startDate, LocalDateTime endDate, Long userId) {
        return selectList(new LambdaQueryWrapperX<ScheduleDO>()
                .eq(ScheduleDO::getCreator, String.valueOf(userId))
                .eq(ScheduleDO::getStatus, 0)
                .lt(ScheduleDO::getStartTime, endDate)
                .gt(ScheduleDO::getEndTime, startDate));
    }

    /**
     * 查询指定时间范围内的所有日程（用于日历视图，不限用户）
     *
     * @param startDate 开始时间
     * @param endDate   结束时间
     * @return 日程列表
     */
    default List<ScheduleDO> selectListByTimeRange(LocalDateTime startDate, LocalDateTime endDate) {
        return selectList(new LambdaQueryWrapperX<ScheduleDO>()
                .eq(ScheduleDO::getStatus, 0)
                .lt(ScheduleDO::getStartTime, endDate)
                .gt(ScheduleDO::getEndTime, startDate)
                .orderByAsc(ScheduleDO::getStartTime));
    }

}
