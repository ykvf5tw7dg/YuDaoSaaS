package cn.iocoder.yudao.module.shop.controller.admin.sale.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 出售订单明细 Response VO")
@Data
public class ShopSaleOrderItemRespVO {

    @Schema(description = "明细编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "订单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long orderId;

    @Schema(description = "商品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long productId;

    @Schema(description = "商品名称快照", requiredMode = Schema.RequiredMode.REQUIRED, example = "矿泉水")
    private String productNameSnapshot;

    @Schema(description = "商品图片快照")
    private String productImageSnapshot;

    @Schema(description = "分类编号快照")
    private Long categoryIdSnapshot;

    @Schema(description = "分类名称快照")
    private String categoryNameSnapshot;

    @Schema(description = "商品售价快照", requiredMode = Schema.RequiredMode.REQUIRED, example = "3.50")
    private BigDecimal salePriceSnapshot;

    @Schema(description = "实际付款单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "3.00")
    private BigDecimal actualPrice;

    @Schema(description = "购买数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private Integer count;

    @Schema(description = "明细实付金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "6.00")
    private BigDecimal totalAmount;

}
