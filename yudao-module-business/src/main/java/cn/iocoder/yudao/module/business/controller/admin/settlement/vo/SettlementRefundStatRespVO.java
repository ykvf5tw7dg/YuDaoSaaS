package cn.iocoder.yudao.module.business.controller.admin.settlement.vo;

import java.math.BigDecimal;
import java.util.List;

import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.OrderItemRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class SettlementRefundStatRespVO {

    @Schema(description = "退款总金额")
    private BigDecimal totalRefundPrice;

    @Schema(description = "退款订单条目列表")
    private List<OrderItemRespVO> orderItems;
}
