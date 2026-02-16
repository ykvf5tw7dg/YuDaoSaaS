package com.jyc.module.recruit.service.impl;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.jyc.module.recruit.client.AssistantClient;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumePageRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeParseRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.convert.ResumeConverter;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import com.jyc.module.recruit.dal.mysql.ResumeMapper;
import com.jyc.module.recruit.dto.ResumeAnalysisData;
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
    
    private final AssistantClient assistantClient;
    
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
        if (resumeId == null) {
            throw new IllegalArgumentException("简历ID不能为空");
        }
        
        try {
            // 调用AssistantClient获取分析结果
            ResumeAnalysisData analysisData = assistantClient.getResumeAnalysis(resumeId);
            
            // 转换为ResumeAnalysisDO
            ResumeAnalysisDO analysisDO = new ResumeAnalysisDO();
            analysisDO.setResumeId(resumeId);
            
            // 将整个分析数据转换为JSON字符串
            String analysisDataJson = JsonUtils.toJsonString(analysisData);
            analysisDO.setAnalysisData(analysisDataJson);
            
            // 从元数据中获取分析版本
            if (analysisData.getMetadata() != null && analysisData.getMetadata().getAnalysisVersion() != null) {
                analysisDO.setAnalysisVersion(analysisData.getMetadata().getAnalysisVersion());
            } else {
                analysisDO.setAnalysisVersion("unknown");
            }
            
            // 设置默认值
            analysisDO.setCreator("system");
            analysisDO.setDeleted(0);
            analysisDO.setTenantId(1);
            
            return analysisDO;
            
        } catch (Exception e) {
            throw new RuntimeException("获取简历LLM标准化分析结果失败: " + e.getMessage(), e);
        }
    }
    
    @Override
    public String parseResumeFile(ResumeParseRequest request) {
        if (request == null || request.getFileBytes() == null || request.getFilename() == null) {
            throw new IllegalArgumentException("简历文件请求参数不完整");
        }
        
        try {
            // 直接转发请求到Python服务，返回原始响应
            return assistantClient.parseResumeFile(
                request.getFileBytes(), 
                request.getFilename()
            );
            
        } catch (Exception e) {
            throw new RuntimeException("转发简历文件解析请求失败: " + e.getMessage(), e);
        }
    }

    @Override
    public byte[] previewResumeAttachment(Integer resumeId) {
        if (resumeId == null) {
            throw new IllegalArgumentException("简历ID不能为空");
        }
        
        try {
            // 调用AssistantClient获取简历附件PDF
            return assistantClient.previewResumeAttachment(resumeId);
        } catch (Exception e) {
            throw new RuntimeException("预览简历附件失败: " + e.getMessage(), e);
        }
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
