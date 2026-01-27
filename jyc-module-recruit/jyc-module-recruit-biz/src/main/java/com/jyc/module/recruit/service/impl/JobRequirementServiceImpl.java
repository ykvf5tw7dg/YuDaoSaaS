package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.mysql.JobRequirementMapper;
import com.jyc.module.recruit.dto.JobPublishResultDTO;
import com.jyc.module.recruit.dto.JobRequirementWithCompanyDTO;
import com.jyc.module.recruit.service.JobRequirementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 职位要求 Service 实现
 */
@Service
@RequiredArgsConstructor
public class JobRequirementServiceImpl extends ServiceImpl<JobRequirementMapper, JobRequirementDO> implements JobRequirementService {
    
    private final JobRequirementMapper jobRequirementMapper;
    
    @Override
    public List<JobRequirementDO> getAllJobRequirements() {
        return this.lambdaQuery()
                .eq(JobRequirementDO::getDeleted, 0)
                .orderByDesc(JobRequirementDO::getCreateTime)
                .list();
    }
    
    @Override
    public PageResult<JobRequirementWithCompanyDTO> getJobRequirementsWithFullCompanyPaginated(int page, int limit) {
        Page<Map<String, Object>> pageParam = new Page<>(page, limit);
        IPage<Map<String, Object>> jobPage = jobRequirementMapper.selectJobRequirementWithFullCompanyPage(pageParam);
        
        // 将 Map 转换为 DTO
        List<JobRequirementWithCompanyDTO> dtoList = jobPage.getRecords().stream()
                .map(this::convertMapToDTO)
                .collect(Collectors.toList());
        
        return new PageResult<>(dtoList, jobPage.getTotal());
    }
    
    @Override
    public JobRequirementWithCompanyDTO getJobRequirementWithCompanyById(Integer jobId) {
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();
        
        if (job == null) {
            throw new RuntimeException("职位要求不存在");
        }
        
        // 这里应该查询关联的公司信息，暂时返回职位信息
        JobRequirementWithCompanyDTO dto = new JobRequirementWithCompanyDTO();
        dto.setId(job.getId());
        dto.setPositionName(job.getPositionName());
        dto.setCompanyInfoId(job.getCompanyInfoId());
        // 添加其他字段...
        
        return dto;
    }
    
    /**
     * 将 Map 转换为 JobRequirementWithCompanyDTO
     */
    private JobRequirementWithCompanyDTO convertMapToDTO(Map<String, Object> map) {
        JobRequirementWithCompanyDTO dto = new JobRequirementWithCompanyDTO();
        
        // 设置职位要求字段
        if (map.get("id") != null) dto.setId(Integer.parseInt(map.get("id").toString()));
        if (map.get("position_name") != null) dto.setPositionName(map.get("position_name").toString());
        if (map.get("headcount") != null) dto.setHeadcount(map.get("headcount").toString());
        if (map.get("salary_range") != null) dto.setSalaryRange(map.get("salary_range").toString());
        if (map.get("priority") != null) dto.setPriority(map.get("priority").toString());
        if (map.get("job_description") != null) dto.setJobDescription(map.get("job_description").toString());
        if (map.get("position_type") != null) dto.setPositionType(map.get("position_type").toString());
        if (map.get("company_info_id") != null) dto.setCompanyInfoId(Integer.parseInt(map.get("company_info_id").toString()));
        if (map.get("work_experience") != null) dto.setWorkExperience(map.get("work_experience").toString());
        if (map.get("education_requirement") != null) dto.setEducationRequirement(map.get("education_requirement").toString());
        if (map.get("major_requirement") != null) dto.setMajorRequirement(map.get("major_requirement").toString());
        if (map.get("job_requirements") != null) dto.setJobRequirements(map.get("job_requirements").toString());
        if (map.get("job_responsibilities") != null) dto.setJobResponsibilities(map.get("job_responsibilities").toString());
        if (map.get("other_requirements") != null) dto.setOtherRequirements(map.get("other_requirements").toString());
        if (map.get("job_highlights") != null) dto.setJobHighlights(map.get("job_highlights").toString());
        if (map.get("work_time") != null) dto.setWorkTime(map.get("work_time").toString());
        if (map.get("publish_status") != null) dto.setPublishStatus(Integer.parseInt(map.get("publish_status").toString()));
        if (map.get("wordpress_post_id") != null) dto.setWordpressPostId(Integer.parseInt(map.get("wordpress_post_id").toString()));
        if (map.get("wordpress_post_url") != null) dto.setWordpressPostUrl(map.get("wordpress_post_url").toString());
        if (map.get("creator") != null) dto.setCreator(map.get("creator").toString());
        if (map.get("updater") != null) dto.setUpdater(map.get("updater").toString());
        if (map.get("deleted") != null) dto.setDeleted(Integer.parseInt(map.get("deleted").toString()));
        if (map.get("tenant_id") != null) dto.setTenantId(Integer.parseInt(map.get("tenant_id").toString()));
        
        // 设置公司信息字段
        if (map.get("company_name") != null) dto.setCompanyName(map.get("company_name").toString());
        if (map.get("work_location") != null) dto.setWorkLocation(map.get("work_location").toString());
        if (map.get("industry") != null) dto.setIndustry(map.get("industry").toString());
        
        return dto;
    }
    
