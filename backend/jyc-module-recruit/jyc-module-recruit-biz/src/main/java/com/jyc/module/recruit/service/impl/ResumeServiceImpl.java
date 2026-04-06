package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.exception.ServiceException;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.client.ReactiveAssistantClient;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.dto.OperationResultDTO;
import com.jyc.module.recruit.service.ResumeService;

import static com.jyc.module.recruit.enums.RecruitErrorCodeConstants.*;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 简历 Service 实现
 */
@Service
@RequiredArgsConstructor
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, ResumeDO> implements ResumeService {
    
    private final ReactiveAssistantClient reactiveAssistantClient;
    private final ResumeMapper resumeMapper;
    
    @Override
    public List<ResumeDO> getAllResumes() {
        return this.lambdaQuery()
                .eq(ResumeDO::getDeleted, 0)
                .orderByDesc(ResumeDO::getCreateTime)
                .list();
    }
    
    @Override
    public PageResult<ResumeDO> getResumesPaginated(ResumePageRequest request) {
        Page<ResumeDO> pageParam = new Page<>(request.getPageNo(), request.getPageSize());
        LambdaQueryWrapper<ResumeDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ResumeDO::getDeleted, 0);
        
        // 添加查询条件
        if (request.getName() != null) {
            wrapper.like(ResumeDO::getName, request.getName());
        }
        if (request.getAppliedPosition() != null) {
            wrapper.like(ResumeDO::getAppliedPosition, request.getAppliedPosition());
        }
        if (request.getGraduateSchool() != null) {
            wrapper.like(ResumeDO::getGraduateSchool, request.getGraduateSchool());
        }
        if (request.getEducationLevel() != null) {
            wrapper.eq(ResumeDO::getEducationLevel, request.getEducationLevel());
        }
        if (request.getMajor() != null) {
            wrapper.like(ResumeDO::getMajor, request.getMajor());
        }
        
        wrapper.orderByDesc(ResumeDO::getCreateTime);
        IPage<ResumeDO> resumePage = this.page(pageParam, wrapper);
        
        return new PageResult<>(resumePage.getRecords(), resumePage.getTotal());
    }
    
    @Override
    public ResumeDO getResumeById(Integer resumeId) {
        return this.lambdaQuery()
                .eq(ResumeDO::getId, resumeId)
                .eq(ResumeDO::getDeleted, 0)
                .one();
    }

    @Override
    @Transactional
    public ResumeDO updateResume(Integer resumeId, ResumeUpdateRequest request) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new ServiceException(RESUME_NOT_FOUND);
        }
        
        ResumeConverter.INSTANCE.update(request, resume);
        
        this.updateById(resume);
        return resume;
    }
    
    @Override
    @Transactional
    public OperationResultDTO deleteResume(Integer resumeId) {
        // 1. 检查简历是否存在
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            return OperationResultDTO.failure(RESUME_NOT_FOUND, "简历不存在");
        }
        
        // 2. 执行软删除（使用 Mapper 的精准更新方法）
        int rows = resumeMapper.softDeleteById(resumeId);
        if (rows == 0) {
            return OperationResultDTO.failure(RESUME_NOT_FOUND, "简历不存在或已被删除");
        }
        
        return OperationResultDTO.success("删除成功");
    }
    
    @Override
    public List<ResumeDO> getResumesByRecruitUserIds(List<Integer> recruitUserIds) {
        if (recruitUserIds == null || recruitUserIds.isEmpty()) {
            return new java.util.ArrayList<>();
        }
        
        return this.lambdaQuery()
                .in(ResumeDO::getRecruitUserId, recruitUserIds)
                .eq(ResumeDO::getDeleted, 0)
                .orderByDesc(ResumeDO::getCreateTime)
                .list();
    }
}
