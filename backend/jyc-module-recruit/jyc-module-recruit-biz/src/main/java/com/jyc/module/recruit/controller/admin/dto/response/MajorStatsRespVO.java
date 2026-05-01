package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 专业分布统计响应
 */
@Data
@Schema(description = "专业分布统计响应")
public class MajorStatsRespVO implements PercentageStats {

    @Schema(description = "专业")
    private String major;

    @Schema(description = "数量")
    private Long count;

    @Schema(description = "占比(%)")
    private Double percentage;
}
