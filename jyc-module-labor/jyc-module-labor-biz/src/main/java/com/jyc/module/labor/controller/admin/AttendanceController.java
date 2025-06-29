package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.AttendancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.AttendanceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.AttendanceResponse;
import com.jyc.module.labor.service.AttendanceManageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "考勤管理")
@RestController
@RequestMapping("/labor/attendance")
@Validated
public class AttendanceController {

    @Resource
    private AttendanceManageService attendanceManageService;

    @PostMapping("/create")
    @Operation(summary = "创建考勤记录")
    public CommonResult<Long> createAttendance(@Valid @RequestBody AttendanceSaveRequest request) {
        return success(attendanceManageService.createAttendance(request));
    }

    @PutMapping("/update")
    @Operation(summary = "更新考勤记录")
    public CommonResult<Boolean> updateAttendance(@Valid @RequestBody AttendanceSaveRequest request) {
        attendanceManageService.updateAttendance(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除考勤记录")
    public CommonResult<Boolean> deleteAttendance(@RequestParam("id") Long id) {
        attendanceManageService.deleteAttendance(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取考勤分页")
    public CommonResult<PageResult<AttendanceResponse>> getAttendancePage(@Valid AttendancePageRequest request) {
        return success(attendanceManageService.getAttendancePage(request));
    }
}
