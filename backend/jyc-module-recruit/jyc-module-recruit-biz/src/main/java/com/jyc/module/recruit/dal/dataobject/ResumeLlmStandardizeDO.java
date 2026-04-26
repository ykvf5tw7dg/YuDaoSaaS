package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 简历LLM标准化分析结果 DO
 * 对应数据库表 recruit_resume_llm_standardize
 */
@Data
@TableName("recruit_resume_llm_standardize")
public class ResumeLlmStandardizeDO {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 关联的简历ID
     */
    private Integer resumeId;

    /**
     * LLM分析结果JSON数据
     */
    private String analysisData;

    /**
     * 分析版本
     */
    private String analysisVersion;

    /**
     * 分析时间
     */
    private LocalDateTime analysisTimestamp;

    @TableField(fill = FieldFill.INSERT)
    private String creator;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.UPDATE)
    private String updater;

    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    private Integer deleted;

    private Integer tenantId;
}
