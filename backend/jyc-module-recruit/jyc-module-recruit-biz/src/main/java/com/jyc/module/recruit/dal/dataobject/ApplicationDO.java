package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 招聘申请 DO
 * 对应数据库表 recruit_application
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_application")
public class ApplicationDO {

    /**
     * 申请ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /**
     * 求职者ID（关联recruit_user）
     */
    private Integer userId;
    
    /**
     * 职位ID（关联recruit_job_requirement）
     */
    private Integer jobId;
    
    /**
     * 简历ID（关联recruit_resume）
     */
    private Integer resumeId;
    
    /**
     * 申请状态：PENDING-待处理，REVIEWING-审核中，ACCEPTED-已通过，REJECTED-已拒绝，INTERVIEW-面试中，CANCELLED-已取消
     */
    private String status;
    
    /**
     * 申请时间
     */
    private LocalDateTime applyTime;
    
    /**
     * 审核时间
     */
    private LocalDateTime reviewTime;
    
    /**
     * 面试时间
     */
    private LocalDateTime interviewTime;
    
    /**
     * 备注
     */
    private String notes;
    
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