package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.returns;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 销售退货二维码新增/修改 Request VO")
@Data
public class ErpSaleReturnItemsQrSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2147")
    private Long id;

    @Schema(description = "销售退货二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "销售退货二维码不能为空")
    private String qr;

    @Schema(description = "销售退货编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "31951")
    @NotNull(message = "销售退货编号不能为空")
    private Long outId;

    @Schema(description = "销售订单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "20029")
    @NotNull(message = "销售订单项编号不能为空")
    private Long orderItemId;

    @Schema(description = "销售退货单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "28883")
    @NotNull(message = "销售退货单项编号不能为空")
    private Long returnItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "22012")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "货位号", example = "24201")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26259")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "6375")
    @NotNull(message = "产品单位单位不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "1559")
    @NotNull(message = "产品单价不能为空")
    private BigDecimal productPrice;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "7380")
    @NotNull(message = "数量不能为空")
    private BigDecimal count;

    @Schema(description = "总价", requiredMode = Schema.RequiredMode.REQUIRED, example = "29984")
    @NotNull(message = "总价不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "10427")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}