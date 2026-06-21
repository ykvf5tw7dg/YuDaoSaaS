package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 进货还款 Response VO")
@Data
public class ShopPurchasePaymentRespVO {

    @Schema(description = "还款记录编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "进货单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long purchaseOrderId;

    @Schema(description = "供应商编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long supplierId;

    @Schema(description = "还款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
    private BigDecimal amount;

    @Schema(description = "还款时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime paymentTime;

    @Schema(description = "还款方式：10 微信，20 支付宝，30 银行卡")
    private Integer paymentMethod;

    @Schema(description = "操作人编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long operatorId;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
