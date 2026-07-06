package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - MES OEE 统计 Response VO")
@Data
public class MesReportOeeRespVO {

    @Schema(description = "OEE 综合效率（%）", requiredMode = Schema.RequiredMode.REQUIRED, example = "85.3")
    private BigDecimal oee;

    @Schema(description = "时间开动率（%）", requiredMode = Schema.RequiredMode.REQUIRED, example = "92.0")
    private BigDecimal availability;

    @Schema(description = "性能开动率（%）", requiredMode = Schema.RequiredMode.REQUIRED, example = "93.5")
    private BigDecimal performance;

    @Schema(description = "合格品率（%）", requiredMode = Schema.RequiredMode.REQUIRED, example = "98.2")
    private BigDecimal quality;

}
