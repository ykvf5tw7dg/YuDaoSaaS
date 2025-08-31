package cn.iocoder.yudao.module.business.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 订单新增/修改 Request VO")
@Data
public class OrderSaveReqVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19159")
    private Long id;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1923")
    @NotEmpty(message = "用户id不能为空")
    private String buyerOpenId;

    @Schema(description = "店铺ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18283")
    @NotEmpty(message = "店铺ID不能为空")
    private String platformId;

    @Schema(description = "小红书订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12507")
    @NotEmpty(message = "小红书订单ID不能为空")
    private String tid;

    @Schema(description = "订单状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotEmpty(message = "订单状态不能为空")
    private String status;

    @Schema(description = "状态描述")
    private String statusDesc;

    @Schema(description = "支付时间")
    private LocalDateTime payTime;

    @Schema(description = "支付金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "支付金额不能为空")
    private BigDecimal payment;

    @Schema(description = "销售价格", example = "32600")
    private BigDecimal sellerPrice;

    @Schema(description = "总价", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "总价不能为空")
    private BigDecimal totalFee;

    @Schema(description = "优惠金额")
    private Long totalPromotionAmount;

    @Schema(description = "运单信息")
    private String logisticsInfoList;

    @Schema(description = "收货人城市")
    private String receiverCity;

    @Schema(description = "收货人区县")
    private String receiverDistrict;

    @Schema(description = "收货人省份/州")
    private String receiverState;

    @Schema(description = "创建时间")
    private LocalDateTime created;

    @Schema(description = "结束时间")
    private LocalDateTime endTime;

    @Schema(description = "系统退款状态")
    private Integer sysRefundStatus;

    @Schema(description = "系统结算状态")
    private Integer sysSettlementStatus;

    @Schema(description = "退款状态")
    private String refundStatus;    
    
    @Schema(description = "退款状态描述")
    private String refundStatusStr;

    @Schema(description = "发货时间")
    private LocalDateTime shipTime;

}