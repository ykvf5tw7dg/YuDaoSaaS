package cn.iocoder.yudao.module.erp.controller.admin.sale.vo.out;

import cn.iocoder.yudao.module.erp.controller.admin.classannotation.DictdateEnum;
import cn.iocoder.yudao.module.erp.controller.admin.classannotation.QrInEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 销售出库项二维码 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpSaleOutItemsQrRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3552")
    @ExcelProperty("编号")
    private Long id;
    @Schema(description = "产品二维码", requiredMode = Schema.RequiredMode.REQUIRED, example = "CINO-R-1111")
    private String qr;

    @Schema(description = "销售出库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "15519")
    @ExcelProperty("销售出库编号")
    private Long outId;

    @Schema(description = "销售订单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24261")
    @ExcelProperty("销售订单项编号")
    private Long orderItemId;

    @Schema(description = "销售出库单项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "18696")
    @ExcelProperty("销售出库单项编号")
    private Long outItemId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17664")
    @ExcelProperty("仓库编号")
    private Long warehouseId;
    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "7684")
//    @ExcelProperty("仓库名称")
    private String warehouseName;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17664")
    @ExcelProperty("货位编号")
    private Long warehouseLocationId;

    @Schema(description = "货位", requiredMode = Schema.RequiredMode.REQUIRED, example = "7684")
//    @ExcelProperty("货位名称")
    private String warehouseLocationName;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "17332")
    @ExcelProperty("产品编号")
    private Long productId;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "17332")
    @ExcelProperty("产品编号")
    private String productName;

    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "18660")
    @ExcelProperty("产品单位单位")
    private Long productUnitId;

    @Schema(description = "产品单位单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "PCS")
    @ExcelProperty("产品单位单位")
    private String productUnitName;

    @Schema(description = "产品单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "8433")
    @ExcelProperty("产品单价")
    private BigDecimal productPrice;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "31242")
    @ExcelProperty("数量")
    private BigDecimal count;

    @Schema(description = "总价", requiredMode = Schema.RequiredMode.REQUIRED, example = "15515")
    @ExcelProperty("总价")
    private BigDecimal totalPrice;

    @Schema(description = "税率，百分比")
    @ExcelProperty("税率，百分比")
    private BigDecimal taxPercent;

    @Schema(description = "税额，单位：元", example = "3614")
    @ExcelProperty("税额，单位：元")
    private BigDecimal taxPrice;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}