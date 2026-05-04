package com.jyc.module.recruit.controller.admin.dto.response;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "职位申请统计响应")
public class JobApplicationStatsRespVO {

    @ExcelProperty("职位ID")
    @Schema(description = "职位ID")
    private Integer jobId;

    @ExcelProperty("职位名称")
    @Schema(description = "职位名称")
    private String positionName;

    @ExcelProperty("公司名称")
    @Schema(description = "公司名称")
    private String companyName;

    @ExcelProperty("招聘人数")
    @Schema(description = "招聘人数")
    private String headcount;

    @ExcelProperty("申请总数")
    @Schema(description = "申请总数")
    private Long applicationCount;

    @ExcelProperty("待处理")
    @Schema(description = "待处理数")
    private Long pendingCount;

    @ExcelProperty("审核中")
    @Schema(description = "审核中数")
    private Long reviewingCount;

    @ExcelProperty("面试中")
    @Schema(description = "面试中数")
    private Long interviewCount;

    @ExcelProperty("已通过")
    @Schema(description = "已通过数")
    private Long acceptedCount;

    @ExcelProperty("已拒绝")
    @Schema(description = "已拒绝数")
    private Long rejectedCount;
}
