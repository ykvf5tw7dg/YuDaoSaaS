package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 职位要求 DO
 * 对应数据库表 recruit_job_requirement
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_job_requirement")
public class JobRequirementDO {

    /**
     * 职位要求ID
     */
    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /**
     * 职位名称
     */
    private String positionName;
    
    /**
     * 招聘人数
     */
    private String headcount;
    
    /**
     * 薪资范围（兼容展示用，格式如 "10-15K·13薪"）
     */
    private String salaryRange;

    /**
     * 最低薪资（单位：K/月）
     */
    private Integer salaryMin;

    /**
     * 最高薪资（单位：K/月）
     */
    private Integer salaryMax;

    /**
     * 年薪月数（默认12薪）
     */
    private Integer salaryMonths;

    /**
     * 优先级
     */
    private String priority;
    
    /**
     * 职位描述
     */
    private String jobDescription;
    
    /**
     * 职位类型
     */
    private String positionType;
    
    /**
     * 公司信息ID
     */
    private Integer companyInfoId;

    /**
     * 隐藏公司名称：true-隐藏，false-显示
     */
    private Boolean hideCompanyName;

    /**
     * 工作年限
     */
    private String workExperience;
    
    /**
     * 学历要求
     */
    private String educationRequirement;
    
    /**
     * 专业要求
     */
    private String majorRequirement;
    
    /**
     * 任职要求
     */
    private String jobRequirements;
    
    /**
     * 岗位职责
     */
    private String jobResponsibilities;
    
    /**
     * 其他要求
     */
    private String otherRequirements;
    
    /**
     * 职位亮点
     */
    private String jobHighlights;
    
    /**
     * 上班时间
     */
    private String workTime;
    
    /**
     * 工作地点
     */
    private String workLocation;
    
    /**
     * 纬度
     */
    private BigDecimal latitude;
    
    /**
     * 经度
     */
    private BigDecimal longitude;

    /**
     * 发布状态：0-未发布，1-已发布
     */
    private Integer publishStatus;
    
    /**
     * 发布日期
     */
    private LocalDateTime publishDate;
    
    /**
     * WordPress文章ID
     */
    private Integer wordpressPostId;
    
    /**
     * WordPress文章URL
     */
    private String wordpressPostUrl;
    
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
