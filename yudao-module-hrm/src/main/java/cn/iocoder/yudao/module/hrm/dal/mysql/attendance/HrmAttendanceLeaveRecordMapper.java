package cn.iocoder.yudao.module.hrm.dal.mysql.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeaveRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceLeaveRecordDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface HrmAttendanceLeaveRecordMapper extends BaseMapperX<HrmAttendanceLeaveRecordDO> {

    default PageResult<HrmAttendanceLeaveRecordDO> selectPage(HrmAttendanceLeaveRecordPageReqVO reqVO) {
        return selectPage(reqVO, buildQueryWrapper(reqVO));
    }

    default List<HrmAttendanceLeaveRecordDO> selectList(HrmAttendanceLeaveRecordPageReqVO reqVO) {
        return selectList(buildQueryWrapper(reqVO));
    }

    private LambdaQueryWrapperX<HrmAttendanceLeaveRecordDO> buildQueryWrapper(
            HrmAttendanceLeaveRecordPageReqVO reqVO) {
        return new LambdaQueryWrapperX<HrmAttendanceLeaveRecordDO>()
                .inIfPresent(HrmAttendanceLeaveRecordDO::getEmployeeId, reqVO.getEmployeeIds())
                .inIfPresent(HrmAttendanceLeaveRecordDO::getType, reqVO.getTypes())
                .betweenIfPresent(HrmAttendanceLeaveRecordDO::getStartTime, reqVO.getStartTime())
                .eqIfPresent(HrmAttendanceLeaveRecordDO::getApprovalStatus, reqVO.getApprovalStatus())
                .orderByDesc(HrmAttendanceLeaveRecordDO::getStartTime)
                .orderByDesc(HrmAttendanceLeaveRecordDO::getId);
    }

    default List<HrmAttendanceLeaveRecordDO> selectListByEmployeeId(Long employeeId) {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceLeaveRecordDO>()
                .eq(HrmAttendanceLeaveRecordDO::getEmployeeId, employeeId)
                .orderByDesc(HrmAttendanceLeaveRecordDO::getStartTime)
                .orderByDesc(HrmAttendanceLeaveRecordDO::getId));
    }

    default List<HrmAttendanceLeaveRecordDO> selectListByEmployeeIdAndApprovalStatus(Long employeeId,
                                                                                      Integer approvalStatus) {
        return selectList(new LambdaQueryWrapperX<HrmAttendanceLeaveRecordDO>()
                .eq(HrmAttendanceLeaveRecordDO::getEmployeeId, employeeId)
                .eq(HrmAttendanceLeaveRecordDO::getApprovalStatus, approvalStatus)
                .orderByDesc(HrmAttendanceLeaveRecordDO::getStartTime)
                .orderByDesc(HrmAttendanceLeaveRecordDO::getId));
    }

}
