package cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 办公用品库存统计 Response VO")
@Data
public class OfficeSupplyStockStatsRespVO {

    @Schema(description = "物品种类总数", requiredMode = Schema.RequiredMode.REQUIRED, example = "50")
    private Long totalCount;

    @Schema(description = "库存总价值", requiredMode = Schema.RequiredMode.REQUIRED, example = "125000.00")
    private BigDecimal totalValue;

    @Schema(description = "低于最低库存预警的物品数", requiredMode = Schema.RequiredMode.REQUIRED, example = "3")
    private Long lowStockCount;

}
