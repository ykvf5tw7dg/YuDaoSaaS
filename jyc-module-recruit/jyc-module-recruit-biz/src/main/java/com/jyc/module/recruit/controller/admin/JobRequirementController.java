package com.jyc.module.recruit.controller.admin;

import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dto.JobPublishResultDTO;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;
import com.jyc.module.recruit.service.JobRequirementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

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
    
    /**
     * 获取所有职位要求
     */
    @GetMapping("/list")
    @Operation(summary = "获取所有职位要求")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:query')")
    public CommonResult<List<JobRequirementDO>> getJobRequirements() {
        List<JobRequirementDO> jobRequirements = jobRequirementService.getAllJobRequirements();
        return success(jobRequirements);
    }
    
    /**
     * 分页查询职位要求（包含完整公司信息）
     */
    @GetMapping("/page")
    @Operation(summary = "分页查询职位要求")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:query')")
    public CommonResult<PageResult<JobRequirementWithCompanyDTO>> getJobRequirementsPaginated(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit) {
        
        PageResult<JobRequirementWithCompanyDTO> pageResult = jobRequirementService.getJobRequirementsWithFullCompanyPaginated(page, limit);
        
        return success(pageResult);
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
    public CommonResult<JobRequirementDO> createJobRequirement(@RequestBody Map<String, Object> request) {
        if (request.get("position_name") == null) {
            return CommonResult.error(400, "职位名称是必填字段");
        }
        
        JobRequirementDO job = jobRequirementService.createJobRequirement(request);
        return success(job);
    }
    
    /**
     * 删除职位要求
     */
    @DeleteMapping("/delete/{jobId}")
    @Operation(summary = "删除职位要求")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:delete')")
    public CommonResult<String> deleteJobRequirement(@PathVariable Integer jobId) {
        boolean success = jobRequirementService.deleteJobRequirement(jobId);
        if (success) {
            return CommonResult.success("删除成功");
        } else {
            return CommonResult.error(500, "删除失败");
        }
    }
    
    /**
     * 发布职位到WordPress
     */
    @PostMapping("/publish/{jobId}")
    @Operation(summary = "发布职位到WordPress")
    @PreAuthorize("@ss.hasPermission('recruit:job-requirement:publish')")
    public CommonResult<JobPublishResultDTO> publishJobToWordpress(@PathVariable Integer jobId) {
        JobPublishResultDTO result = jobRequirementService.publishJobToWordpress(jobId);
        
        if (result.getSuccess()) {
            return success(result);
        } else {
            return CommonResult.error(500, result.getMessage());
        }
    }
}
