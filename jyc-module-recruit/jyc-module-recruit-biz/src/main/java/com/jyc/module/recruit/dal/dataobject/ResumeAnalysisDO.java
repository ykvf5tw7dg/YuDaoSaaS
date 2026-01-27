package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 简历分析结果 DO
 * 对应数据库表 recruit_resume_analysis
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_resume_analysis")
public class ResumeAnalysisDO {

    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /**
     * 简历ID
     */
    private Integer resumeId;
    
    /**
     * 分析数据（JSON格式）
     */
    private String analysisData;
    
    /**
     * 分析版本
     */
    private String analysisVersion;
    
    /**
     * 创建人
     */
    @TableField(fill = FieldFill.INSERT)
    private String creator;
    
    /**
     * 创建时间
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    
    /**
     * 更新人
     */
    @TableField(fill = FieldFill.UPDATE)
    private String updater;
    
    /**
     * 更新时间
     */
    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;
    
    /**
     * 删除标记：0-未删除，1-已删除
     */
    @TableLogic
    private Integer deleted;
    
    /**
     * 租户ID
     */
    private Integer tenantId;
}
