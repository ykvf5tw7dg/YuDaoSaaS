package com.jyc.module.recruit.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 申请趋势响应
 */
@Data
@Schema(description = "申请趋势响应")
public class ApplicationTrendRespVO {

    @Schema(description = "日期 yyyy-MM-dd")
    private String date;

    @Schema(description = "当日申请数")
    private Long applicationCount;
}
