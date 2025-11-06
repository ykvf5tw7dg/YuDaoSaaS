package cn.iocoder.yudao.module.business.controller.admin.settlement.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.OrderItemRespVO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonFormat;


@Data
public class SettlementRefundStatRespVO {

    @Schema(description = "店铺id")
    private Long shopId;

    @Schema(description = "店铺名称")
    private String shopName;

    @Schema(description = "统计时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime statTime;

    @Schema(description = "退款总金额")
    private BigDecimal totalRefundPrice;

    @Schema(description = "退款订单条目列表")
    private List<OrderItemRespVO> orderItems;
}
