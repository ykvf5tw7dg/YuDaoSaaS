package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 简历 DO
 * 对应数据库表 recruit_resume
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recruit_resume")
public class ResumeDO {

    @TableId(type = IdType.AUTO)
    private Integer id;
    
    /**
     * 姓名
     */
    private String name;
    
    /**
     * 性别
     */
    private String gender;
    
    /**
     * 出生日期
     */
    private LocalDate birthDate;
    
    /**
     * 应聘职位
     */
    private String appliedPosition;
    
    /**
     * 毕业院校
     */
    private String graduateSchool;
    
    /**
     * 毕业时间
     */
    private LocalDate graduationDate;
    
    /**
     * 学历
     */
    private String educationLevel;
    
    /**
     * 专业
     */
    private String major;
    
    /**
     * 简历附件
     */
    private String resumeAttachment;
    
    /**
     * 手机号码
     */
    private String phone;
    
    /**
     * 邮箱
     */
    private String email;
    
    /**
     * 邀请人ID
     */
    private Integer inviterId;
    
    /**
     * 工作经验
     */
    private String workExperience;
    
    /**
     * 教育背景
     */
    private String education;
    
    /**
     * 项目经历
     */
    private String projectExperience;
    
    /**
     * 科研成果
     */
    private String researchAchievements;
    
    /**
     * 荣誉与奖励
     */
    private String certifications;
    
    /**
     * 专业技能
     */
    private String skills;

    /**
     * 关联的求职者ID
     */
    private Integer recruitUserId;
    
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
