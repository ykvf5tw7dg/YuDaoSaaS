package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import com.alibaba.excel.EasyExcel;
import com.jyc.module.labor.controller.admin.dto.excel.EmployeeImportDTO;
import java.net.URLEncoder;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.jyc.module.labor.controller.admin.dto.request.EmployeePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.EmployeeSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.EmployeeResponse;
import com.jyc.module.labor.service.EmployeeService;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.Collections;

import org.springframework.web.multipart.MultipartFile;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "劳务派遣管理 - 员工管理")
@RestController
@RequestMapping("/labor/employee")
@Validated
public class EmployeeController {

    @PostMapping("/import")
    @Operation(summary = "批量导入员工")
    @PreAuthorize("@ss.hasPermission('labor:employee:create')")
    public CommonResult<Boolean> importEmployees(@RequestParam("file") MultipartFile file) throws IOException {
        employeeService.importEmployees(file);
        return success(true);
    }

    @GetMapping("/import-template")
    @Operation(summary = "下载导入模板")
    @PreAuthorize("@ss.hasPermission('labor:employee:query')")
    @ResponseBody
    public void importTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("员工导入模板", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
        
        try {
            EasyExcel.write(response.getOutputStream(), EmployeeImportDTO.class)
                .autoCloseStream(false)
                .sheet("员工信息")
                .doWrite(Collections.emptyList());
        } finally {
            response.flushBuffer();
        }
    }
    @Resource
    private EmployeeService employeeService;

    @PostMapping("/create")
    @Operation(summary = "创建员工")
    @PreAuthorize("@ss.hasPermission('labor:employee:create')")
    public CommonResult<Long> create(@Valid @RequestBody EmployeeSaveRequest request) {
        return success(employeeService.createEmployee(request));
    }

    @GetMapping("/page")
    @Operation(summary = "获得员工分页")
    @PreAuthorize("@ss.hasPermission('labor:employee:query')")
    public CommonResult<PageResult<EmployeeResponse>> getEmployeePage(@Valid EmployeePageRequest request) {
        PageResult<EmployeeResponse> pageResult = employeeService.getEmployeePage(request);
        return success(pageResult);
    }

    @PutMapping("/update")
    @Operation(summary = "更新员工")
    @PreAuthorize("@ss.hasPermission('labor:employee:update')")
    public CommonResult<Boolean> updateEmployee(@Valid @RequestBody EmployeeSaveRequest request) {
        employeeService.updateEmployee(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除员工")
    @PreAuthorize("@ss.hasPermission('labor:employee:delete')")
    public CommonResult<Boolean> deleteEmployee(@RequestParam("id") Long id) {
        employeeService.deleteEmployee(id);
        return success(true);
    }
}
