package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 公司维度统计响应
 */
@Data
@Schema(description = "公司维度统计响应")
public class CompanyStatsRespVO {

    @Schema(description = "公司ID")
    private Integer companyId;

    @Schema(description = "公司名称")
    private String companyName;

    @Schema(description = "职位数")
    private Long positionCount;

    @Schema(description = "申请数")
    private Long applicationCount;
}
