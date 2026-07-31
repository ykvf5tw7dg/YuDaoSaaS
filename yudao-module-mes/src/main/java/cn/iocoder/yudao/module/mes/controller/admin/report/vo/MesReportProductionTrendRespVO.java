package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - MES 生产趋势 Response VO")
@Data
public class MesReportProductionTrendRespVO {

    @Schema(description = "日期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2026-07-01")
    private String date;

    @Schema(description = "产量", requiredMode = Schema.RequiredMode.REQUIRED, example = "1234")
    private BigDecimal quantity;

    @Schema(description = "合格品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "1200")
    private BigDecimal qualifiedQuantity;

    @Schema(description = "不良品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "34")
    private BigDecimal unqualifiedQuantity;

}
