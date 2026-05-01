package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 统计概览响应
 */
@Data
@Schema(description = "统计概览响应")
public class StatisticsOverviewRespVO {

    @Schema(description = "简历总数")
    private Long totalResumes;

    @Schema(description = "申请总数")
    private Long totalApplications;

    @Schema(description = "在招职位数")
    private Long activeJobs;

    @Schema(description = "公司总数")
    private Long totalCompanies;

    @Schema(description = "待处理申请数")
    private Long pendingCount;

    @Schema(description = "审核中申请数")
    private Long reviewingCount;

    @Schema(description = "面试中申请数")
    private Long interviewCount;

    @Schema(description = "已通过申请数")
    private Long acceptedCount;

    @Schema(description = "已拒绝申请数")
    private Long rejectedCount;

    @Schema(description = "已取消申请数")
    private Long cancelledCount;
}
