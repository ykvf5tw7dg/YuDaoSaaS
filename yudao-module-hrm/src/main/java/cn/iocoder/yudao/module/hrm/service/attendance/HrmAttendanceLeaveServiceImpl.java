package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeavePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.employee.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceLeaveDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.mysql.attendance.HrmAttendanceLeaveMapper;
import cn.iocoder.yudao.module.hrm.service.employee.HrmEmployeeService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.module.bpm.enums.task.BpmProcessInstanceStatusEnum.APPROVE;
import static cn.iocoder.yudao.module.hrm.enums.ErrorCodeConstants.ATTENDANCE_LEAVE_NOT_EXISTS;

/**
 * HRM 考勤请假 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class HrmAttendanceLeaveServiceImpl implements HrmAttendanceLeaveService {

    public static final String LEAVE_PROCESS_KEY = "hrm_attendance_leave";

    @Resource
    private HrmAttendanceLeaveMapper attendanceLeaveMapper;
    @Resource
    private HrmEmployeeService employeeService;

    @Override
    public HrmAttendanceLeaveDO getAttendanceLeave(Long id) {
        // TODO DONE @AI：普通 get 查询直接返回 Mapper 结果，不额外伪装成不存在异常。
        return attendanceLeaveMapper.selectById(id);
    }

    @Override
    public PageResult<HrmAttendanceLeaveDO> getAttendanceLeavePage(HrmAttendanceLeavePageReqVO reqVO) {
        // 1. 解析员工筛选条件
        Collection<Long> employeeIds = resolveEmployeeIds(reqVO.getEmployeeId(), reqVO.getDeptId(),
                reqVO.getEmployeeKeyword());
        // TODO DONE @AI：使用 CollUtil.isEmpty 判断员工筛选结果。
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return PageResult.empty();
        }
        reqVO.setEmployeeIds(employeeIds);

        // 2. 查询请假分页
        return attendanceLeaveMapper.selectPage(reqVO);
    }

    @Override
    public List<HrmAttendanceLeaveDO> getAttendanceLeaveList(HrmAttendanceLeavePageReqVO reqVO) {
        // 1. 解析员工筛选条件
        Collection<Long> employeeIds = resolveEmployeeIds(reqVO.getEmployeeId(), reqVO.getDeptId(),
                reqVO.getEmployeeKeyword());
        // TODO DONE @AI：使用 CollUtil.isEmpty 判断员工筛选结果。
        if (employeeIds != null && CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        reqVO.setEmployeeIds(employeeIds);

        // 2. 查询请假列表
        return attendanceLeaveMapper.selectList(reqVO);
    }

    @Override
    public List<HrmAttendanceLeaveDO> getAttendanceLeaveListByEmployeeId(Long employeeId) {
        return attendanceLeaveMapper.selectListByEmployeeId(employeeId);
    }

    @Override
    public List<HrmAttendanceLeaveDO> getEffectiveAttendanceLeaveListByEmployeeId(Long employeeId) {
        return attendanceLeaveMapper.selectListByEmployeeIdAndApprovalStatus(employeeId, APPROVE.getStatus());
    }

    @Override
    public List<HrmAttendanceLeaveDO> getEffectiveAttendanceLeaveListByEmployeeIdsAndTimeRange(
            Collection<Long> employeeIds, LocalDateTime beginTime, LocalDateTime endTime) {
        if (CollUtil.isEmpty(employeeIds)) {
            return Collections.emptyList();
        }
        return attendanceLeaveMapper.selectListByEmployeeIdsAndTimeRangeAndApprovalStatus(
                employeeIds, beginTime, endTime, APPROVE.getStatus());
    }

    @Override
    public void updateAttendanceLeaveApprovalStatus(Long id, Integer status, String reason) {
        // 1.1 仅处理流程结束状态
        if (!BpmProcessInstanceStatusEnum.isProcessEndStatus(status)) {
            return;
        }
        // 1.2 校验请假存在
        // TODO DONE @AI：按 1.1 流程状态、1.2 请假存在、2 更新的职责分段。
        validateAttendanceLeaveExists(id);

        // 2. 更新请假审批结果
        attendanceLeaveMapper.updateById(new HrmAttendanceLeaveDO().setId(id)
                .setApprovalStatus(status).setApprovalTime(LocalDateTime.now()).setApprovalReason(reason));
    }

    private HrmAttendanceLeaveDO validateAttendanceLeaveExists(Long id) {
        HrmAttendanceLeaveDO attendanceLeave = attendanceLeaveMapper.selectById(id);
        if (attendanceLeave == null) {
            throw exception(ATTENDANCE_LEAVE_NOT_EXISTS);
        }
        return attendanceLeave;
    }

    private Collection<Long> resolveEmployeeIds(Long employeeId, Long deptId, String employeeKeyword) {
        // TODO DONE @AI：使用 StrUtil.isBlank 表达空关键字，避免对 hasText 取反。
        if (employeeId == null && deptId == null && StrUtil.isBlank(employeeKeyword)) {
            return null;
        }
        // TODO DONE @AI：请求对象改用链式 setter，查询结果复用 convertList 转换编号。
        HrmEmployeePageReqVO employeeReqVO = new HrmEmployeePageReqVO()
                .setIds(employeeId == null ? null : Collections.singletonList(employeeId))
                .setSearch(employeeKeyword).setDeptId(deptId);
        return convertList(employeeService.getEmployeeList(employeeReqVO), HrmEmployeeDO::getId);
    }

}
