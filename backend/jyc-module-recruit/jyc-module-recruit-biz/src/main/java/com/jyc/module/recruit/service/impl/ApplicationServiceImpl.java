package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.dto.request.ApplicationPageRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ApplicationResponse;
import com.jyc.module.recruit.dal.dataobject.ApplicationDO;
import com.jyc.module.recruit.dal.dataobject.CompanyInfoDO;
import com.jyc.module.recruit.dal.dataobject.JobRequirementDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ApplicationMapper;
import com.jyc.module.recruit.dal.mysql.CompanyInfoMapper;
import com.jyc.module.recruit.dal.mysql.JobRequirementMapper;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 招聘申请 Service 实现
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationMapper applicationMapper;
    private final JobRequirementMapper jobRequirementMapper;
    private final ResumeMapper resumeMapper;
    private final CompanyInfoMapper companyInfoMapper;

    @Override
    public PageResult<ApplicationResponse> getApplicationPage(ApplicationPageRequest request) {
        // 使用自定义 JOIN 查询，支持关联字段筛选和正确分页
        Page<ApplicationResponse> page = new Page<>(request.getPageNo(), request.getPageSize());
        Page<ApplicationResponse> result = applicationMapper.selectApplicationPage(page, request);
        return new PageResult<>(result.getRecords(), result.getTotal());
    }

    @Override
    public ApplicationResponse getApplicationById(Integer id) {
        ApplicationDO applicationDO = applicationMapper.selectById(id);
        if (applicationDO == null || applicationDO.getDeleted() == 1) {
            return null;
        }
        
        ApplicationResponse response = convertToResponse(applicationDO);
        
        // 设置职位信息
        if (applicationDO.getJobId() != null) {
            JobRequirementDO job = jobRequirementMapper.selectById(applicationDO.getJobId());
            if (job != null) {
                response.setPositionName(job.getPositionName());
                
                // 设置公司信息
                if (job.getCompanyInfoId() != null) {
                    CompanyInfoDO company = companyInfoMapper.selectById(job.getCompanyInfoId());
                    if (company != null) {
                        response.setCompanyName(company.getCompanyName());
                    }
                }
            }
        }
        
        // 设置简历/求职者信息
        if (applicationDO.getResumeId() != null) {
            ResumeDO resume = resumeMapper.selectById(applicationDO.getResumeId());
            if (resume != null) {
                response.setApplicantName(resume.getName());
                response.setApplicantPhone(resume.getPhone());
                response.setGraduateSchool(resume.getGraduateSchool());
                response.setEducationLevel(resume.getEducationLevel());
                response.setMajor(resume.getMajor());
                response.setResumeAttachment(resume.getResumeAttachment());
            }
        }
        
        return response;
    }

    @Override
    @Transactional
    public boolean approve(Integer id, String notes) {
        return updateStatus(id, "ACCEPTED", notes);
    }

    @Override
    @Transactional
    public boolean reject(Integer id, String notes) {
        return updateStatus(id, "REJECTED", notes);
    }

    @Override
    @Transactional
    public boolean cancel(Integer id) {
        return updateStatus(id, "CANCELLED", null);
    }

    @Override
    @Transactional
    public boolean delete(Integer id) {
        LambdaUpdateWrapper<ApplicationDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ApplicationDO::getId, id)
                .set(ApplicationDO::getDeleted, 1)
                .set(ApplicationDO::getUpdateTime, LocalDateTime.now());
        return applicationMapper.update(null, wrapper) > 0;
    }

    /**
     * 更新状态
     */
    private boolean updateStatus(Integer id, String status, String notes) {
        ApplicationDO applicationDO = applicationMapper.selectById(id);
        if (applicationDO == null || applicationDO.getDeleted() == 1) {
            return false;
        }
        
        LambdaUpdateWrapper<ApplicationDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ApplicationDO::getId, id)
                .set(ApplicationDO::getStatus, status)
                .set(ApplicationDO::getReviewTime, LocalDateTime.now())
                .set(ApplicationDO::getUpdateTime, LocalDateTime.now());
        
        if (notes != null && !notes.isEmpty()) {
            wrapper.set(ApplicationDO::getNotes, notes);
        }
        
        return applicationMapper.update(null, wrapper) > 0;
    }

    /**
     * 转换为响应对象
     */
    private ApplicationResponse convertToResponse(ApplicationDO applicationDO) {
        ApplicationResponse response = new ApplicationResponse();
        response.setId(applicationDO.getId());
        response.setUserId(applicationDO.getUserId());
        response.setJobId(applicationDO.getJobId());
        response.setResumeId(applicationDO.getResumeId());
        response.setStatus(applicationDO.getStatus());
        response.setApplyTime(applicationDO.getApplyTime());
        response.setReviewTime(applicationDO.getReviewTime());
        response.setInterviewTime(applicationDO.getInterviewTime());
        response.setNotes(applicationDO.getNotes());
        response.setCreateTime(applicationDO.getCreateTime());
        response.setUpdateTime(applicationDO.getUpdateTime());
        return response;
    }
}