    @Override
    public List<JobRequirementDO> getJobRequirementsByCompany(Integer companyId) {
        return this.lambdaQuery()
                .eq(JobRequirementDO::getCompanyInfoId, companyId)
                .eq(JobRequirementDO::getDeleted, 0)
                .list();
    }
    
    @Override
    @Transactional
    public JobRequirementDO createJobRequirement(Map<String, Object> request) {
        JobRequirementDO job = new JobRequirementDO();
        job.setPositionName((String) request.get("position_name"));
        job.setHeadcount((String) request.get("headcount"));
        job.setSalaryRange((String) request.get("salary_range"));
        job.setPriority((String) request.get("priority"));
        job.setJobDescription((String) request.get("job_description"));
        job.setPositionType((String) request.get("position_type"));
        
        if (request.get("company_info_id") != null) {
            job.setCompanyInfoId(Integer.parseInt(request.get("company_info_id").toString()));
        }
        
        job.setWorkExperience((String) request.get("work_experience"));
        job.setEducationRequirement((String) request.get("education_requirement"));
        job.setMajorRequirement((String) request.get("major_requirement"));
        job.setJobRequirements((String) request.get("job_requirements"));
        job.setJobResponsibilities((String) request.get("job_responsibilities"));
        job.setOtherRequirements((String) request.get("other_requirements"));
        job.setJobHighlights((String) request.get("job_highlights"));
        job.setWorkTime((String) request.get("work_time"));
        
        job.setPublishStatus(0); // 默认未发布
        job.setCreator("system");
        job.setCreateTime(LocalDateTime.now());
        job.setDeleted(0);
        
        this.save(job);
        return job;
    }
    
    @Override
    @Transactional
    public JobRequirementDO updateJobRequirement(Integer jobId, Map<String, Object> request) {
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();
        
        if (job == null) {
            throw new RuntimeException("职位要求不存在");
        }
        
        if (request.containsKey("position_name")) {
            job.setPositionName((String) request.get("position_name"));
        }
        if (request.containsKey("headcount")) {
            job.setHeadcount((String) request.get("headcount"));
        }
        if (request.containsKey("salary_range")) {
            job.setSalaryRange((String) request.get("salary_range"));
        }
        if (request.containsKey("priority")) {
            job.setPriority((String) request.get("priority"));
        }
        if (request.containsKey("job_description")) {
            job.setJobDescription((String) request.get("job_description"));
        }
        if (request.containsKey("position_type")) {
            job.setPositionType((String) request.get("position_type"));
        }
        if (request.containsKey("company_info_id")) {
            job.setCompanyInfoId(Integer.parseInt(request.get("company_info_id").toString()));
        }
        if (request.containsKey("work_experience")) {
            job.setWorkExperience((String) request.get("work_experience"));
        }
        if (request.containsKey("education_requirement")) {
            job.setEducationRequirement((String) request.get("education_requirement"));
        }
        if (request.containsKey("major_requirement")) {
            job.setMajorRequirement((String) request.get("major_requirement"));
        }
        if (request.containsKey("job_requirements")) {
            job.setJobRequirements((String) request.get("job_requirements"));
        }
        if (request.containsKey("job_responsibilities")) {
            job.setJobResponsibilities((String) request.get("job_responsibilities"));
        }
        if (request.containsKey("other_requirements")) {
            job.setOtherRequirements((String) request.get("other_requirements"));
        }
        if (request.containsKey("job_highlights")) {
            job.setJobHighlights((String) request.get("job_highlights"));
        }
        if (request.containsKey("work_time")) {
            job.setWorkTime((String) request.get("work_time"));
        }
        
        job.setUpdater("system");
        job.setUpdateTime(LocalDateTime.now());
        
        this.updateById(job);
        return job;
    }
    
    @Override
    @Transactional
    public boolean deleteJobRequirement(Integer jobId) {
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();
        
        if (job == null) {
            return false;
        }
        
        job.setDeleted(1);
        job.setUpdater("system");
        job.setUpdateTime(LocalDateTime.now());
        return this.updateById(job);
    }
    
    @Override
    @Transactional
    public JobPublishResultDTO publishJobToWordpress(Integer jobId) {
        JobRequirementDO job = this.lambdaQuery()
                .eq(JobRequirementDO::getId, jobId)
                .eq(JobRequirementDO::getDeleted, 0)
                .one();
        
        if (job == null) {
            throw new RuntimeException("职位要求不存在");
        }
        
        // 模拟发布到WordPress
        job.setPublishStatus(1);
        job.setPublishDate(LocalDateTime.now());
        job.setWordpressPostId(1000 + jobId); // 模拟WordPress文章ID
        job.setWordpressPostUrl("https://example.com/job/" + jobId);
        job.setUpdater("system");
        job.setUpdateTime(LocalDateTime.now());
        
        this.updateById(job);
        
        JobPublishResultDTO result = new JobPublishResultDTO();
        result.setSuccess(true);
        result.setMessage("职位发布成功");
        result.setWordpressPostId(job.getWordpressPostId());
        result.setWordpressPostUrl(job.getWordpressPostUrl());
        return result;
    }
}
