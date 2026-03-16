package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 招聘申请响应
 */
@Data
@Schema(description = "招聘申请响应")
public class ApplicationResponse {

    @Schema(description = "申请ID", example = "1")
    private Integer id;

    @Schema(description = "求职者ID", example = "1")
    private Integer userId;

    @Schema(description = "求职者姓名", example = "张三")
    private String applicantName;

    @Schema(description = "求职者联系方式", example = "13800138000")
    private String applicantPhone;

    @Schema(description = "职位ID", example = "1")
    private Integer jobId;

    @Schema(description = "公司名称", example = "科技有限公司")
    private String companyName;

    @Schema(description = "申请岗位名称", example = "Java开发工程师")
    private String positionName;

    @Schema(description = "简历ID", example = "1")
    private Integer resumeId;

    @Schema(description = "毕业院校", example = "北京大学")
    private String graduateSchool;

    @Schema(description = "学历", example = "本科")
    private String educationLevel;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "简历附件", example = "resume.pdf")
    private String resumeAttachment;

    @Schema(description = "申请状态：PENDING-待处理，REVIEWING-审核中，ACCEPTED-已通过，REJECTED-已拒绝，INTERVIEW-面试中，CANCELLED-已取消", example = "PENDING")
    private String status;

    @Schema(description = "申请状态描述", example = "待处理")
    private String statusDesc;

    @Schema(description = "申请时间", example = "2024-01-01 10:00:00")
    private LocalDateTime applyTime;

    @Schema(description = "审核时间", example = "2024-01-02 14:00:00")
    private LocalDateTime reviewTime;

    @Schema(description = "面试时间", example = "2024-01-03 10:00:00")
    private LocalDateTime interviewTime;

    @Schema(description = "备注", example = "已电话沟通")
    private String notes;

    @Schema(description = "创建时间", example = "2024-01-01 10:00:00")
    private LocalDateTime createTime;

    @Schema(description = "更新时间", example = "2024-01-02 14:00:00")
    private LocalDateTime updateTime;

    /**
     * 获取状态描述 - 用于 JSON 序列化
     * 使用 @javax.annotation.Nullable 注解确保 Lombok 不会覆盖此方法
     */
    @javax.annotation.Nullable
    public String getStatusDesc() {
        if (status == null) {
            return "未知";
        }
        switch (status) {
            case "PENDING":
                return "待处理";
            case "REVIEWING":
                return "审核中";
            case "ACCEPTED":
                return "已通过";
            case "REJECTED":
                return "已拒绝";
            case "INTERVIEW":
                return "面试中";
            case "CANCELLED":
                return "已取消";
            default:
                return "未知";
        }
    }
}