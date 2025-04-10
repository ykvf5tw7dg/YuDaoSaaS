package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 库存调拨项二维码新增/修改 Request VO")
@Data
public class ErpStockMoveItemQrSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24423")
    private Long id;

    @Schema(description = "调拨二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "调拨二维码不能为空")
    private String qr;

    @Schema(description = "调拨编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24893")
    @NotNull(message = "调拨编号不能为空")
    private Long moveId;

    @Schema(description = "调出仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26281")
    @NotNull(message = "调出仓库编号不能为空")
    private Long fromWarehouseId;

    @Schema(description = "调出货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "6348")
    @NotNull(message = "调出货位编号不能为空")
    private Long fromWarehouseLocationId;

    @Schema(description = "调入仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14550")
    @NotNull(message = "调入仓库编号不能为空")
    private Long toWarehouseId;

    @Schema(description = "调入货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "27797")
    @NotNull(message = "调入货位编号不能为空")
    private Long toWarehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "30771")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "产品单位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "659")
    @NotNull(message = "产品单位编号不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "12001")
    private BigDecimal productPrice;

    @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "12365")
    @NotNull(message = "产品数量不能为空")
    private BigDecimal count;

    @Schema(description = "合计金额，单位：元", example = "11548")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}