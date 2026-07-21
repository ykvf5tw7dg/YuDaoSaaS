package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceRecordVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeLeaveRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum.APPROVE;
import static cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum.RUNNING;

@Mapper
public interface HrmEmployeeLeaveRecordMapper extends BaseMapperX<HrmEmployeeLeaveRecordDO> {

    default PageResult<HrmEmployeeLeaveRecordDO> selectPage(HrmAttendanceRecordVO.LeaveRecordPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<HrmEmployeeLeaveRecordDO> selectList(HrmAttendanceRecordVO.LeaveRecordPageReqVO reqVO) {
        return selectList(buildQueryWrapper(reqVO));
    }

    private LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO> buildQueryWrapper(HrmAttendanceRecordVO.LeaveRecordPageReqVO reqVO) {
        LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO> wrapper = new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .inIfPresent(HrmEmployeeLeaveRecordDO::getEmployeeId, reqVO.getEmployeeIds())
                .inIfPresent(HrmEmployeeLeaveRecordDO::getType, reqVO.getTypes())
                .betweenIfPresent(HrmEmployeeLeaveRecordDO::getStartTime, reqVO.getStartTime())
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId);
        if (APPROVE.getStatus().equals(reqVO.getApprovalStatus())) {
            // TODO @AI：approvalstatus 不应该为空把？？？
            wrapper.and(query -> query.isNull(HrmEmployeeLeaveRecordDO::getApprovalStatus)
                    .or().eq(HrmEmployeeLeaveRecordDO::getApprovalStatus, APPROVE.getStatus()));
        } else {
            wrapper.eqIfPresent(HrmEmployeeLeaveRecordDO::getApprovalStatus, reqVO.getApprovalStatus());
        }
        return wrapper;
    }

    default List<HrmEmployeeLeaveRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .eq(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId));
    }

    default List<HrmEmployeeLeaveRecordDO> selectEffectiveListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .eq(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeId)
                // TODO @AI：approvalstatus 不应该为空把？？？
                .and(wrapper -> wrapper.isNull(HrmEmployeeLeaveRecordDO::getApprovalStatus)
                        .or().eq(HrmEmployeeLeaveRecordDO::getApprovalStatus, APPROVE.getStatus()))
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId));
    }

    default List<HrmEmployeeLeaveRecordDO> selectEffectiveListByEmployeeIdsAndTimeRange(
            Collection<Long> employeeIds, LocalDateTime beginTime, LocalDateTime endTime) {
        if (employeeIds == null || employeeIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .in(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeIds)
                .lt(HrmEmployeeLeaveRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeLeaveRecordDO::getEndTime, beginTime)
                // TODO @AI：approvalstatus 不应该为空把？？？
                .and(wrapper -> wrapper.isNull(HrmEmployeeLeaveRecordDO::getApprovalStatus)
                        .or().eq(HrmEmployeeLeaveRecordDO::getApprovalStatus, APPROVE.getStatus()))
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId));
    }

    // TODO @AI：mapper 只计算数量，其他交给 service；最好改成业务无关一点！
    default boolean selectExistsActiveOverlap(Long employeeId, LocalDateTime startTime, LocalDateTime endTime) {
        return selectCount(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .eq(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeId)
                .lt(HrmEmployeeLeaveRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeLeaveRecordDO::getEndTime, startTime)
                // TODO @AI：approvalstatus 不应该为空把？？？
                .and(wrapper -> wrapper.isNull(HrmEmployeeLeaveRecordDO::getApprovalStatus)
                        .or().in(HrmEmployeeLeaveRecordDO::getApprovalStatus,
                                RUNNING.getStatus(), APPROVE.getStatus()))) > 0;
    }

}
