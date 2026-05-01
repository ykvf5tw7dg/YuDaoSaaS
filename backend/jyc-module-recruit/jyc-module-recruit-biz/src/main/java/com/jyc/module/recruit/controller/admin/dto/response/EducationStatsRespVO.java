package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 学历分布统计响应
 */
@Data
@Schema(description = "学历分布统计响应")
public class EducationStatsRespVO implements PercentageStats {

    @Schema(description = "学历")
    private String educationLevel;

    @Schema(description = "数量")
    private Long count;

    @Schema(description = "占比(%)")
    private Double percentage;
}
