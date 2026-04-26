package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jyc.module.recruit.controller.admin.dto.request.ApplicationCreateRequest;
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

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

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
        return applicationMapper.selectByIdWithDetails(id);
    }

    @Override
    public java.util.List<Integer> getRecommendedJobIds(Integer resumeId) {
        return applicationMapper.selectJobIdsByResumeId(resumeId);
    }

    @Override
    @Transactional
    public Integer createApplication(ApplicationCreateRequest request) {
        // 1. 验证简历是否存在
        ResumeDO resume = resumeMapper.selectById(request.getResumeId());
        if (resume == null) {
            throw exception(RESUME_NOT_FOUND);
        }

        // 2. 验证职位是否存在
        JobRequirementDO job = jobRequirementMapper.selectById(request.getJobId());
        if (job == null) {
            throw exception(JOB_REQUIREMENT_NOT_FOUND);
        }

        // 3. 检查是否重复推荐
        LambdaQueryWrapper<ApplicationDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ApplicationDO::getResumeId, request.getResumeId())
                .eq(ApplicationDO::getJobId, request.getJobId())
                .eq(ApplicationDO::getDeleted, 0);
        Long count = applicationMapper.selectCount(wrapper);
        if (count > 0) {
            throw exception(APPLICATION_DUPLICATE);
        }

        // 4. 创建申请记录
        ApplicationDO application = new ApplicationDO();
        application.setResumeId(request.getResumeId());
        application.setJobId(request.getJobId());
        application.setStatus("PENDING");
        application.setApplyTime(LocalDateTime.now());
        applicationMapper.insert(application);

        log.info("创建招聘申请: resumeId={}, jobId={}, applicationId={}",
                request.getResumeId(), request.getJobId(), application.getId());
        return application.getId();
    }

    @Override
    @Transactional
    public boolean approve(Integer id, String notes) {
        boolean result = updateStatus(id, "ACCEPTED", notes);
        if (result) {
            log.info("申请审批通过: applicationId={}, notes={}", id, notes);
        }
        return result;
    }

    @Override
    @Transactional
    public boolean reject(Integer id, String notes) {
        boolean result = updateStatus(id, "REJECTED", notes);
        if (result) {
            log.info("申请审批拒绝: applicationId={}, notes={}", id, notes);
        }
        return result;
    }

    @Override
    @Transactional
    public boolean cancel(Integer id) {
        boolean result = updateStatus(id, "CANCELLED", null);
        if (result) {
            log.info("申请取消: applicationId={}", id);
        }
        return result;
    }

    @Override
    @Transactional
    public boolean delete(Integer id) {
        LambdaUpdateWrapper<ApplicationDO> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(ApplicationDO::getId, id)
                .set(ApplicationDO::getDeleted, 1)
                .set(ApplicationDO::getUpdateTime, LocalDateTime.now());
        boolean result = applicationMapper.update(null, wrapper) > 0;
        if (result) {
            log.warn("申请删除: applicationId={}", id);
        }
        return result;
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