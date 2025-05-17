package com.jyc.module.pelegant.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.jyc.module.pelegant.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import com.jyc.module.pelegant.dal.dataobject.ResumeEducationDO;
import com.jyc.module.pelegant.dal.dataobject.ResumeExperienceDO;
import com.jyc.module.pelegant.dal.mysql.ResumeEducationMapper;
import com.jyc.module.pelegant.dal.mysql.ResumeExperienceMapper;
import com.jyc.module.pelegant.dal.mysql.ResumeMapper;
import com.jyc.module.pelegant.service.ResumeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@Service
@Validated
public class ResumeServiceImpl implements ResumeService {

    @Resource
    private ResumeMapper resumeMapper;
    
    @Resource
    private ResumeEducationMapper resumeEducationMapper;
    
    @Resource
    private ResumeExperienceMapper resumeExperienceMapper;

    @Override
    public Long createResume(ResumeDO resume) {
        // 插入简历基本信息
        resumeMapper.insert(resume);
        Long resumeId = resume.getId();
        
        // 插入教育经历
//        if (resume.getEducations() != null) {
//            for (ResumeEducationDO education : resume.getEducations()) {
//                education.setResumeId(resumeId);
//                resumeEducationMapper.insert(education);
//            }
//        }
        
        // 插入工作经历
//        if (resume.getExperiences() != null) {
//            for (ResumeExperienceDO experience : resume.getExperiences()) {
//                experience.setResumeId(resumeId);
//                resumeExperienceMapper.insert(experience);
//            }
//        }
        
        return resumeId;
    }

    @Override
    public void updateResume(ResumeDO resume) {
        resumeMapper.updateById(resume);
    }

    @Override
    public void deleteResume(Long id) {
        resumeMapper.deleteById(id);
    }

    @Override
    public ResumeDO getResume(Long id) {
        ResumeDO resume = resumeMapper.selectById(id);
//        if (resume != null) {
//             查询教育经历
//            resume.setEducations(resumeEducationMapper.selectByResumeId(id));
//             查询工作经历
//            resume.setExperiences(resumeExperienceMapper.selectByResumeId(id));
//        }
        return resume;
    }

    @Override
    public List<ResumeDO> getResumeList(Long userId) {
        return resumeMapper.selectList(null); // TODO: 添加用户ID查询条件
    }

    @Override
    public PageResult<ResumeDO> page(ResumePageRequest request) {
        return resumeMapper.selectPage(request);
    }
}
