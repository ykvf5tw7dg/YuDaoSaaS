package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.move;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 库存调拨项二维码 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpStockMoveItemQrRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24423")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "调拨二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("调拨二维码")
    private String qr;

    @Schema(description = "调拨编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24893")
    @ExcelProperty("调拨编号")
    private Long moveId;

    @Schema(description = "调出仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26281")
    @ExcelProperty("调出仓库编号")
    private Long fromWarehouseId;

    @Schema(description = "调出货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "6348")
    @ExcelProperty("调出货位编号")
    private Long fromWarehouseLocationId;

    @Schema(description = "调入仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "14550")
    @ExcelProperty("调入仓库编号")
    private Long toWarehouseId;

    @Schema(description = "调入货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "27797")
    @ExcelProperty("调入货位编号")
    private Long toWarehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "30771")
    @ExcelProperty("产品编号")
    private Long productId;

    @Schema(description = "产品单位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "659")
    @ExcelProperty("产品单位编号")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "12001")
    @ExcelProperty("产品单价")
    private BigDecimal productPrice;

    @Schema(description = "产品数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "12365")
    @ExcelProperty("产品数量")
    private BigDecimal count;

    @Schema(description = "合计金额，单位：元", example = "11548")
    @ExcelProperty("合计金额，单位：元")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}