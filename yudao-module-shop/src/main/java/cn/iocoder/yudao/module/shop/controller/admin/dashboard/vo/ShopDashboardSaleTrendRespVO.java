package cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - Shop 仪表盘销售趋势 Response VO")
@Data
public class ShopDashboardSaleTrendRespVO {

    @Schema(description = "统计周期。月视图为 yyyy-MM-dd，年视图为 yyyy-MM", requiredMode = Schema.RequiredMode.REQUIRED)
    private String date;

    @Schema(description = "销售额", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
    private BigDecimal saleAmount;

    @Schema(description = "订单数", requiredMode = Schema.RequiredMode.REQUIRED, example = "3")
    private Long orderCount;

}
