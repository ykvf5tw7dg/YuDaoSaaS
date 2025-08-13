package cn.iocoder.yudao.module.business.controller.admin.order.vo;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class OrderSumRespVO {

    @Schema(description = "总支付价")
    private BigDecimal totalPayPrice;

    @Schema(description = "总结算价")
    private BigDecimal totalSettlementPrice;
    
}
