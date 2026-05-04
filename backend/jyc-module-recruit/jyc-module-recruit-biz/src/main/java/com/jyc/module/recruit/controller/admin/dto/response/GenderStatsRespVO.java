package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 性别分布统计响应
 */
@Data
@Schema(description = "性别分布统计响应")
public class GenderStatsRespVO implements PercentageStats {

    @Schema(description = "性别")
    private String gender;

    @Schema(description = "数量")
    private Long count;

    @Schema(description = "占比(%)")
    private Double percentage;
}
