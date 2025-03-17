package cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 销售退货项二维码新增/修改 Request VO")
@Data
public class ErpPurchaseReturnItemsQrSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28073")
    private Long id;

    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "二维码不能为空")
    private String qr;

    @Schema(description = "采购退货编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "5765")
    @NotNull(message = "采购退货编号不能为空")
    private Long returnId;

    @Schema(description = "采购订单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26928")
    @NotNull(message = "采购订单项编号不能为空")
    private Long orderItemId;

    @Schema(description = "采购退货单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "5977")
    @NotNull(message = "采购退货单项编号不能为空")
    private Long orderReturnItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7684")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;
    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19842")
    @NotNull(message = "货位编号不能为空")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24422")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "产品单位id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20229")
    @NotNull(message = "产品单位id不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "20023")
    @NotNull(message = "产品单价不能为空")
    private BigDecimal productPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "27065")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}