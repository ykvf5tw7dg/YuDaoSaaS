package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceRecordVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeOvertimeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum.APPROVE;
import static cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum.RUNNING;

@Mapper
public interface HrmEmployeeOvertimeRecordMapper extends BaseMapperX<HrmEmployeeOvertimeRecordDO> {


    default PageResult<HrmEmployeeOvertimeRecordDO> selectPage(HrmAttendanceRecordVO.OvertimeRecordPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<HrmEmployeeOvertimeRecordDO> selectList(HrmAttendanceRecordVO.OvertimeRecordPageReqVO reqVO) {
        return selectList(buildQueryWrapper(reqVO));
    }

    private LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO> buildQueryWrapper(HrmAttendanceRecordVO.OvertimeRecordPageReqVO reqVO) {
        LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO> wrapper = new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .inIfPresent(HrmEmployeeOvertimeRecordDO::getEmployeeId, reqVO.getEmployeeIds())
                .eqIfPresent(HrmEmployeeOvertimeRecordDO::getType, reqVO.getType())
                .betweenIfPresent(HrmEmployeeOvertimeRecordDO::getStartTime, reqVO.getStartTime())
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId);
        if (APPROVE.getStatus().equals(reqVO.getApprovalStatus())) {
            // TODO @AI：approvalstatus 不应该为空把？？？
            wrapper.and(query -> query.isNull(HrmEmployeeOvertimeRecordDO::getApprovalStatus)
                    .or().eq(HrmEmployeeOvertimeRecordDO::getApprovalStatus, APPROVE.getStatus()));
        } else {
            wrapper.eqIfPresent(HrmEmployeeOvertimeRecordDO::getApprovalStatus, reqVO.getApprovalStatus());
        }
        return wrapper;
    }

    default List<HrmEmployeeOvertimeRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .eq(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId));
    }

    default List<HrmEmployeeOvertimeRecordDO> selectEffectiveListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .eq(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeId)
                // TODO @AI：approvalstatus 不应该为空把？？？
                .and(wrapper -> wrapper.isNull(HrmEmployeeOvertimeRecordDO::getApprovalStatus)
                        .or().eq(HrmEmployeeOvertimeRecordDO::getApprovalStatus, APPROVE.getStatus()))
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId));
    }

    default List<HrmEmployeeOvertimeRecordDO> selectEffectiveListByEmployeeIdsAndTimeRange(
            Collection<Long> employeeIds, LocalDateTime beginTime, LocalDateTime endTime) {
        if (employeeIds == null || employeeIds.isEmpty()) {
            return Collections.emptyList();
        }
        return selectList(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .in(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeIds)
                .lt(HrmEmployeeOvertimeRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeOvertimeRecordDO::getEndTime, beginTime)
                // TODO @AI：approvalstatus 不应该为空把？？？
                .and(wrapper -> wrapper.isNull(HrmEmployeeOvertimeRecordDO::getApprovalStatus)
                        .or().eq(HrmEmployeeOvertimeRecordDO::getApprovalStatus, APPROVE.getStatus()))
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId));
    }

    // TODO @AI：可以看看 HrmEmployeeLeaveRecordMapper 写的注释哈；
    default boolean selectExistsActiveOverlap(Long employeeId, LocalDateTime startTime, LocalDateTime endTime) {
        return selectCount(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .eq(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeId)
                .lt(HrmEmployeeOvertimeRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeOvertimeRecordDO::getEndTime, startTime)
                // TODO @AI：approvalstatus 不应该为空把？？？
                .and(wrapper -> wrapper.isNull(HrmEmployeeOvertimeRecordDO::getApprovalStatus)
                        .or().in(HrmEmployeeOvertimeRecordDO::getApprovalStatus,
                                RUNNING.getStatus(), APPROVE.getStatus()))) > 0;
    }

}
