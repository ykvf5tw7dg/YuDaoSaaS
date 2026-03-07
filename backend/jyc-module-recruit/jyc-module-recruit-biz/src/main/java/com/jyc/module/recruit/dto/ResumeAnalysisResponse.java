package com.jyc.module.recruit.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

/**
 * 简历分析响应
 */
@Data
public class ResumeAnalysisResponse {

    /**
     * 分析记录ID
     */
    private Integer id;

    /**
     * 简历ID
     */
    @JsonProperty("resume_id")
    private Integer resumeId;

    /**
     * 分析数据
     */
    @JsonProperty("analysis_data")
    private Map<String, Object> analysisData;

    /**
     * 分析版本
     */
    @JsonProperty("analysis_version")
    private String analysisVersion;

    /**
     * 分析时间戳
     */
    @JsonProperty("analysis_timestamp")
    private String analysisTimestamp;

    /**
     * 创建时间
     */
    @JsonProperty("create_time")
    private String createTime;

    /**
     * 更新时间
     */
    @JsonProperty("update_time")
    private String updateTime;
}
