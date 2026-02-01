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
import java.util.function.Consumer;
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
        safeSetInteger(map, "id", dto::setId);
        safeSetString(map, "position_name", dto::setPositionName);
        safeSetString(map, "headcount", dto::setHeadcount);
        safeSetString(map, "salary_range", dto::setSalaryRange);
        safeSetString(map, "priority", dto::setPriority);
        safeSetString(map, "job_description", dto::setJobDescription);
        safeSetString(map, "position_type", dto::setPositionType);
        safeSetInteger(map, "company_info_id", dto::setCompanyInfoId);
        safeSetString(map, "work_experience", dto::setWorkExperience);
        safeSetString(map, "education_requirement", dto::setEducationRequirement);
        safeSetString(map, "major_requirement", dto::setMajorRequirement);
        safeSetString(map, "job_requirements", dto::setJobRequirements);
        safeSetString(map, "job_responsibilities", dto::setJobResponsibilities);
        safeSetString(map, "other_requirements", dto::setOtherRequirements);
        safeSetString(map, "job_highlights", dto::setJobHighlights);
        safeSetString(map, "work_time", dto::setWorkTime);
        safeSetInteger(map, "publish_status", dto::setPublishStatus);
        safeSetLocalDateTime(map, "publish_date", dto::setPublishDate);
        safeSetInteger(map, "wordpress_post_id", dto::setWordpressPostId);
        safeSetString(map, "wordpress_post_url", dto::setWordpressPostUrl);
        safeSetString(map, "creator", dto::setCreator);
        safeSetLocalDateTime(map, "create_time", dto::setCreateTime);
        safeSetString(map, "updater", dto::setUpdater);
        safeSetLocalDateTime(map, "update_time", dto::setUpdateTime);
        safeSetInteger(map, "deleted", dto::setDeleted);
        safeSetInteger(map, "tenant_id", dto::setTenantId);
        
        // 设置公司信息字段
        safeSetString(map, "company_name", dto::setCompanyName);
        safeSetString(map, "work_location", dto::setWorkLocation);
        safeSetString(map, "industry", dto::setIndustry);
        
        return dto;
    }
    
    /**
     * 安全设置字符串值
     */
    private void safeSetString(Map<String, Object> map, String key, java.util.function.Consumer<String> setter) {
        if (map.get(key) != null) {
            setter.accept(map.get(key).toString());
        }
    }
    
    /**
     * 安全设置整数值
     */
    private void safeSetInteger(Map<String, Object> map, String key, java.util.function.Consumer<Integer> setter) {
        if (map.get(key) != null) {
            try {
                setter.accept(Integer.parseInt(map.get(key).toString()));
            } catch (NumberFormatException e) {
                // 忽略转换错误
            }
        }
    }
    
    /**
     * 安全设置LocalDateTime值
     */
    private void safeSetLocalDateTime(Map<String, Object> map, String key, Consumer<LocalDateTime> setter) {
        if (map.get(key) != null) {
            Object value = map.get(key);
            try {
                if (value instanceof LocalDateTime) {
                    setter.accept((LocalDateTime) value);
                } else if (value instanceof java.sql.Timestamp) {
                    setter.accept(((java.sql.Timestamp) value).toLocalDateTime());
                } else {
                    // 尝试解析字符串
                    setter.accept(LocalDateTime.parse(value.toString().replace(" ", "T")));
                }
            } catch (Exception e) {
                // 忽略转换错误
            }
        }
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
