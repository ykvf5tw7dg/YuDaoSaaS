package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 产品库存明细二维码 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpStockRecordQrRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12511")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED, example = "1010")
    @ExcelProperty("二维码")
    private String qr;

    @Schema(description = "明细编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8363")
    @ExcelProperty("明细编号")
    private Long recordId;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "10184")
    @ExcelProperty("产品编号")
    private Long productId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "8630")
    @ExcelProperty("仓库编号")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "16044")
    @ExcelProperty("货位编号")
    private Long warehouseLocationId;

    @Schema(description = "业务类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("业务类型")
    private Integer bizType;

    @Schema(description = "业务编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "3516")
    @ExcelProperty("业务编号")
    private Long bizId;

    @Schema(description = "业务项编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12945")
    @ExcelProperty("业务项编号")
    private Long bizItemId;

    @Schema(description = "业务单号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("业务单号")
    private String bizNo;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    // 补充字段
    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("产品名称")
    private String productName;
    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("仓库名称")
    private String warehouseName;
    @Schema(description = "货位名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @ExcelProperty("货位名称")
    private String warehouseLocationName;


}