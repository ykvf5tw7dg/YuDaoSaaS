package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "管理后台 - 进货单取消 Request VO")
@Data
public class ShopPurchaseOrderCancelReqVO {

    @Schema(description = "进货单编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "进货单编号不能为空")
    private Long id;

    @Schema(description = "取消原因", example = "录入错误")
    @Size(max = 500, message = "取消原因不能超过 500 个字符")
    private String cancelReason;

}
