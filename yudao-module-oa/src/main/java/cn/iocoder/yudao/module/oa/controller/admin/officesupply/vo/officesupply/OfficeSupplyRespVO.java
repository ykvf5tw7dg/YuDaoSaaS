package cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 办公用品 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OfficeSupplyRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "A4打印纸")
    @ExcelProperty("名称")
    private String name;

    @Schema(description = "分类", example = "stationery")
    @ExcelProperty("分类")
    private String category;

    @Schema(description = "规格型号", example = "70g/500张")
    @ExcelProperty("规格型号")
    private String spec;

    @Schema(description = "单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "包")
    @ExcelProperty("单位")
    private String unit;

    @Schema(description = "单价", example = "25.00")
    @ExcelProperty("单价")
    private BigDecimal price;

    @Schema(description = "当前库存数量", example = "100")
    @ExcelProperty("当前库存数量")
    private Integer currentStock;

    @Schema(description = "最低库存预警", example = "10")
    @ExcelProperty("最低库存预警")
    private Integer minStock;

    @Schema(description = "最高库存预警", example = "200")
    @ExcelProperty("最高库存预警")
    private Integer maxStock;

    @Schema(description = "图片", example = "https://www.ruoyioffice.com")
    @ExcelProperty("图片")
    private String picUrl;

    @Schema(description = "状态（0正常 1停用）")
    @ExcelProperty("状态")
    private Integer status;

    @Schema(description = "备注", example = "办公用纸")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
