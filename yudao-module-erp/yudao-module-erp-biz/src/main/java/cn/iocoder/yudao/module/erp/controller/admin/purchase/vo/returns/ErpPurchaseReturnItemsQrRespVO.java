package cn.iocoder.yudao.module.erp.controller.admin.purchase.vo.returns;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 销售退货项二维码 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpPurchaseReturnItemsQrRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "28073")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("二维码")
    private String qr;

    @Schema(description = "采购退货编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "5765")
    @ExcelProperty("采购退货编号")
    private Long returnId;

    @Schema(description = "采购订单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26928")
    @ExcelProperty("采购订单项编号")
    private Long orderItemId;

    @Schema(description = "采购退货单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "5977")
    @ExcelProperty("采购退货单项编号")
    private Long orderReturnItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7684")
    @ExcelProperty("仓库编号")
    private Long warehouseId;

    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "7684")
//    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "26928")
    @ExcelProperty("货位编号")
    private Long warehouseLocationId;

    @Schema(description = "货位", requiredMode = Schema.RequiredMode.REQUIRED, example = "7684")
//    @ExcelProperty("货位名称")
    private String warehouseLocationName;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24422")
    @ExcelProperty("产品编号")
    private Long productId;
    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "17332")
//    @ExcelProperty("产品编号")
    private String productName;

    @Schema(description = "产品单位id", requiredMode = Schema.RequiredMode.REQUIRED, example = "20229")
    @ExcelProperty("产品单位id")
    private Long productUnitId;
    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "PCS")
    @ExcelProperty("产品单位单位")
    private String productUnitName;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "20023")
    @ExcelProperty("产品单价")
    private BigDecimal productPrice;

    @Schema(description = "税率，百分比")
    @ExcelProperty("税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "27065")
    @ExcelProperty("税额，单位：元")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}