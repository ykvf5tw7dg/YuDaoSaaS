package cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - ERP 产品属性映射 Response VO")
@Data
@ExcelIgnoreUnannotated
public class ErpProductPropertiesMapRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29682")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "产品id", example = "19354")
    @ExcelProperty("产品id")
    private Long productId;

    @Schema(description = "产品分类属性id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21064")
    @ExcelProperty("产品分类属性id")
    private Long productCategoryPropertiesId;

    @Schema(description = "产品属性产品id", example = "24270")
    @ExcelProperty("产品属性产品id")
    private Long productPropertiesProductId;

    @Schema(description = "产品分类属性值")
    @ExcelProperty("产品分类属性值")
    private String productCategoryPropertiesValue;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}