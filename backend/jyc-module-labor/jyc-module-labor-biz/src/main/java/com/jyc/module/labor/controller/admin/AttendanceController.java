package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.excel.EasyExcel;
import com.jyc.module.labor.controller.admin.dto.excel.AttendanceImportDTO;
import com.jyc.module.labor.controller.admin.dto.excel.EmployeeImportDTO;
import com.jyc.module.labor.controller.admin.dto.request.AttendancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.AttendanceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.AttendanceResponse;
import com.jyc.module.labor.service.AttendanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Collections;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "考勤管理")
@RestController
@RequestMapping("/labor/attendance")
@Validated
public class AttendanceController {

    @Resource
    private AttendanceService attendanceService;
    @PostMapping("/import")
    @Operation(summary = "批量导入考勤数据")
    @PreAuthorize("@ss.hasPermission('labor:attendance:create')")
    public CommonResult<Boolean> importData(@RequestParam("file") MultipartFile file) throws IOException {
        attendanceService.importData(file);
        return success(true);
    }

    @GetMapping("/import-template")
    @Operation(summary = "下载导入模板")
    @PreAuthorize("@ss.hasPermission('labor:attendance:query')")
    @ResponseBody
    public void importTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("考勤数据导入模板", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        try {
            EasyExcel.write(response.getOutputStream(), AttendanceImportDTO.class)
                    .autoCloseStream(false)
                    .sheet("考勤信息")
                    .doWrite(Collections.emptyList());
        } finally {
            response.flushBuffer();
        }
    }

    @PostMapping("/create")
    @Operation(summary = "创建考勤记录")
    public CommonResult<Long> createAttendance(@Valid @RequestBody AttendanceSaveRequest request) {
        return success(attendanceService.createAttendance(request));
    }

    @PutMapping("/update")
    @Operation(summary = "更新考勤记录")
    public CommonResult<Boolean> updateAttendance(@Valid @RequestBody AttendanceSaveRequest request) {
        attendanceService.updateAttendance(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除考勤记录")
    public CommonResult<Boolean> deleteAttendance(@RequestParam("id") Long id) {
        attendanceService.deleteAttendance(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取考勤分页")
    public CommonResult<PageResult<AttendanceResponse>> getAttendancePage(@Valid AttendancePageRequest request) {
        return success(attendanceService.getAttendancePage(request));
    }
}
