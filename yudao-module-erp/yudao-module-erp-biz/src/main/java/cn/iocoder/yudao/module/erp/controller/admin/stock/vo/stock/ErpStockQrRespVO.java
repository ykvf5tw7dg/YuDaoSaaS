package cn.iocoder.yudao.module.erp.controller.admin.stock.vo.stock;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 产品库存二维码 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpStockQrRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "9204")
    @ExcelProperty("编号")
    private Long id;
    @Schema(description = "库存编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1010")
    @ExcelProperty("库存编号")
    private Long stockId;

    @Schema(description = "二维码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("二维码")
    private String qr;

    @Schema(description = "产品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "21090")
    @ExcelProperty("产品编号")
    private Long productId;

    @Schema(description = "仓库编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2477")
    @ExcelProperty("仓库编号")
    private Long warehouseId;

    @Schema(description = "货位编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2477")
    @ExcelProperty("货位编号")
    private Long warehouseLocationId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    // TODO 补充属性
    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("产品名称")
    private String productName;
    @Schema(description = "仓库名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("仓库名称")
    private String warehouseName;
    @Schema(description = "货位名称", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("货位名称")
    private String warehouseLocationName;

}