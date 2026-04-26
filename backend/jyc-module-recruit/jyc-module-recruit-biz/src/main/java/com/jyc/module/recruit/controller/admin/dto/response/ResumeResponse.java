package com.jyc.module.recruit.controller.admin.dto.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty("birthDate")
    @JsonAlias("birth_date")
    private LocalDate birthDate;

    @Schema(description = "应聘职位", example = "Java开发工程师")
    @JsonProperty("appliedPosition")
    @JsonAlias("applied_position")
    private String appliedPosition;

    @Schema(description = "毕业院校", example = "清华大学")
    @JsonProperty("graduateSchool")
    @JsonAlias("graduate_school")
    private String graduateSchool;

    @Schema(description = "毕业时间", example = "2015-06-01")
    @JsonProperty("graduationDate")
    @JsonAlias("graduation_date")
    private LocalDate graduationDate;

    @Schema(description = "学历", example = "本科")
    @JsonProperty("educationLevel")
    @JsonAlias("education_level")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "简历附件路径", example = "/resumes/张三_简历.pdf")
    @JsonProperty("resumeAttachment")
    @JsonAlias("resume_attachment")
    private String resumeAttachment;

    @Schema(description = "手机号码", example = "13800138000")
    private String phone;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "邀请人ID", example = "1")
    @JsonProperty("inviterId")
    @JsonAlias("inviter_id")
    private Integer inviterId;

    @Schema(description = "工作经验", example = "5年Java开发经验")
    @JsonProperty("workExperience")
    @JsonAlias("work_experience")
    private String workExperience;

    @Schema(description = "教育背景", example = "清华大学计算机科学与技术专业")
    private String education;

    @Schema(description = "项目经历", example = "参与多个大型分布式系统开发")
    @JsonProperty("projectExperience")
    @JsonAlias("project_experience")
    private String projectExperience;

    @Schema(description = "科研成果", example = "发表论文3篇")
    @JsonProperty("researchAchievements")
    @JsonAlias("research_achievements")
    private String researchAchievements;

    @Schema(description = "荣誉与奖励", example = "优秀员工奖")
    private String certifications;

    @Schema(description = "专业技能", example = "Java, Spring, MySQL, Redis")
    private String skills;

    @Schema(description = "创建人", example = "admin")
    private String creator;

    @Schema(description = "创建时间", example = "2023-01-01 10:00:00")
    @JsonProperty("createTime")
    @JsonAlias("create_time")
    private LocalDateTime createTime;

    @Schema(description = "更新人", example = "admin")
    private String updater;

    @Schema(description = "更新时间", example = "2023-01-01 10:00:00")
    @JsonProperty("updateTime")
    @JsonAlias("update_time")
    private LocalDateTime updateTime;

    @Schema(description = "租户ID", example = "1")
    @JsonProperty("tenantId")
    @JsonAlias("tenant_id")
    private Integer tenantId;

    @Schema(description = "是否已有英文版本")
    @JsonProperty("hasEnglish")
    private Boolean hasEnglish;
}
