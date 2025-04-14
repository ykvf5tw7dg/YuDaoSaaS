package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 库存盘点项二维码新增/修改 Request VO")
@Data
public class ErpStockCheckItemQrSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2306")
    private Integer id;

    @Schema(description = "盘点编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1093")
    @NotNull(message = "盘点编号不能为空")
    private Long checkId;

    @Schema(description = "盘点项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "23263")
    @NotNull(message = "盘点项编号不能为空")
    private Long checkItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26501")
    @NotNull(message = "仓库编号不能为空")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8601")
    @NotNull(message = "货位编号不能为空")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1569")
    @NotNull(message = "产品编号不能为空")
    private Long productId;

    @Schema(description = "产品单位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17808")
    @NotNull(message = "产品单位编号不能为空")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "16522")
    private BigDecimal productPrice;

    @Schema(description = "账面数量（当前库存）", requiredMode = Schema.RequiredMode.REQUIRED, example = "12846")
    @NotNull(message = "账面数量（当前库存）不能为空")
    private BigDecimal stockCount;

    @Schema(description = "实际数量（实际库存）", requiredMode = Schema.RequiredMode.REQUIRED, example = "20458")
    @NotNull(message = "实际数量（实际库存）不能为空")
    private BigDecimal actualCount;

    @Schema(description = "盈亏数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "11387")
    @NotNull(message = "盈亏数量不能为空")
    private BigDecimal count;

    @Schema(description = "合计金额，单位：元", example = "1120")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "随便")
    private String remark;

}