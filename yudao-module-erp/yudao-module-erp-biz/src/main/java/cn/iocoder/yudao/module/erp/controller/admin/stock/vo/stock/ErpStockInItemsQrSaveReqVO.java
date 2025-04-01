package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 其它入库项二维码新增/修改 Request VO")
@Data
public class ErpStockInItemsQrSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "23887")
    private Long id;

    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "二维码不能为空")
    private String qr;

    @Schema(description = "其它入库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "28505")
    @NotNull(message = "其它入库编号不能为空")
    private Long inId;

    @Schema(description = "其它入库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14534")
    @NotNull(message = "其它入库编号不能为空")
    private Long orderItemId;

    @Schema(description = "其它入库单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18595")
    @NotNull(message = "其它入库单项编号不能为空")
    private Long orderInItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12550")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "23257")
    @NotNull(message = "货位编号不能为空")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "19146")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "产品单位id", requiredMode = Schema.RequiredMode.REQUIRED, example = "16131")
    @NotNull(message = "产品单位id不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "2549")
    @NotNull(message = "产品单价不能为空")
    private BigDecimal productPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "25332")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}