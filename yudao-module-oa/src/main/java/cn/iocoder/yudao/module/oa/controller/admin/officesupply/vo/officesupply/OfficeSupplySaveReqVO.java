package cn.iocoder.yudao.module.oa.controller.admin.officesupply.vo.officesupply;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 办公用品新增/修改 Request VO")
@Data
public class OfficeSupplySaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "A4打印纸")
    @NotEmpty(message = "名称不能为空")
    private String name;

    @Schema(description = "分类", requiredMode = Schema.RequiredMode.REQUIRED, example = "stationery")
    @NotEmpty(message = "分类不能为空")
    private String category;

    @Schema(description = "规格型号", example = "70g/500张")
    private String spec;

    @Schema(description = "单位", requiredMode = Schema.RequiredMode.REQUIRED, example = "包")
    @NotEmpty(message = "单位不能为空")
    private String unit;

    @Schema(description = "单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "25.00")
    @NotNull(message = "单价不能为空")
    private BigDecimal price;

    @Schema(description = "当前库存数量", example = "100")
    private Integer currentStock;

    @Schema(description = "最低库存预警", example = "10")
    private Integer minStock;

    @Schema(description = "最高库存预警", example = "200")
    private Integer maxStock;

    @Schema(description = "图片", example = "https://www.ruoyioffice.com")
    private String picUrl;

    @Schema(description = "状态（0正常 1停用）", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "状态不能为空")
    private Integer status;

    @Schema(description = "备注", example = "办公用纸")
    private String remark;

}
