package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - MES 质量趋势 Response VO")
@Data
public class MesReportQualityTrendRespVO {

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2026-07-01")
    private String date;

    @Schema(description = "一次合格率（%）", requiredMode = Schema.RequiredMode.REQUIRED, example = "96.5")
    private BigDecimal firstPassRate;

    @Schema(description = "不良品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "34")
    private BigDecimal defectQuantity;

    @Schema(description = "总产量", requiredMode = Schema.RequiredMode.REQUIRED, example = "1000")
    private BigDecimal totalQuantity;

}
