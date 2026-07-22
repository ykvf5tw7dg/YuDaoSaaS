package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceOvertimeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeOvertimeRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmEmployeeOvertimeRecordMapper extends BaseMapperX<HrmEmployeeOvertimeRecordDO> {


    default PageResult<HrmEmployeeOvertimeRecordDO> selectPage(HrmAttendanceOvertimeRecordPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<HrmEmployeeOvertimeRecordDO> selectList(HrmAttendanceOvertimeRecordPageReqVO reqVO) {
        return selectList(buildQueryWrapper(reqVO));
    }

    private LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO> buildQueryWrapper(HrmAttendanceOvertimeRecordPageReqVO reqVO) {
        // TODO DONE @AI：审批状态已改为非空，列表按明确状态等值过滤。
        return new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .inIfPresent(HrmEmployeeOvertimeRecordDO::getEmployeeId, reqVO.getEmployeeIds())
                .eqIfPresent(HrmEmployeeOvertimeRecordDO::getType, reqVO.getType())
                .betweenIfPresent(HrmEmployeeOvertimeRecordDO::getStartTime, reqVO.getStartTime())
                .eqIfPresent(HrmEmployeeOvertimeRecordDO::getApprovalStatus, reqVO.getApprovalStatus())
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId);
    }

    default List<HrmEmployeeOvertimeRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .eq(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId));
    }

    // TODO DONE @AI：审批状态由 Service 显式传入，Mapper 方法名完整表达过滤条件。
    default List<HrmEmployeeOvertimeRecordDO> selectListByEmployeeIdAndApprovalStatus(Long employeeId,
                                                                                       Integer approvalStatus) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .eq(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeId)
                .eq(HrmEmployeeOvertimeRecordDO::getApprovalStatus, approvalStatus)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId));
    }

    // TODO DONE @AI：审批状态由 Service 显式传入，Mapper 方法名完整表达过滤条件。
    default List<HrmEmployeeOvertimeRecordDO> selectListByEmployeeIdsAndTimeRangeAndApprovalStatus(
            Collection<Long> employeeIds, LocalDateTime beginTime, LocalDateTime endTime, Integer approvalStatus) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .in(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeIds)
                .lt(HrmEmployeeOvertimeRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeOvertimeRecordDO::getEndTime, beginTime)
                .eq(HrmEmployeeOvertimeRecordDO::getApprovalStatus, approvalStatus)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeOvertimeRecordDO::getId));
    }

    default Long selectCountByEmployeeIdAndTimeRangeAndApprovalStatusIn(Long employeeId,
                                                                        LocalDateTime startTime, LocalDateTime endTime,
                                                                        Collection<Integer> approvalStatuses) {
        return selectCount(new LambdaQueryWrapperX<HrmEmployeeOvertimeRecordDO>()
                .eq(HrmEmployeeOvertimeRecordDO::getEmployeeId, employeeId)
                .lt(HrmEmployeeOvertimeRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeOvertimeRecordDO::getEndTime, startTime)
                .in(HrmEmployeeOvertimeRecordDO::getApprovalStatus, approvalStatuses));
    }

}
