package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 简历响应 DTO
 */
@Data
@Schema(description = "简历响应")
public class ResumeResponse {

    @Schema(description = "简历ID", example = "1")
    private Integer id;

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "性别", example = "男")
    private String gender;

    @Schema(description = "出生日期", example = "1990-01-01")
    private LocalDate birthDate;

    @Schema(description = "应聘职位", example = "Java开发工程师")
    private String appliedPosition;

    @Schema(description = "毕业院校", example = "清华大学")
    private String graduateSchool;

    @Schema(description = "毕业时间", example = "2015-06-01")
    private LocalDate graduationDate;

    @Schema(description = "学历", example = "本科")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "简历附件路径", example = "/resumes/张三_简历.pdf")
    private String resumeAttachment;

    @Schema(description = "手机号码", example = "13800138000")
    private String phone;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "邀请人ID", example = "1")
    private Integer inviterId;

    @Schema(description = "工作经验", example = "5年Java开发经验")
    private String workExperience;

    @Schema(description = "教育背景", example = "清华大学计算机科学与技术专业")
    private String education;

    @Schema(description = "项目经历", example = "参与多个大型分布式系统开发")
    private String projectExperience;

    @Schema(description = "科研成果", example = "发表论文3篇")
    private String researchAchievements;

    @Schema(description = "荣誉与奖励", example = "优秀员工奖")
    private String certifications;

    @Schema(description = "专业技能", example = "Java, Spring, MySQL, Redis")
    private String skills;

    @Schema(description = "创建人", example = "admin")
    private String creator;

    @Schema(description = "创建时间", example = "2023-01-01 10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新人", example = "admin")
    private String updater;

    @Schema(description = "更新时间", example = "2023-01-01 10:00:00")
    private LocalDateTime updateTime;

    @Schema(description = "租户ID", example = "1")
    private Integer tenantId;
}
