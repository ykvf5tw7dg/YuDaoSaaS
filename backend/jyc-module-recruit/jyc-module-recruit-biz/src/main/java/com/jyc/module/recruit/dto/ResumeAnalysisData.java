package com.jyc.module.recruit.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

/**
 * 简历分析数据（新的Python服务返回结构）
 */
@Data
public class ResumeAnalysisData {

    /**
     * 元数据
     */
    @JsonProperty("_metadata")
    private Metadata metadata;

    /**
     * 人才画像
     */
    @JsonProperty("人才画像")
    private Map<String, Object> talentPortrait;

    /**
     * 匹配度分析
     */
    @JsonProperty("匹配度分析")
    private Map<String, Object> matchingAnalysis;

    /**
     * 发展建议
     */
    @JsonProperty("发展建议")
    private Map<String, Object> developmentSuggestions;

    /**
     * 基本信息摘要
     */
    @JsonProperty("基本信息摘要")
    private Map<String, Object> basicInfoSummary;

    /**
     * 教育背景
     */
    @JsonProperty("教育背景")
    private Map<String, Object> educationBackground;

    /**
     * 经验分析
     */
    @JsonProperty("经验分析")
    private Map<String, Object> experienceAnalysis;

    /**
     * 职业分析
     */
    @JsonProperty("职业分析")
    private Map<String, Object> careerAnalysis;

    /**
     * 能力评估
     */
    @JsonProperty("能力评估")
    private Map<String, Object> abilityAssessment;

    @Data
    public static class Metadata {
        @JsonProperty("analysis_timestamp")
        private String analysisTimestamp;

        @JsonProperty("analysis_version")
        private String analysisVersion;

        @JsonProperty("data_source")
        private String dataSource;
    }
}
