package com.jyc.module.recruit.dal.dataobject;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 英文简历 DO
 * 对应数据库表 recruit_resume_en
 */
@Data
@TableName("recruit_resume_en")
public class ResumeEnDO {

    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 关联的中文简历ID
     */
    private Integer resumeId;

    private String name;
    private String gender;
    private LocalDate birthDate;
    private String appliedPosition;
    private String graduateSchool;
    private LocalDate graduationDate;
    private String educationLevel;
    private String major;
    private String phone;
    private String email;

    /**
     * 工作经历（英文，JSON字符串）
     */
    private String workExperience;

    /**
     * 教育背景（英文，JSON字符串）
     */
    private String education;

    /**
     * 项目经历（英文，JSON字符串）
     */
    private String projectExperience;

    /**
     * 科研成果（英文，JSON字符串）
     */
    private String researchAchievements;

    /**
     * 荣誉与奖励（英文，JSON字符串）
     */
    private String certifications;

    /**
     * 专业技能（英文，JSON字符串）
     */
    private String skills;

    @TableField(fill = FieldFill.INSERT)
    private String creator;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.UPDATE)
    private String updater;

    @TableField(fill = FieldFill.UPDATE)
    private LocalDateTime updateTime;

    @TableLogic
    private Integer deleted;

    private Integer tenantId;
}
