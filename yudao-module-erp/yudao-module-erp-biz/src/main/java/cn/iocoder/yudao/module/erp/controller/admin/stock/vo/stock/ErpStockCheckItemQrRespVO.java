package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 库存盘点项二维码 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpStockCheckItemQrRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "2306")
    @ExcelProperty("主键")
    private Integer id;

    @Schema(description = "盘点编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1093")
    @ExcelProperty("盘点编号")
    private Long checkId;

    @Schema(description = "盘点项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "23263")
    @ExcelProperty("盘点项编号")
    private Long checkItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26501")
    @ExcelProperty("仓库编号")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8601")
    @ExcelProperty("货位编号")
    private Long warehouseLocationId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1569")
    @ExcelProperty("产品编号")
    private Long productId;

    @Schema(description = "产品单位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17808")
    @ExcelProperty("产品单位编号")
    private Long productUnitId;

    @Schema(description = "产品单价", example = "16522")
    @ExcelProperty("产品单价")
    private BigDecimal productPrice;

    @Schema(description = "账面数量（当前库存）", requiredMode = Schema.RequiredMode.REQUIRED, example = "12846")
    @ExcelProperty("账面数量（当前库存）")
    private BigDecimal stockCount;

    @Schema(description = "实际数量（实际库存）", requiredMode = Schema.RequiredMode.REQUIRED, example = "20458")
    @ExcelProperty("实际数量（实际库存）")
    private BigDecimal actualCount;

    @Schema(description = "盈亏数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "11387")
    @ExcelProperty("盈亏数量")
    private BigDecimal count;

    @Schema(description = "合计金额，单位：元", example = "1120")
    @ExcelProperty("合计金额，单位：元")
    private BigDecimal totalPrice;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}