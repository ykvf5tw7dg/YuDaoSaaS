package cn.iocoder.yudao.module.shop.controller.admin.sale.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 出售订单 Response VO")
@Data
public class ShopSaleOrderRespVO {

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "订单号", requiredMode = Schema.RequiredMode.REQUIRED, example = "XS202606081200000001")
    private String no;

    @Schema(description = "会员编号", example = "1")
    private Long memberId;

    @Schema(description = "会员姓名快照", example = "张三")
    private String memberNameSnapshot;

    @Schema(description = "会员手机号快照", example = "15601691300")
    private String memberMobileSnapshot;

    @Schema(description = "订单状态：10 正常，20 已取消", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer status;

    @Schema(description = "商品原价合计", requiredMode = Schema.RequiredMode.REQUIRED, example = "10.00")
    private BigDecimal totalAmount;

    @Schema(description = "实付金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "9.00")
    private BigDecimal paidAmount;

    @Schema(description = "实付合计二次调整金额，正数表示优惠，负数表示加价", requiredMode = Schema.RequiredMode.REQUIRED, example = "2.00")
    private BigDecimal paidAdjustmentAmount;

    @Schema(description = "实付合计二次调整原因", example = "老客户优惠")
    private String paidAdjustmentReason;

    @Schema(description = "本单赠送积分", requiredMode = Schema.RequiredMode.REQUIRED, example = "9")
    private Integer givePoint;

    @Schema(description = "积分规则快照 JSON")
    private String pointRuleSnapshot;

    @Schema(description = "下单时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime orderTime;

    @Schema(description = "取消时间")
    private LocalDateTime cancelTime;

    @Schema(description = "取消原因")
    private String cancelReason;

    @Schema(description = "操作人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long operatorId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "订单明细")
    private List<ShopSaleOrderItemRespVO> items;

}
