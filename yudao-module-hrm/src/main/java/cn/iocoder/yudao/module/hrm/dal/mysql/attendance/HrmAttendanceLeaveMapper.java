package cn.iocoder.yudao.module.hrm.dal.mysql.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.util.MyBatisUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeavePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceLeaveDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmAttendanceLeaveMapper extends BaseMapperX<HrmAttendanceLeaveDO> {

    default PageResult<HrmAttendanceLeaveDO> selectPage(HrmAttendanceLeavePageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<HrmAttendanceLeaveDO> selectList(HrmAttendanceLeavePageReqVO reqVO) {
        LambdaQueryWrapperX<HrmAttendanceLeaveDO> queryWrapper = buildQueryWrapper(reqVO);
        MyBatisUtils.addOrder(queryWrapper, reqVO.getSortingFields());
        return selectList(queryWrapper);
    }

// TODO @AI：类似这种，直接还是 between，然后有个 LocalDateUtils 统一处理下。你看看其他模块，有没类似的问题
    private LambdaQueryWrapperX<HrmAttendanceLeaveDO> buildQueryWrapper(HrmAttendanceLeavePageReqVO reqVO) {
        return new LambdaQueryWrapperX<HrmAttendanceLeaveDO>()
                .inIfPresent(HrmAttendanceLeaveDO::getEmployeeId, reqVO.getEmployeeIds())
                .inIfPresent(HrmAttendanceLeaveDO::getType, reqVO.getTypes())
                .geIfPresent(HrmAttendanceLeaveDO::getStartTime, getBeginTime(reqVO.getStartTime()))
                .ltIfPresent(HrmAttendanceLeaveDO::getStartTime, getEndTime(reqVO.getStartTime()))
                .eqIfPresent(HrmAttendanceLeaveDO::getApprovalStatus, reqVO.getApprovalStatus());
    }

    private LocalDateTime getBeginTime(LocalDateTime[] timeRange) {
        return timeRange == null || timeRange.length < 1 ? null : timeRange[0];
    }

    private LocalDateTime getEndTime(LocalDateTime[] timeRange) {
        return timeRange == null || timeRange.length < 2 ? null : timeRange[1];
    }

    default List<HrmAttendanceLeaveDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceLeaveDO>()
                .eq(HrmAttendanceLeaveDO::getEmployeeId, employeeId)
                .orderByDesc(HrmAttendanceLeaveDO::getStartTime)
                .orderByDesc(HrmAttendanceLeaveDO::getId));
    }

    default List<HrmAttendanceLeaveDO> selectListByEmployeeIdAndApprovalStatus(Long employeeId,
                                                                                Integer approvalStatus) {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceLeaveDO>()
                .eq(HrmAttendanceLeaveDO::getEmployeeId, employeeId)
                .eq(HrmAttendanceLeaveDO::getApprovalStatus, approvalStatus)
                .orderByDesc(HrmAttendanceLeaveDO::getStartTime)
                .orderByDesc(HrmAttendanceLeaveDO::getId));
    }

    default List<HrmAttendanceLeaveDO> selectListByEmployeeIdsAndTimeRangeAndApprovalStatus(
            Collection<Long> employeeIds, LocalDateTime beginTime, LocalDateTime endTime, Integer approvalStatus) {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceLeaveDO>()
                .in(HrmAttendanceLeaveDO::getEmployeeId, employeeIds)
                .lt(HrmAttendanceLeaveDO::getStartTime, endTime)
                .gt(HrmAttendanceLeaveDO::getEndTime, beginTime)
                .eq(HrmAttendanceLeaveDO::getApprovalStatus, approvalStatus)
                .orderByDesc(HrmAttendanceLeaveDO::getStartTime)
                .orderByDesc(HrmAttendanceLeaveDO::getId));
    }

}
