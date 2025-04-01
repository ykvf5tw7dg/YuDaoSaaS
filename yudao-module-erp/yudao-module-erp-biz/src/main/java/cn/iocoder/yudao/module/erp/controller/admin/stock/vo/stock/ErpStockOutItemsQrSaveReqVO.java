package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 其它出库项二维码新增/修改 Request VO")
@Data
public class ErpStockOutItemsQrSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29512")
    private Long id;

    @Schema(description = "其它出库二维码")
    private String qr;

    @Schema(description = "其它出库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "15087")
    @NotNull(message = "其它出库编号不能为空")
    private Long outId;

    @Schema(description = "其它出库订单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17822")
    @NotNull(message = "其它出库订单项编号不能为空")
    private Long orderItemId;

    @Schema(description = "其它出库单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "5112")
    @NotNull(message = "其它出库单项编号不能为空")
    private Long outItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25565")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "货位号", example = "1748")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "11487")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "27256")
    @NotNull(message = "产品单位单位不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "21849")
    @NotNull(message = "产品单价不能为空")
    private BigDecimal productPrice;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "28014")
    @NotNull(message = "数量不能为空")
    private BigDecimal count;

    @Schema(description = "总价", requiredMode = Schema.RequiredMode.REQUIRED, example = "31399")
    @NotNull(message = "总价不能为空")
    private BigDecimal totalPrice;

    @Schema(description = "税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "8727")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你猜")
    private String remark;

}