package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.labor.controller.admin.dto.request.InsurancePageRequest;
import com.jyc.module.labor.controller.admin.dto.request.InsuranceSaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.InsuranceResponse;
import com.jyc.module.labor.service.InsuranceManageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 社保管理")
@RestController
@RequestMapping("/labor/insurance")
@Validated
public class InsuranceController {

    @Resource
    private InsuranceManageService insuranceManageService;

    @PostMapping("/create")
    @Operation(summary = "创建社保信息")
    public CommonResult<Long> createInsurance(@Valid @RequestBody InsuranceSaveRequest request) {
        return success(insuranceManageService.createInsurance(request));
    }

    @PutMapping("/update")
    @Operation(summary = "更新社保信息")
    public CommonResult<Boolean> updateInsurance(@Valid @RequestBody InsuranceSaveRequest request) {
        insuranceManageService.updateInsurance(request);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除社保信息")
    public CommonResult<Boolean> deleteInsurance(@RequestParam("id") Long id) {
        insuranceManageService.deleteInsurance(id);
        return success(true);
    }

    @GetMapping("/page")
    @Operation(summary = "获取社保信息分页")
    public CommonResult<PageResult<InsuranceResponse>> getInsurancePage(@Valid InsurancePageRequest request) {
        return success(insuranceManageService.getInsurancePage(request));
    }
}
