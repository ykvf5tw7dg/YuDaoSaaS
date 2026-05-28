package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.jyc.module.recruit.client.RecruitAssistantClient;
import com.jyc.module.recruit.controller.admin.dto.request.CompanyInfoCreateRequest;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementPageReqVO;
import com.jyc.module.recruit.controller.admin.vo.JobRequirementSaveReqVO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.controller.admin.dto.response.ImportJobResult;
import com.jyc.module.recruit.dto.JobPublishResultDTO;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.CompanyInfoService;
import com.jyc.module.recruit.service.JobRequirementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

/**
 * 职位要求控制器
 */
@Tag(name = "管理后台 - 职位要求管理")
@RestController
@RequestMapping("/recruit/job-requirements")
@Validated
public class JobRequirementController {

    @Resource
    private JobRequirementService jobRequirementService;

    @Resource
    private CompanyInfoService companyInfoService;

    @Resource
    private RecruitAssistantClient recruitAssistantClient;

    /**
     * 分页查询职位要求（包含完整公司信息）
     * 支持按职位名称、职位类型、优先级、公司名称、发布状态、发布日期、标签过滤
     */
    @GetMapping("/page")
    @Operation(summary = "分页查询职位要求")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:query')")
    public CommonResult<PageResult<JobRequirementWithCompanyDTO>> getJobRequirementsPaginated(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit,
            @RequestParam(required = false) String positionName,
            @RequestParam(required = false) String positionType,
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) Integer companyInfoId,
            @RequestParam(required = false) Integer publishStatus,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date publishStartTime,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date publishEndTime,
            @RequestParam(required = false) Long tagId) {

        JobRequirementPageReqVO reqVO = new JobRequirementPageReqVO();
        reqVO.setPageNo(page);
        reqVO.setPageSize(limit);
        reqVO.setPositionName(positionName);
        reqVO.setPositionType(positionType);
        reqVO.setPriority(priority);
        reqVO.setCompanyName(companyName);
        reqVO.setCompanyInfoId(companyInfoId);
        reqVO.setPublishStatus(publishStatus);
        reqVO.setTagId(tagId);
        // 转换日期
        if (publishStartTime != null) {
            reqVO.setPublishStartTime(publishStartTime);
        }
        if (publishEndTime != null) {
            reqVO.setPublishEndTime(publishEndTime);
        }

        return success(jobRequirementService.getJobRequirementsWithFullCompanyPaginated(reqVO));
    }

    /**
     * 根据ID获取职位要求（包含完整公司信息）
     */
    @GetMapping("/get/{jobId}")
    @Operation(summary = "根据ID获取职位要求详情")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:query')")
    public CommonResult<JobRequirementWithCompanyDTO> getJobRequirement(@PathVariable Integer jobId) {
        JobRequirementWithCompanyDTO job = jobRequirementService.getJobRequirementWithCompanyById(jobId);
        return success(job);
    }

    /**
     * 根据公司ID获取职位要求
     */
    @GetMapping("/company/{companyId}")
    @Operation(summary = "根据公司ID获取职位要求")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:query')")
    public CommonResult<List<JobRequirementDO>> getJobRequirementsByCompany(@PathVariable Integer companyId) {
        List<JobRequirementDO> jobRequirements = jobRequirementService.getJobRequirementsByCompany(companyId);
        return success(jobRequirements);
    }

    /**
     * 创建职位要求
     */
    @PostMapping("/create")
    @Operation(summary = "创建职位要求")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:create')")
    public CommonResult<JobRequirementDO> createJobRequirement(@Valid @RequestBody JobRequirementSaveReqVO reqVO) {
        JobRequirementDO job = jobRequirementService.createJobRequirement(reqVO);
        return success(job);
    }

    /**
     * 创建职位（包含公司信息）
     * 先创建公司信息，再创建职位要求
     */
    @PostMapping("/job")
    @Operation(summary = "创建职位（包含公司信息）")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:create')")
    public CommonResult<List<JobRequirementDO>> createJob(@RequestBody Map<String, Object> requestBody) {
        // 1. 提取并创建公司信息
        Map<String, Object> companyInfoMap = (Map<String, Object>) requestBody.get("companyInfo");
        if (companyInfoMap == null) {
            return CommonResult.error(400, "公司信息不能为空");
        }
        
        CompanyInfoCreateRequest companyRequest = JsonUtils.parseObject(JsonUtils.toJsonString(companyInfoMap), CompanyInfoCreateRequest.class);
        Integer companyInfoId = companyInfoService.create(companyRequest);
        
        // 2. 提取并创建职位要求
        List<Map<String, Object>> jobRequirementsMap = (List<Map<String, Object>>) requestBody.get("jobRequirements");
        if (jobRequirementsMap == null || jobRequirementsMap.isEmpty()) {
            return CommonResult.error(400, "职位信息不能为空");
        }
        
        List<JobRequirementDO> createdJobs = new ArrayList<>();
        for (Map<String, Object> jobMap : jobRequirementsMap) {
            JobRequirementSaveReqVO jobReqVO = JsonUtils.parseObject(JsonUtils.toJsonString(jobMap), JobRequirementSaveReqVO.class);
            jobReqVO.setCompanyInfoId(companyInfoId); // 设置公司ID
            JobRequirementDO createdJob = jobRequirementService.createJobRequirement(jobReqVO);
            createdJobs.add(createdJob);
        }
        
        return success(createdJobs);
    }

    /**
     * 更新职位要求
     */
    @PutMapping("/update/{jobId}")
    @Operation(summary = "更新职位要求")
    @Parameter(name = "jobId", description = "职位要求ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:update')")
    public CommonResult<JobRequirementDO> updateJobRequirement(@PathVariable Integer jobId,
                                                               @Valid @RequestBody JobRequirementSaveReqVO reqVO) {
        JobRequirementDO job = jobRequirementService.updateJobRequirement(jobId, reqVO);
        return success(job);
    }

    /**
     * 删除职位要求
     */
    @DeleteMapping("/delete/{jobId}")
    @Operation(summary = "删除职位要求")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:delete')")
    public CommonResult<String> deleteJobRequirement(@PathVariable Integer jobId) {
        OperationResultDTO result = jobRequirementService.deleteJobRequirement(jobId);
        if (result.getSuccess()) {
            return CommonResult.success(result.getMessage());
        } else {
            return CommonResult.error(result.getErrorCode() != null ? result.getErrorCode() : 500,
                                      result.getMessage());
        }
    }

    /**
     * 发布职位
     * @param jobId 职位ID
     * @param publishType 发布类型：1-修改发布状态为已发布，2-发布到WordPress
     */
    @PostMapping("/publish/{jobId}")
    @Operation(summary = "发布职位")
    @Parameter(name = "publishType", description = "发布类型：1-修改发布状态为已发布，2-发布到WordPress", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:publish')")
    public CommonResult<JobPublishResultDTO> publish(
            @PathVariable Integer jobId,
            @RequestParam Integer publishType) {
        try {
            JobPublishResultDTO result = jobRequirementService.publish(jobId, publishType);

            if (result.getSuccess()) {
                return success(result);
            } else {
                return CommonResult.error(500, result.getMessage());
            }
        } catch (RuntimeException e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    /**
     * 取消发布职位
     * @param jobId 职位ID
     */
    @PostMapping("/unpublish/{jobId}")
    @Operation(summary = "取消发布职位")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:publish')")
    public CommonResult<JobPublishResultDTO> unpublish(@PathVariable Integer jobId) {
        try {
            JobPublishResultDTO result = jobRequirementService.unpublish(jobId);

            if (result.getSuccess()) {
                return success(result);
            } else {
                return CommonResult.error(500, result.getMessage());
            }
        } catch (RuntimeException e) {
            return CommonResult.error(500, e.getMessage());
        }
    }

    /**
     * 更新职位标签
     * @param jobId 职位ID
     * @param tagIds 标签ID列表
     */
    @PutMapping("/{jobId}/tags")
    @Operation(summary = "更新职位标签")
    @Parameter(name = "jobId", description = "职位ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:update')")
    public CommonResult<Boolean> updateJobTags(
            @PathVariable Integer jobId,
            @RequestBody List<Long> tagIds) {
        jobRequirementService.updateJobTags(jobId, tagIds);
        return success(true);
    }

    /**
     * 获取职位的标签ID列表
     * @param jobId 职位ID
     */
    @GetMapping("/{jobId}/tags")
    @Operation(summary = "获取职位的标签ID列表")
    @Parameter(name = "jobId", description = "职位ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:query')")
    public CommonResult<List<Long>> getJobTags(@PathVariable Integer jobId) {
        List<Long> tagIds = jobRequirementService.getJobTagIds(jobId);
        return success(tagIds);
    }

    /**
     * 岗位标准化（调用Python AI服务生成结构化岗位画像）
     */
    @PostMapping("/{jobId}/standardize")
    @Operation(summary = "岗位标准化")
    @Parameter(name = "jobId", description = "职位ID", required = true)
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:update')")
    public CommonResult<Map<String, Object>> standardizePosition(@PathVariable Integer jobId) {
        try {
            String response = recruitAssistantClient.standardizePosition(jobId, true).block();
            Map<String, Object> pythonResp = JsonUtils.parseObject(response, Map.class);
            Integer code = (Integer) pythonResp.get("code");
            if (code != null && code != 0) {
                return CommonResult.error(code, (String) pythonResp.get("msg"));
            }
            return success((Map<String, Object>) pythonResp.get("data"));
        } catch (org.springframework.web.reactive.function.client.WebClientRequestException e) {
            if (e.getCause() instanceof java.net.ConnectException) {
                return CommonResult.error(503, "AI岗位标准化服务暂时不可用");
            }
            return CommonResult.error(500, "岗位标准化失败: " + e.getMessage());
        } catch (Exception e) {
            if (e instanceof java.util.concurrent.TimeoutException) {
                return CommonResult.error(504, "AI岗位标准化服务响应超时");
            }
            return CommonResult.error(500, "岗位标准化失败: " + e.getMessage());
        }
    }
    /**
     * 获取所有岗位简单列表（用于下拉选择）
     * 只返回 id 和 positionName，不需要权限校验
     */
    @GetMapping("/list-all-simple")
    @Operation(summary = "获取所有岗位简单列表")
    public CommonResult<List<Map<String, Object>>> listAllSimple() {
        List<JobRequirementDO> jobs = jobRequirementService.getAllJobRequirements();
        List<Map<String, Object>> result = jobs.stream().map(j -> {
            Map<String, Object> m = new HashMap<>();
            m.put("id", j.getId());
            m.put("positionName", j.getPositionName());
            return m;
        }).collect(Collectors.toList());
        return success(result);
    }

    /**
     * 从Excel批量导入岗位
     * 支持多个Excel文件并发导入，每个文件逐行解析，单行失败不阻塞其他行
     */
    @PostMapping("/import-excel")
    @Operation(summary = "从Excel批量导入岗位")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:create')")
    public CommonResult<List<ImportJobResult>> importJobsFromExcel(
            @RequestParam("files") List<MultipartFile> files,
            @RequestParam("companyId") Integer companyId) {
        List<ImportJobResult> results = jobRequirementService.importJobsFromExcel(files, companyId);
        return success(results);
    }
}
