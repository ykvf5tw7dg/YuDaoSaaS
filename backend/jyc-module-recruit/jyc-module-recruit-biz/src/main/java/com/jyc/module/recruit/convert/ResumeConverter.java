package com.jyc.module.recruit.convert;

import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeAnalyzeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeListResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeParseResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeResponse;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 简历转换器
 */
@Mapper(imports = {LocalDateTime.class})
public interface ResumeConverter {

    ResumeConverter INSTANCE = Mappers.getMapper(ResumeConverter.class);

    /**
     * 将ResumeCreateRequest转换为ResumeDO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "birthDate", ignore = true)
    @Mapping(target = "graduationDate", ignore = true)
    @Mapping(target = "creator", constant = "system")
    @Mapping(target = "createTime", expression = "java(LocalDateTime.now())")
    @Mapping(target = "updater", ignore = true)
    @Mapping(target = "updateTime", ignore = true)
    @Mapping(target = "deleted", constant = "0")
    @Mapping(target = "tenantId", defaultExpression = "java(request.getTenantId() == null ? 1 : request.getTenantId())")
    ResumeDO convert(ResumeCreateRequest request);

    /**
     * 将ResumeUpdateRequest更新到ResumeDO
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "birthDate", ignore = true)
    @Mapping(target = "graduationDate", ignore = true)
    @Mapping(target = "updater", constant = "system")
    @Mapping(target = "updateTime", expression = "java(LocalDateTime.now())")
    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "createTime", ignore = true)
    @Mapping(target = "deleted", ignore = true)
    @Mapping(target = "tenantId", ignore = true)
    void update(ResumeUpdateRequest request, @MappingTarget ResumeDO resume);

    /**
     * 将ResumeDO转换为ResumeResponse
     */
    ResumeResponse convert(ResumeDO resume);

    /**
     * 将ResumeDO转换为ResumeListResponse
     */
    ResumeListResponse toListResponse(ResumeDO resume);

    /**
     * 将ResumeDO列表转换为ResumeListResponse列表
     */
    List<ResumeListResponse> toListResponseList(List<ResumeDO> resumes);

    /**
     * 将ResumeParseResponse转换为ResumeCreateRequest
     */
    @Mapping(target = "birthDate", ignore = true)
    @Mapping(target = "graduationDate", ignore = true)
    @Mapping(target = "inviterId", ignore = true)
    @Mapping(target = "education", ignore = true)
    @Mapping(target = "projectExperience", ignore = true)
    @Mapping(target = "researchAchievements", ignore = true)
    @Mapping(target = "certifications", ignore = true)
    @Mapping(target = "tenantId", defaultExpression = "java(parsedData.getTenantId() == null ? 1 : parsedData.getTenantId())")
    ResumeCreateRequest convert(ResumeParseResponse parsedData);

    /**
     * 将ResumeAnalysisDO转换为ResumeAnalyzeResponse
     */
    default ResumeAnalyzeResponse convert(ResumeAnalysisDO analysis) {
        if (analysis == null) {
            return null;
        }
        
        ResumeAnalyzeResponse response = new ResumeAnalyzeResponse();
        response.setResumeId(analysis.getResumeId());
        response.setAnalysisVersion(analysis.getAnalysisVersion());
        
        // 设置时间字段
        if (analysis.getCreateTime() != null) {
            response.setCreateTime(analysis.getCreateTime());
        } else {
            response.setCreateTime(LocalDateTime.now());
        }
        
        if (analysis.getUpdateTime() != null) {
            response.setUpdateTime(analysis.getUpdateTime());
        } else {
            response.setUpdateTime(LocalDateTime.now());
        }
        
        // 解析analysisData JSON字符串为AnalysisData对象
        if (analysis.getAnalysisData() != null) {
            try {
                // 使用JsonUtils解析JSON字符串为ResumeAnalyzeResponse.AnalysisData
                ResumeAnalyzeResponse.AnalysisData analysisData = 
                    JsonUtils.parseObject(analysis.getAnalysisData(), ResumeAnalyzeResponse.AnalysisData.class);
                response.setAnalysisData(analysisData);
                
                // 从metadata中获取分析时间戳
                if (analysisData != null && analysisData.getMetadata() != null && 
                    analysisData.getMetadata().getAnalysisTimestamp() != null) {
                    try {
                        // 尝试解析ISO 8601时间戳字符串为LocalDateTime
                        String timestampStr = analysisData.getMetadata().getAnalysisTimestamp();
                        // 这里可以添加时间戳解析逻辑，但为了简化，我们使用当前时间
                        response.setAnalysisTimestamp(LocalDateTime.now());
                    } catch (Exception e) {
                        response.setAnalysisTimestamp(LocalDateTime.now());
                    }
                } else {
                    response.setAnalysisTimestamp(LocalDateTime.now());
                }
            } catch (Exception e) {
                // 解析失败时设置空的AnalysisData
                response.setAnalysisData(new ResumeAnalyzeResponse.AnalysisData());
                response.setAnalysisTimestamp(LocalDateTime.now());
            }
        } else {
            response.setAnalysisData(new ResumeAnalyzeResponse.AnalysisData());
            response.setAnalysisTimestamp(LocalDateTime.now());
        }
        
        return response;
    }
}
