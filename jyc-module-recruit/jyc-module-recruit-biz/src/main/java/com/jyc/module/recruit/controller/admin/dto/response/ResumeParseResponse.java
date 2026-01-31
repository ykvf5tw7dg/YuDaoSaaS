package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 简历解析响应 DTO
 */
@Data
@Schema(description = "简历解析响应")
public class ResumeParseResponse {

    @Schema(description = "姓名", example = "张三")
    private String name;

    @Schema(description = "性别", example = "男")
    private String gender;

    @Schema(description = "应聘职位", example = "Java开发工程师")
    private String appliedPosition;

    @Schema(description = "毕业院校", example = "清华大学")
    private String graduateSchool;

    @Schema(description = "学历", example = "本科")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "手机号码", example = "13800138000")
    private String phone;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "工作经验", example = "5年Java开发经验")
    private String workExperience;

    @Schema(description = "专业技能", example = "Java, Spring, MySQL, Redis")
    private String skills;

    @Schema(description = "简历附件路径", example = "")
    private String resumeAttachment;

    @Schema(description = "创建人", example = "system")
    private String creator;

    @Schema(description = "租户ID", example = "1")
    private Integer tenantId;
}
