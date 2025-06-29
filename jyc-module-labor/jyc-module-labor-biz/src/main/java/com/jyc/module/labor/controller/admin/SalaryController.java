package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.SalaryPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.SalarySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.SalaryResponse;
import com.jyc.module.labor.service.SalaryManageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 薪资管理")
@RestController
@RequestMapping("/labor/salary")
@Validated
public class SalaryController {

    @Resource
    private SalaryManageService salaryManageService;

    @PostMapping("/create")
    @Operation(summary = "创建薪资记录")
    public CommonResult<Long> createSalary(@Valid @RequestBody SalarySaveRequest request) {
        return success(salaryManageService.createSalary(request));
    }

    @PutMapping("/update")
    @Operation(summary = "更新薪资记录")
    public CommonResult<Boolean> updateSalary(@Valid @RequestBody SalarySaveRequest request) {
        salaryManageService.updateSalary(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除薪资记录")
    public CommonResult<Boolean> deleteSalary(@RequestParam("id") Long id) {
        salaryManageService.deleteSalary(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取薪资记录分页")
    public CommonResult<PageResult<SalaryResponse>> getSalaryPage(@Valid SalaryPageRequest request) {
        return success(salaryManageService.getSalaryPage(request));
    }
}
