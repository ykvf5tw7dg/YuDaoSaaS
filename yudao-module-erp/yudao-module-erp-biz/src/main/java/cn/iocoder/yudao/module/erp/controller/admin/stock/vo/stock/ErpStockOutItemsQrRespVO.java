package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 其它出库项二维码 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpStockOutItemsQrRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29512")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "其它出库二维码")
    @ExcelProperty("其它出库二维码")
    private String qr;

    @Schema(description = "其它出库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "15087")
    @ExcelProperty("其它出库编号")
    private Long outId;

    @Schema(description = "其它出库订单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17822")
    @ExcelProperty("其它出库订单项编号")
    private Long orderItemId;

    @Schema(description = "其它出库单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "5112")
    @ExcelProperty("其它出库单项编号")
    private Long outItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "25565")
    @ExcelProperty("仓库编号")
    private Long warehouseId;

    @Schema(description = "货位号", example = "1748")
    @ExcelProperty("货位号")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "11487")
    @ExcelProperty("产品编号")
    private Long productId;

    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "27256")
    @ExcelProperty("产品单位单位")
    private Long productUnitId;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "21849")
    @ExcelProperty("产品单价")
    private BigDecimal productPrice;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "28014")
    @ExcelProperty("数量")
    private BigDecimal count;

    @Schema(description = "总价", requiredMode = Schema.RequiredMode.REQUIRED, example = "31399")
    @ExcelProperty("总价")
    private BigDecimal totalPrice;

    @Schema(description = "税率，百分比")
    @ExcelProperty("税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "8727")
    @ExcelProperty("税额，单位：元")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你猜")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "货位", requiredMode = Schema.RequiredMode.REQUIRED, example = "7684")
//    @ExcelProperty("货位名称")
    private String warehouseLocationName;
    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "25565")
    @ExcelProperty("仓库名称")
    private String warehouseName;
    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "17332")
    @ExcelProperty("产品编号")
    private String productName;
    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "PCS")
    @ExcelProperty("产品单位单位")
    private String productUnitName;
}