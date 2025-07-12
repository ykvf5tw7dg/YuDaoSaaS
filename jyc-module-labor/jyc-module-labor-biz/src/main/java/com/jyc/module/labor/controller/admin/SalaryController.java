package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.excel.EasyExcel;
import com.jyc.module.labor.controller.admin.dto.excel.AttendanceImportDTO;
import com.jyc.module.labor.controller.admin.dto.excel.SalaryImportDTO;
import com.jyc.module.labor.controller.admin.dto.request.SalaryPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.SalarySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.SalaryResponse;
import com.jyc.module.labor.service.SalaryService;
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

@Tag(name = "管理后台 - 薪资管理")
@RestController
@RequestMapping("/labor/salary")
@Validated
public class SalaryController {

    @Resource
    private SalaryService salaryService;

    @PostMapping("/import")
    @Operation(summary = "批量导入薪酬数据")
    @PreAuthorize("@ss.hasPermission('labor:salary:create')")
    public CommonResult<Boolean> importData(@RequestParam("file") MultipartFile file) throws IOException {
        salaryService.importData(file);
        return success(true);
    }

    @GetMapping("/import-template")
    @Operation(summary = "下载导入模板")
    @PreAuthorize("@ss.hasPermission('labor:salary:query')")
    @ResponseBody
    public void importTemplate(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("薪酬数据导入模板", "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

        try {
            EasyExcel.write(response.getOutputStream(), SalaryImportDTO.class)
                    .autoCloseStream(false)
                    .sheet("薪酬信息")
                    .doWrite(Collections.emptyList());
        } finally {
            response.flushBuffer();
        }
    }

    @PostMapping("/create")
    @Operation(summary = "创建薪资记录")
    public CommonResult<Long> createSalary(@Valid @RequestBody SalarySaveRequest request) {
        return success(salaryService.createSalary(request));
    }

    @PutMapping("/update")
    @Operation(summary = "更新薪资记录")
    public CommonResult<Boolean> updateSalary(@Valid @RequestBody SalarySaveRequest request) {
        salaryService.updateSalary(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除薪资记录")
    public CommonResult<Boolean> deleteSalary(@RequestParam("id") Long id) {
        salaryService.deleteSalary(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取薪资记录分页")
    public CommonResult<PageResult<SalaryResponse>> getSalaryPage(@Valid SalaryPageRequest request) {
        return success(salaryService.getSalaryPage(request));
    }
}
