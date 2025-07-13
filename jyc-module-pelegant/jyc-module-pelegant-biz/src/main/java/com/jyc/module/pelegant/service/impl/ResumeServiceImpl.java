package com.jyc.module.pelegant.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.pelegant.controller.admin.dto.excel.ResumeImportDTO;
import com.jyc.module.pelegant.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.pelegant.dal.dataobject.ResumeDO;
import com.jyc.module.pelegant.dal.mysql.ResumeMapper;
import com.jyc.module.pelegant.service.ResumeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@Validated
public class ResumeServiceImpl extends ServiceImpl<ResumeMapper, ResumeDO> implements ResumeService {

    @Resource
    private ResumeMapper resumeMapper;
    @Override
    public void importData(MultipartFile file) throws IOException {
        // 读取Excel数据
        List<ResumeImportDTO> list = EasyExcel.read(file.getInputStream())
                .head(ResumeImportDTO.class)
                .sheet()
                .doReadSync();

        // 校验并转换数据
        List<ResumeDO> resumes = new ArrayList<>();
        for (ResumeImportDTO dto : list) {
            // 基本校验

            // 转换为SalaryDO
            ResumeDO resume = new ResumeDO();

            resumes.add(resume);
        }

        // 批量插入
        if (!resumes.isEmpty()) {
            saveBatch(resumes);
        }
    }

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
