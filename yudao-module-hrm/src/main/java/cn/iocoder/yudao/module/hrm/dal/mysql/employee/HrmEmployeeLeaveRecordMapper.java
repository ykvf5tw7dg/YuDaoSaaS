package cn.iocoder.yudao.module.hrm.dal.mysql.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceLeaveRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeLeaveRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Mapper
public interface HrmEmployeeLeaveRecordMapper extends BaseMapperX<HrmEmployeeLeaveRecordDO> {

    default PageResult<HrmEmployeeLeaveRecordDO> selectPage(HrmAttendanceLeaveRecordPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<HrmEmployeeLeaveRecordDO> selectList(HrmAttendanceLeaveRecordPageReqVO reqVO) {
        return selectList(buildQueryWrapper(reqVO));
    }

    private LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO> buildQueryWrapper(HrmAttendanceLeaveRecordPageReqVO reqVO) {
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

    // TODO DONE @AI：审批状态由 Service 显式传入，Mapper 方法名完整表达过滤条件。
    default List<HrmEmployeeLeaveRecordDO> selectListByEmployeeIdAndApprovalStatus(Long employeeId,
                                                                                    Integer approvalStatus) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .eq(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeId)
                .eq(HrmEmployeeLeaveRecordDO::getApprovalStatus, approvalStatus)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getStartTime)
                .orderByDesc(HrmEmployeeLeaveRecordDO::getId));
    }

    // TODO DONE @AI：审批状态由 Service 显式传入，Mapper 方法名完整表达过滤条件。
    default List<HrmEmployeeLeaveRecordDO> selectListByEmployeeIdsAndTimeRangeAndApprovalStatus(
            Collection<Long> employeeIds, LocalDateTime beginTime, LocalDateTime endTime, Integer approvalStatus) {
        return selectList(new LambdaQueryWrapperX<HrmEmployeeLeaveRecordDO>()
                .in(HrmEmployeeLeaveRecordDO::getEmployeeId, employeeIds)
                .lt(HrmEmployeeLeaveRecordDO::getStartTime, endTime)
                .gt(HrmEmployeeLeaveRecordDO::getEndTime, beginTime)
                .eq(HrmEmployeeLeaveRecordDO::getApprovalStatus, approvalStatus)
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
