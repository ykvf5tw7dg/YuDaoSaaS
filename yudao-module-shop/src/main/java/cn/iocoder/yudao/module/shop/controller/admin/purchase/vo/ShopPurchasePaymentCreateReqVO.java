package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 进货还款新增 Request VO")
@Data
public class ShopPurchasePaymentCreateReqVO {

    @Schema(description = "进货单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "进货单编号不能为空")
    private Long purchaseOrderId;

    @Schema(description = "还款金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
    @NotNull(message = "还款金额不能为空")
    @DecimalMin(value = "0.01", message = "还款金额必须大于 0")
    private BigDecimal amount;

    @Schema(description = "还款时间，为空时使用当前时间")
    private LocalDateTime paymentTime;

    @Schema(description = "还款方式：10 微信，20 支付宝，30 银行卡", example = "10")
    private Integer paymentMethod;

    @Schema(description = "备注", example = "现金还款")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

}
