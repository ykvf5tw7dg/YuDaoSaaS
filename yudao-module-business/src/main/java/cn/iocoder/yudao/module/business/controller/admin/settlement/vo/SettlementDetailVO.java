package cn.iocoder.yudao.module.business.controller.admin.settlement.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SettlementDetailVO {

    @Schema(description = "结算单id")
    private Long id;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "结算时间")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime settlementTime;

    @Schema(description = "支付时间")
    private LocalDateTime payTime;

    @Schema(description = "总支付金额")
    private BigDecimal totalPayPrice;

    @Schema(description = "总结算价格")
    private BigDecimal totalSettlementPrice;

    @Schema(description = "总退款金额")
    private BigDecimal totalRefundAmount;

    @Schema(description = "实际结算金额，总支付金额 - 总退款金额")
    private BigDecimal realSettlementPrice;

    @Schema(description = "结算订单")
    private List<SettlementItemVO> settlementItems;

    @Data
    public static class SettlementItemVO {
        @Schema(description = "skuId")
        private String skuId;

        @Schema(description = "sku名称")
        private String skuName;

        @Schema(description = "数量")
        private Integer quantity;

        @Schema(description = "价格")
        private BigDecimal price;

        @Schema(description = "总价")
        private BigDecimal totalPrice;

        @Schema(description = "退款金额")
        private BigDecimal refundAmount;
    }
    
}
