package com.jyc.module.recruit.convert;

import com.jyc.module.recruit.controller.admin.dto.request.ResumeCreateRequest;
import com.jyc.module.recruit.controller.admin.dto.request.ResumeUpdateRequest;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeAnalyzeResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeParseResponse;
import com.jyc.module.recruit.controller.admin.dto.response.ResumeResponse;
import com.jyc.module.recruit.dal.dataobject.ResumeAnalysisDO;
import com.jyc.module.recruit.dal.dataobject.ResumeDO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;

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
     * 注意：analysisData字段设置为整个ResumeAnalysisDO对象
     */
    default ResumeAnalyzeResponse convert(ResumeAnalysisDO analysis) {
        if (analysis == null) {
            return null;
        }
        
        ResumeAnalyzeResponse response = new ResumeAnalyzeResponse();
        response.setId(analysis.getResumeId());
        response.setResumeId(analysis.getResumeId());
        response.setAnalysisData(analysis);
        response.setAnalysisVersion("2.0");
        response.setAnalysisTimestamp(LocalDateTime.now());
        response.setCreateTime(LocalDateTime.now());
        response.setUpdateTime(LocalDateTime.now());
        return response;
    }
}
