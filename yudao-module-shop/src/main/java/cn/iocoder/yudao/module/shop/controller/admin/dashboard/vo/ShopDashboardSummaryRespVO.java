package cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "管理后台 - Shop 仪表盘汇总 Response VO")
@Data
public class ShopDashboardSummaryRespVO {

    @Schema(description = "商品数量")
    private Long productCount;

    @Schema(description = "会员数量")
    private Long memberCount;

    @Schema(description = "今日销售额")
    private BigDecimal todaySaleAmount;

    @Schema(description = "本月销售额")
    private BigDecimal monthSaleAmount;

    @Schema(description = "本季度销售额")
    private BigDecimal quarterSaleAmount;

    @Schema(description = "本季度开始日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate quarterBeginDate;

    @Schema(description = "本季度结束日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate quarterEndDate;

    @Schema(description = "本年销售额")
    private BigDecimal yearSaleAmount;

}
