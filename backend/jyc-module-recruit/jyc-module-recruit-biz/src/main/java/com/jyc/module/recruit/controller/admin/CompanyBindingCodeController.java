package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyBindingCodeResponse;
import com.jyc.module.recruit.service.CompanyBindingCodeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 企业绑定码控制器
 */
@Tag(name = "管理后台 - 企业绑定码管理")
@RestController
@RequestMapping("/recruit/company")
@Validated
public class CompanyBindingCodeController {

    @Resource
    private CompanyBindingCodeService bindingCodeService;

    /**
     * 生成或刷新企业绑定码
     */
    @PostMapping("/{companyId}/binding-code")
    @Operation(summary = "生成或刷新企业绑定码")
    @Parameter(name = "companyId", description = "企业ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:company-info:update')")
    public CommonResult<CompanyBindingCodeResponse> generateBindingCode(@PathVariable Integer companyId) {
        CompanyBindingCodeResponse response = bindingCodeService.refreshBindingCode(companyId);
        return success(response);
    }

    /**
     * 获取企业当前绑定码
     */
    @GetMapping("/{companyId}/binding-code")
    @Operation(summary = "获取企业当前绑定码")
    @Parameter(name = "companyId", description = "企业ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<CompanyBindingCodeResponse> getBindingCode(@PathVariable Integer companyId) {
        CompanyBindingCodeResponse response = bindingCodeService.getBindingCode(companyId);
        return success(response);
    }
}