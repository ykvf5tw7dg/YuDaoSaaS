package com.jyc.module.recruit.controller.admin.dto.response;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 简历列表响应 DTO（不包含敏感字段）
 */
@Data
@Schema(description = "简历列表响应")
public class ResumeListResponse {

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

    @Schema(description = "学历", example = "本科")
    @JsonProperty("educationLevel")
    @JsonAlias("education_level")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "手机号码", example = "13800138000")
    private String phone;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "简历附件路径", example = "resume/xxx.pdf")
    @JsonProperty("resumeAttachment")
    @JsonAlias("resume_attachment")
    private String resumeAttachment;

    @Schema(description = "创建时间", example = "2023-01-01 10:00:00")
    @JsonProperty("createTime")
    @JsonAlias("create_time")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2023-01-01 10:00:00")
    @JsonProperty("updateTime")
    @JsonAlias("update_time")
    private LocalDateTime updateTime;
}