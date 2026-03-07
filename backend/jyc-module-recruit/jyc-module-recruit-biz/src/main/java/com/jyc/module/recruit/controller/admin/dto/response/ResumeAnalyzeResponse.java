package com.jyc.module.recruit.controller.admin.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 简历分析响应 DTO
 */
@Data
@Schema(description = "简历分析响应")
public class ResumeAnalyzeResponse {

    @Schema(description = "简历ID", example = "1")
    private Integer resumeId;

    @Schema(description = "分析数据")
    private AnalysisData analysisData;

    @Schema(description = "分析版本", example = "2.0")
    private String analysisVersion;

    @Schema(description = "分析时间戳", example = "2023-01-01T10:00:00")
    private LocalDateTime analysisTimestamp;

    @Schema(description = "创建时间", example = "2023-01-01T10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2023-01-01T10:00:00")
    private LocalDateTime updateTime;

    @Data
    @Schema(description = "分析数据")
    public static class AnalysisData {
        
        @Schema(description = "元数据")
        @JsonProperty("_metadata")
        private Metadata metadata;
        
        @Schema(description = "人才画像")
        @JsonProperty("人才画像")
        private Map<String, Object> talentPortrait;
        
        @Schema(description = "匹配度分析")
        @JsonProperty("匹配度分析")
        private Map<String, Object> matchingAnalysis;
        
        @Schema(description = "发展建议")
        @JsonProperty("发展建议")
        private Map<String, Object> developmentSuggestions;
        
        @Schema(description = "基本信息摘要")
        @JsonProperty("基本信息摘要")
        private Map<String, Object> basicInfoSummary;
        
        @Schema(description = "教育背景")
        @JsonProperty("教育背景")
        private Map<String, Object> educationBackground;
        
        @Schema(description = "经验分析")
        @JsonProperty("经验分析")
        private Map<String, Object> experienceAnalysis;
        
        @Schema(description = "职业分析")
        @JsonProperty("职业分析")
        private Map<String, Object> careerAnalysis;
        
        @Schema(description = "能力评估")
        @JsonProperty("能力评估")
        private Map<String, Object> abilityAssessment;
    }
    
    @Data
    @Schema(description = "元数据")
    public static class Metadata {
        
        @Schema(description = "分析时间戳", example = "2026-01-31T16:44:31.151029")
        @JsonProperty("analysis_timestamp")
        private String analysisTimestamp;
        
        @Schema(description = "分析版本", example = "2.0")
        @JsonProperty("analysis_version")
        private String analysisVersion;
        
        @Schema(description = "数据来源", example = "resume_id")
        @JsonProperty("data_source")
        private String dataSource;
    }
}
