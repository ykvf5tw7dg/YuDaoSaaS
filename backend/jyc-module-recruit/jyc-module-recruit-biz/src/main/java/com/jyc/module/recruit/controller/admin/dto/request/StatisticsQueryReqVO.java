package com.jyc.module.recruit.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 统计查询请求
 */
@Data
@Schema(description = "统计查询请求")
public class StatisticsQueryReqVO {

    @Schema(description = "开始日期 yyyy-MM-dd", example = "2026-01-01")
    private String startDate;

    @Schema(description = "结束日期 yyyy-MM-dd", example = "2026-12-31")
    private String endDate;

    @Schema(description = "公司ID筛选", example = "1")
    private Integer companyId;
}
