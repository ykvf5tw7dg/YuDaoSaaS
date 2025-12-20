package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.controller.admin.dto.excel.ResumeImportDTO;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.service.ResumeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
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
            // 转换为ResumeDO
            ResumeDO resume = new ResumeDO();
            resume.setName(dto.getName());
            resume.setGender(dto.getGender());
            resume.setBirthDate(dto.getBirthDate());
            resume.setAppliedPosition(dto.getAppliedPosition());
            resume.setGraduateSchool(dto.getGraduateSchool());
            resume.setGraduationDate(dto.getGraduationDate());
            resume.setEducationLevel(dto.getEducationLevel());
            resume.setMajor(dto.getMajor());
            resume.setResumeAttachment(dto.getResumeAttachment());
            resume.setPhone(dto.getPhone());
            resume.setEmail(dto.getEmail());
            resume.setInviterId(dto.getInviterId());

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
        return resume.getId();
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
        return resumeMapper.selectById(id);
    }

    @Override
    public List<ResumeDO> getResumeList(Long userId) {
        // TODO: 需要重新设计简历与用户的关联关系
        // 目前暂时返回空列表，因为新的ResumeDO不再与userId直接关联
        return Collections.emptyList();
    }

    @Override
    public PageResult<ResumeDO> page(ResumePageRequest request) {
        return resumeMapper.selectPage(request);
    }
}
