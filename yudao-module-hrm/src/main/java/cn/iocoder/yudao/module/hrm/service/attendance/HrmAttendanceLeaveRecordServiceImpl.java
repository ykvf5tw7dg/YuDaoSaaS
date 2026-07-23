package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeaveRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceLeaveRecordDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.attendance.HrmAttendanceLeaveRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum.APPROVE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_LEAVE_RECORD_NOT_EXISTS;

/**
 * HRM 考勤请假记录 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceLeaveRecordServiceImpl implements HrmAttendanceLeaveRecordService {

    @Resource
    private HrmAttendanceLeaveRecordMapper leaveRecordMapper;

    @Override
    public void updateLeaveRecord(HrmAttendanceLeaveRecordDO leaveRecord) {
        // 1. 校验请假记录存在
        validateLeaveRecordExists(leaveRecord.getId());

        // 2. 更新请假记录
        leaveRecordMapper.updateById(leaveRecord);
    }

    @Override
    public HrmAttendanceLeaveRecordDO validateLeaveRecordExists(Long id) {
        HrmAttendanceLeaveRecordDO leaveRecord = leaveRecordMapper.selectById(id);
        if (leaveRecord == null) {
            throw exception(ATTENDANCE_LEAVE_RECORD_NOT_EXISTS);
        }
        return leaveRecord;
    }

    @Override
    public PageResult<HrmAttendanceLeaveRecordDO> getLeaveRecordPage(
            HrmAttendanceLeaveRecordPageReqVO reqVO) {
        return leaveRecordMapper.selectPage(reqVO);
    }

    @Override
    public List<HrmAttendanceLeaveRecordDO> getLeaveRecordList(HrmAttendanceLeaveRecordPageReqVO reqVO) {
        return leaveRecordMapper.selectList(reqVO);
    }

    @Override
    public List<HrmAttendanceLeaveRecordDO> getLeaveRecordListByEmployeeId(Long employeeId) {
        return leaveRecordMapper.selectListByEmployeeId(employeeId);
    }

    @Override
    public List<HrmAttendanceLeaveRecordDO> getEffectiveLeaveRecordListByEmployeeId(Long employeeId) {
        return leaveRecordMapper.selectListByEmployeeIdAndApprovalStatus(employeeId, APPROVE.getStatus());
    }

    @Override
    public List<String> getLeaveTypeList() {
        return leaveRecordMapper.selectList().stream()
                .map(HrmAttendanceLeaveRecordDO::getType)
                .filter(StringUtils::hasText)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

}
