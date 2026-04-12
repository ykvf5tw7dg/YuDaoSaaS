package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
// import com.jyc.module.recruit.client.ReactiveAssistantClient; // 已删除Python服务依赖
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoPageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserCompanyCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.UserCompanyPageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoListResponse;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyInfoResponse;
import com.jyc.module.recruit.controller.admin.dto.response.CompanyMatchingLogDetailsResponse;
import com.jyc.module.recruit.controller.admin.dto.response.UserCompanyResponse;
import com.jyc.module.recruit.convert.CompanyInfoConverter;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.JobSeekerDO;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.CompanyInfoService;
import com.jyc.module.recruit.service.UserCompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
// import org.springframework.http.ResponseEntity; // Python服务已移除
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
// import reactor.core.publisher.Mono; // Python服务已移除

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.Min;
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
    // @Resource
    // private ReactiveAssistantClient reactiveAssistantClient; // 已删除Python服务依赖
    @Resource
    private UserCompanyService userCompanyService;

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
        OperationResultDTO result = companyInfoService.delete(id);
        if (result.getSuccess()) {
            return success(true);
        } else {
            return CommonResult.error(result.getErrorCode() != null ? result.getErrorCode() : 500, 
                                      result.getMessage());
        }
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
    public CommonResult<List<CompanyInfoListResponse>> getCompanies() {
        List<CompanyInfoDO> companies = companyInfoService.getAllCompanies();
        List<CompanyInfoListResponse> responseList = CompanyInfoConverter.INSTANCE.toListResponseList(companies);
        return success(responseList);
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
     * 注意：此功能依赖Python向量数据库，暂未迁移到Java
     */
    // TODO: 需要决定是否迁移向量数据库匹配功能，或保持Python服务调用
    /*
    @GetMapping(path = {"/{companyId}/recommend-resumes", "/{companyId}/rematch"})
    @Operation(summary = "根据公司ID推荐匹配的简历")
    @PreAuthorize("@ss.hasPermission('recruit:resume:recommend')")
    public Mono<ResponseEntity<String>> recommendResumesForCompany(
            @PathVariable Integer companyId,
            @RequestParam(required = false) Integer topK,
            @RequestParam(required = false) Boolean saveMatchingLog,
            @RequestParam(required = false) String creator) {
        StringBuilder endpoint = new StringBuilder("/recruit-assistant/company/" + companyId + "/recommend-resumes");
        boolean hasParam = false;
        if (topK != null) {
            endpoint.append("?topK=").append(topK);
            hasParam = true;
        }
        if (saveMatchingLog != null) {
            endpoint.append(hasParam ? "&" : "?").append("saveMatchingLog=").append(saveMatchingLog);
            hasParam = true;
        }
        if (creator != null && !creator.isEmpty()) {
            endpoint.append(hasParam ? "&" : "?").append("creator=").append(creator);
        }
        return reactiveAssistantClient.forwardGetRequest(endpoint.toString());
    }
    */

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
     * 注意：此功能依赖Python向量数据库，暂未迁移到Java
     */
    // TODO: 需要决定是否迁移向量数据库匹配功能，或保持Python服务调用
    /*
    @GetMapping("/{companyId}/analyze")
    @Operation(summary = "获取公司LLM标准化分析结果")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public Mono<ResponseEntity<String>> getCompanyLlmAnalyze(
            @PathVariable Integer companyId) {
        final String endpoint = "/recruit-assistant/company/" + companyId + "/analyze";
        return reactiveAssistantClient.forwardGetRequest(endpoint);
    }
    */

    // ==================== 成员管理相关接口 ====================

    /**
     * 获取公司成员列表
     */
    @GetMapping("/{companyId}/members")
    @Operation(summary = "获取公司成员列表")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<PageResult<UserCompanyResponse>> getCompanyMembers(
            @PathVariable Integer companyId,
            @Valid UserCompanyPageRequest request) {
        return success(userCompanyService.getMembersByCompanyId(companyId, request));
    }

    /**
     * 添加公司成员
     */
    @PostMapping("/member/create")
    @Operation(summary = "添加公司成员")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:update')")
    public CommonResult<Boolean> addMember(@Valid @RequestBody UserCompanyCreateRequest request) {
        userCompanyService.addMember(request);
        return success(true);
    }

    /**
     * 解除成员绑定
     */
    @DeleteMapping("/member/delete")
    @Operation(summary = "解除成员绑定")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:update')")
    public CommonResult<Boolean> removeMember(
            @RequestParam @Min(1) Integer userId,
            @RequestParam @Min(1) Integer companyId) {
        userCompanyService.removeMember(userId, companyId);
        return success(true);
    }

    /**
     * 搜索可添加的用户
     */
    @GetMapping("/search-users")
    @Operation(summary = "搜索可添加的用户")
    @PreAuthorize("@ss.hasPermission('recruit:company-info:query')")
    public CommonResult<PageResult<JobSeekerDO>> searchUsers(
            @RequestParam(required = false) String keyword,
            @RequestParam Integer companyId,
            @RequestParam(defaultValue = "1") Integer pageNo,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        return success(userCompanyService.searchUsers(keyword, companyId, pageNo, pageSize));
    }
}
