package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoResponse;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyMatchingLogDetailsResponse;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.service.CompanyInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.List;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 公司信息控制器
 */
@Tag(name = "管理后台 - 公司信息管理")
@RestController
@RequestMapping("/recruit/company")
@Validated
public class CompanyInfoController {

    @Resource
    private CompanyInfoService companyInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建公司信息")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:create')")
    public CommonResult<Integer> create(@Valid @RequestBody CompanyInfoCreateRequest request) {
        Integer id = companyInfoService.create(request);
        return success(id);
    }

    @PostMapping("/update/{companyId}")
    @Operation(summary = "修改公司信息")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:update')")
    public CommonResult<Boolean> update(@Valid @RequestBody CompanyInfoUpdateRequest request, @PathVariable Integer companyId) {
        companyInfoService.update(request,  companyId);
        return success(true);
    }

    @PostMapping("/delete")
    @Operation(summary = "删除公司信息")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:delete')")
    public CommonResult<Boolean> delete(@RequestParam("id") Integer id) {
        companyInfoService.delete(id);
        return success(true);
    }

    @PostMapping("/page")
    @Operation(summary = "获得公司信息分页")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<PageResult<CompanyInfoResponse>> page(@Valid @RequestBody CompanyInfoPageRequest request) {
        PageResult<CompanyInfoResponse> pageResult = companyInfoService.getPage(request);
        return success(pageResult);
    }

    @GetMapping("/{companyId}")
    @Operation(summary = "获得公司信息详情")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<CompanyInfoResponse> get(@PathVariable Integer companyId) {
        CompanyInfoResponse companyInfo = companyInfoService.get(companyId);
        return success(companyInfo);
    }

    @GetMapping("/list")
    @Operation(summary = "获取所有公司信息")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<List<CompanyInfoDO>> getCompanies() {
        List<CompanyInfoDO> companies = companyInfoService.getAllCompanies();
        return success(companies);
    }

    @GetMapping("/search")
    @Operation(summary = "根据公司名称搜索")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<PageResult<CompanyInfoResponse>> searchCompaniesByName(
            @RequestParam(defaultValue = "") String companyName,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit) {

        PageResult<CompanyInfoResponse> pageResult = companyInfoService.searchCompaniesByName(companyName, page, limit);
        return success(pageResult);
    }

    /**
     * 根据公司ID推荐匹配的简历 - 透传到Python服务
     */
    @GetMapping(path = {"/{companyId}/recommend-resumes", "/{companyId}/rematch"})
    @Operation(summary = "根据公司ID推荐匹配的简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:recommend')")
    public ResponseEntity<String> recommendResumesForCompany(
            @PathVariable Integer companyId,
            @RequestParam(required = false) Integer topK,
            @RequestParam(required = false) Boolean saveMatchingLog,
            @RequestParam(required = false) String creator) {
        try {
            // 直接转发请求到Python服务，返回原始响应
            String pythonResponse = companyInfoService.recommendResumesForCompany(companyId, topK, saveMatchingLog, creator);

            // 返回Python服务的原始响应
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(pythonResponse);

        } catch (Exception e) {
            // 返回错误响应，保持与Python服务一致的格式
            String errorMessage = e.getMessage();
            String errorResponse = "{\"error\": \"" +
                                   (errorMessage != null ? errorMessage.replace("\"", "\\\"") : "未知错误") +
                                   "\"}";

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(errorResponse);
        }
    }

    /**
     * 获取公司匹配记录详情
     * 对应Python的 get_company_matching_log_details 方法
     */
    @GetMapping("/matching-logs/{logId}/details")
    @Operation(summary = "获取公司匹配记录详情")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<CompanyMatchingLogDetailsResponse> getCompanyMatchingLogDetails(
            @PathVariable Integer logId) {
        CompanyMatchingLogDetailsResponse response = companyInfoService.getCompanyMatchingLogDetails(logId);
        return success(response);
    }

    /**
     * 获取公司LLM标准化分析结果 - 透传到Python服务
     */
    @GetMapping("/{companyId}/analyze")
    @Operation(summary = "获取公司LLM标准化分析结果")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public ResponseEntity<String> getCompanyLlmAnalyze(
            @PathVariable Integer companyId) {
        try {
            // 直接转发请求到Python服务，返回原始响应
            String pythonResponse = companyInfoService.getCompanyLlmAnalyze(companyId);

            // 返回Python服务的原始响应
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(pythonResponse);

        } catch (Exception e) {
            // 返回错误响应，保持与Python服务一致的格式
            String errorMessage = e.getMessage();
            String errorResponse = "{\"error\": \"" +
                                   (errorMessage != null ? errorMessage.replace("\"", "\\\"") : "未知错误") +
                                   "\"}";

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(errorResponse);
        }
    }
}
