package com.jyc.module.labor.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.jyc.module.labor.controller.admin.dto.request.CompanyPageRequest;
import com.jyc.module.labor.controller.admin.dto.request.CompanySaveRequest;
import com.jyc.module.labor.controller.admin.dto.response.CompanyResponse;
import com.jyc.module.labor.service.CompanyManageService;

import javax.annotation.Resource;
import javax.validation.Valid;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

@Tag(name = "劳务派遣管理 - 单位管理")
@RestController
@RequestMapping("/labor/company")
@Validated
public class CompanyManageController {
    @Resource
    private CompanyManageService companyManageService;

    @PostMapping("/create")
    @Operation(summary = "创建单位")
    @PreAuthorize("@ss.hasPermission('labor:company:create')")
    public CommonResult<Long> create(@Valid @RequestBody CompanySaveRequest request) {
        return success(companyManageService.createCompany(request));
    }

    @GetMapping("/page")
    @Operation(summary = "获得单位分页")
    @PreAuthorize("@ss.hasPermission('labor:company:query')")
    public CommonResult<PageResult<CompanyResponse>> getCompanyPage(@Valid CompanyPageRequest request) {
        PageResult<CompanyResponse> pageResult = companyManageService.getCompanyPage(request);
        return success(pageResult);
    }
}
