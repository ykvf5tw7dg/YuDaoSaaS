package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeParseRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeParseResponse;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 简历 Service 实现
 */
@Service
@RequiredArgsConstructor
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, ResumeDO> implements ResumeService {
    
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
    public ResumeDO createResume(ResumeCreateRequest request) {
        ResumeDO resume = ResumeConverter.INSTANCE.convert(request);
        this.save(resume);
        return resume;
    }
    
    @Override
    @Transactional
    public ResumeDO updateResume(Integer resumeId, ResumeUpdateRequest request) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new RuntimeException("简历不存在");
        }
        
        // 使用MapStruct更新字段
        ResumeConverter.INSTANCE.update(request, resume);
        
        this.updateById(resume);
        return resume;
    }
    
    @Override
    @Transactional
    public boolean deleteResume(Integer resumeId) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            return false;
        }
        
        resume.setDeleted(1);
        resume.setUpdater("system");
        resume.setUpdateTime(LocalDateTime.now());
        return this.updateById(resume);
    }
    
    @Override
    public ResumeAnalysisDO getResumeLLMStandardize(Integer resumeId) {
        // 这里应该查询简历分析表，暂时返回null
        return null;
    }
    
    @Override
    public ResumeParseResponse parseResumeFile(ResumeParseRequest request) {
        // 这里应该实现简历文件解析逻辑，暂时返回模拟数据
        ResumeParseResponse response = new ResumeParseResponse();
        response.setName("模拟姓名");
        response.setGender("男");
        response.setAppliedPosition("Java开发工程师");
        response.setGraduateSchool("模拟大学");
        response.setEducationLevel("本科");
        response.setMajor("计算机科学与技术");
        response.setPhone("13800138000");
        response.setEmail("test@example.com");
        response.setWorkExperience("3年Java开发经验");
        response.setSkills("Java, Spring, MySQL");
        response.setResumeAttachment("");
        response.setCreator("system");
        response.setTenantId(1);
        
        return response;
    }
}
