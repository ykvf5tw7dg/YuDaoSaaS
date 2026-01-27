package com.jyc.module.recruit.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public Map<String, Object> getResumesPaginated(int page, int limit, Map<String, Object> queryParams) {
        Page<ResumeDO> pageParam = new Page<>(page, limit);
        LambdaQueryWrapper<ResumeDO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ResumeDO::getDeleted, 0);
        
        // 添加查询条件
        if (queryParams.containsKey("name")) {
            wrapper.like(ResumeDO::getName, queryParams.get("name"));
        }
        if (queryParams.containsKey("appliedPosition")) {
            wrapper.like(ResumeDO::getAppliedPosition, queryParams.get("appliedPosition"));
        }
        if (queryParams.containsKey("graduateSchool")) {
            wrapper.like(ResumeDO::getGraduateSchool, queryParams.get("graduateSchool"));
        }
        if (queryParams.containsKey("educationLevel")) {
            wrapper.eq(ResumeDO::getEducationLevel, queryParams.get("educationLevel"));
        }
        if (queryParams.containsKey("major")) {
            wrapper.like(ResumeDO::getMajor, queryParams.get("major"));
        }
        
        wrapper.orderByDesc(ResumeDO::getCreateTime);
        IPage<ResumeDO> resumePage = this.page(pageParam, wrapper);
        
        Map<String, Object> result = new HashMap<>();
        result.put("list", resumePage.getRecords());
        result.put("total_count", resumePage.getTotal());
        return result;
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
    public ResumeDO createResume(Map<String, Object> request) {
        ResumeDO resume = new ResumeDO();
        resume.setName((String) request.get("name"));
        resume.setGender((String) request.get("gender"));
        
        if (request.get("birth_date") != null) {
            // 这里需要处理日期转换，暂时简化
        }
        
        resume.setAppliedPosition((String) request.get("applied_position"));
        resume.setGraduateSchool((String) request.get("graduate_school"));
        
        if (request.get("graduation_date") != null) {
            // 这里需要处理日期转换，暂时简化
        }
        
        resume.setEducationLevel((String) request.get("education_level"));
        resume.setMajor((String) request.get("major"));
        resume.setResumeAttachment((String) request.get("resume_attachment"));
        resume.setPhone((String) request.get("phone"));
        resume.setEmail((String) request.get("email"));
        
        if (request.get("inviter_id") != null) {
            resume.setInviterId(Integer.parseInt(request.get("inviter_id").toString()));
        }
        
        resume.setWorkExperience((String) request.get("work_experience"));
        resume.setEducation((String) request.get("education"));
        resume.setProjectExperience((String) request.get("project_experience"));
        resume.setResearchAchievements((String) request.get("research_achievements"));
        resume.setCertifications((String) request.get("certifications"));
        resume.setSkills((String) request.get("skills"));
        
        resume.setCreator("system");
        resume.setCreateTime(LocalDateTime.now());
        resume.setDeleted(0);
        
        this.save(resume);
        return resume;
    }
    
    @Override
    @Transactional
    public ResumeDO updateResume(Integer resumeId, Map<String, Object> request) {
        ResumeDO resume = getResumeById(resumeId);
        if (resume == null) {
            throw new RuntimeException("简历不存在");
        }
        
        if (request.containsKey("name")) {
            resume.setName((String) request.get("name"));
        }
        if (request.containsKey("gender")) {
            resume.setGender((String) request.get("gender"));
        }
        if (request.containsKey("applied_position")) {
            resume.setAppliedPosition((String) request.get("applied_position"));
        }
        if (request.containsKey("graduate_school")) {
            resume.setGraduateSchool((String) request.get("graduate_school"));
        }
        if (request.containsKey("education_level")) {
            resume.setEducationLevel((String) request.get("education_level"));
        }
        if (request.containsKey("major")) {
            resume.setMajor((String) request.get("major"));
        }
        if (request.containsKey("resume_attachment")) {
            resume.setResumeAttachment((String) request.get("resume_attachment"));
        }
        if (request.containsKey("phone")) {
            resume.setPhone((String) request.get("phone"));
        }
        if (request.containsKey("email")) {
            resume.setEmail((String) request.get("email"));
        }
        if (request.containsKey("inviter_id")) {
            resume.setInviterId(Integer.parseInt(request.get("inviter_id").toString()));
        }
        if (request.containsKey("work_experience")) {
            resume.setWorkExperience((String) request.get("work_experience"));
        }
        if (request.containsKey("education")) {
            resume.setEducation((String) request.get("education"));
        }
        if (request.containsKey("project_experience")) {
            resume.setProjectExperience((String) request.get("project_experience"));
        }
        if (request.containsKey("research_achievements")) {
            resume.setResearchAchievements((String) request.get("research_achievements"));
        }
        if (request.containsKey("certifications")) {
            resume.setCertifications((String) request.get("certifications"));
        }
        if (request.containsKey("skills")) {
            resume.setSkills((String) request.get("skills"));
        }
        
        resume.setUpdater("system");
        resume.setUpdateTime(LocalDateTime.now());
        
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
    public Map<String, Object> parseResumeFile(String fileContent) {
        // 这里应该实现简历文件解析逻辑，暂时返回模拟数据
        Map<String, Object> parsedData = new HashMap<>();
        parsedData.put("name", "模拟姓名");
        parsedData.put("gender", "男");
        parsedData.put("applied_position", "Java开发工程师");
        parsedData.put("graduate_school", "模拟大学");
        parsedData.put("education_level", "本科");
        parsedData.put("major", "计算机科学与技术");
        parsedData.put("phone", "13800138000");
        parsedData.put("email", "test@example.com");
        parsedData.put("work_experience", "3年Java开发经验");
        parsedData.put("skills", "Java, Spring, MySQL");
        
        return parsedData;
    }
}
