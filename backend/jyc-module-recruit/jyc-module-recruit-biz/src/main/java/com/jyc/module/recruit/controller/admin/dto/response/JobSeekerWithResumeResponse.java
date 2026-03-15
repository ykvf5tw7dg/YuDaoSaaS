package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 求职者带简历信息响应 DTO
 */
@Data
@Schema(description = "求职者带简历信息响应")
public class JobSeekerWithResumeResponse {

    @Schema(description = "用户ID", example = "1")
    private Integer id;

    @Schema(description = "用户名", example = "张三")
    private String username;

    @Schema(description = "手机号", example = "13800138000")
    private String phone;

    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;

    @Schema(description = "头像", example = "/avatars/default.png")
    private String avatar;

    @Schema(description = "状态：1正常，0禁用", example = "1")
    private Integer status;

    @Schema(description = "状态描述", example = "正常")
    private String statusDesc;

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

    @Schema(description = "应聘职位", example = "Java开发工程师")
    private String appliedPosition;

    @Schema(description = "毕业院校", example = "清华大学")
    private String graduateSchool;

    @Schema(description = "学历", example = "本科")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "简历ID", example = "1")
    private Integer resumeId;

    @Schema(description = "简历附件路径", example = "/resumes/张三_简历.pdf")
    private String resumeAttachment;

    /**
     * 获取显示名称（优先使用用户名，没有则使用手机号）
     */
    public String getDisplayName() {
        if (username != null && !username.trim().isEmpty()) {
            return username;
        }
        if (phone != null && !phone.trim().isEmpty()) {
            return phone;
        }
        return "用户" + id;
    }

    /**
     * 获取状态描述
     */
    public String getStatusDesc() {
        if (status == null) {
            return "未知";
        }
        return status == 1 ? "正常" : "禁用";
    }
}
