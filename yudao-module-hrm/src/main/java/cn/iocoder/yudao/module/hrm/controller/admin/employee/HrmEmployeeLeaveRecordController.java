package cn.iocoder.yudao.module.hrm.controller.admin.employee;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.record.HrmAttendanceRecordVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.leaverecord.HrmEmployeeLeaveRecordRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.leaverecord.HrmEmployeeLeaveRecordSaveReqVO;
import cn.iocoder.yudao.module.hrm.service.attendance.HrmAttendanceRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - HRM 员工请假记录")
@RestController
@RequestMapping("/hrm/employee/leave-record")
@Validated
public class HrmEmployeeLeaveRecordController {

    @Resource
    private HrmAttendanceRecordService attendanceRecordService;

    @GetMapping("/list")
    @Operation(summary = "获得员工请假记录列表")
    @Parameter(name = "employeeId", description = "员工编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('hrm:employee:query')")
    public CommonResult<List<HrmEmployeeLeaveRecordRespVO>> getLeaveRecordList(
            @RequestParam("employeeId") Long employeeId) {
        return success(BeanUtils.toBean(attendanceRecordService.getLeaveRecordListByEmployeeId(employeeId),
                HrmEmployeeLeaveRecordRespVO.class));
    }

    @PostMapping("/create")
    @Operation(summary = "创建员工请假记录")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Long> createLeaveRecord(
            @Valid @RequestBody HrmEmployeeLeaveRecordSaveReqVO reqVO) {
        return success(attendanceRecordService.createLeaveRecord(
                BeanUtils.toBean(reqVO, HrmAttendanceRecordVO.LeaveRecordSaveReqVO.class)));
    }

    @PutMapping("/update")
    @Operation(summary = "更新员工请假记录")
    @PreAuthorize("@ss.hasPermission('hrm:employee:update')")
    public CommonResult<Boolean> updateLeaveRecord(
            @Valid @RequestBody HrmEmployeeLeaveRecordSaveReqVO reqVO) {
        attendanceRecordService.updateLeaveRecord(
                BeanUtils.toBean(reqVO, HrmAttendanceRecordVO.LeaveRecordSaveReqVO.class));
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除员工请假记录")
    @PreAuthorize("@ss.hasPermission('hrm:employee:delete')")
    public CommonResult<Boolean> deleteLeaveRecord(@RequestParam("id") Long id) {
        attendanceRecordService.deleteLeaveRecord(id);
        return success(true);
    }

}
