package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceRecordVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeLeaveRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

import static cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum.APPROVE;

@Mapper
public interface HrmEmployeeLeaveRecordMapper extends BaseMapperX<HrmEmployeeLeaveRecordDO> {

    default PageResult<HrmEmployeeLeaveRecordDO> selectPage(HrmAttendanceRecordVO.LeaveRecordPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<HrmEmployeeLeaveRecordDO> selectList(HrmAttendanceRecordVO.LeaveRecordPageReqVO reqVO) {
        return selectList(buildQueryWrapper(reqVO));
    }

    private LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO> buildQueryWrapper(HrmAttendanceRecordVO.LeaveRecordPageReqVO reqVO) {
        return new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .inIfPresent(HrmEmployeeLeaveRecordDO::getEmployeeId, reqVO.getEmployeeIds())
                .inIfPresent(HrmEmployeeLeaveRecordDO::getType, reqVO.getTypes())
                .betweenIfPresent(HrmEmployeeLeaveRecordDO::getStartTime, reqVO.getStartTime())
                .eqIfPresent(HrmEmployeeLeaveRecordDO::getApprovalStatus, reqVO.getApprovalStatus())
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId);
    }

    default List<HrmEmployeeLeaveRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .eq(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId));
    }

    // TODO @AI：status 传递进来；
    default List<HrmEmployeeLeaveRecordDO> selectEffectiveListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .eq(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeId)
                .eq(HrmEmployeeLeaveRecordDO::getApprovalStatus, APPROVE.getStatus())
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId));
    }

    // TODO @AI：status 传递进来；
    default List<HrmEmployeeLeaveRecordDO> selectEffectiveListByEmployeeIdsAndTimeRange(
            Collection<Long> employeeIds, LocalDateTime beginTime, LocalDateTime endTime) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .in(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeIds)
                .lt(HrmEmployeeLeaveRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeLeaveRecordDO::getEndTime, beginTime)
                .eq(HrmEmployeeLeaveRecordDO::getApprovalStatus, APPROVE.getStatus())
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId));
    }

    default Long selectCountByEmployeeIdAndTimeRangeAndApprovalStatusIn(Long employeeId,
                                                                        LocalDateTime startTime, LocalDateTime endTime,
                                                                        Collection<Integer> approvalStatuses) {
        return selectCount(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .eq(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeId)
                .lt(HrmEmployeeLeaveRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeLeaveRecordDO::getEndTime, startTime)
                .in(HrmEmployeeLeaveRecordDO::getApprovalStatus, approvalStatuses));
    }

}
