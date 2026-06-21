package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 进货明细 Response VO")
@Data
public class ShopPurchaseOrderItemRespVO {

    @Schema(description = "明细编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "进货单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long orderId;

    @Schema(description = "商品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long productId;

    @Schema(description = "商品名称快照", requiredMode = Schema.RequiredMode.REQUIRED, example = "矿泉水")
    private String productNameSnapshot;

    @Schema(description = "商品图片快照")
    private String productImageSnapshot;

    @Schema(description = "进价", requiredMode = Schema.RequiredMode.REQUIRED, example = "2.50")
    private BigDecimal purchasePrice;

    @Schema(description = "进货数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    private Integer count;

    @Schema(description = "明细金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "250.00")
    private BigDecimal totalAmount;

}
