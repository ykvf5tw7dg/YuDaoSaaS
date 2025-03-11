package cn.iocoder.yudao.module.erp.controller.admin.product.vo.propertiesmap;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - ERP 产品属性映射新增/修改 Request VO")
@Data
public class ErpProductPropertiesMapSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "29682")
    private Long id;

    @Schema(description = "产品id", example = "19354")
    private Long productId;

    @Schema(description = "产品分类属性id", requiredMode = Schema.RequiredMode.REQUIRED, example = "21064")
    @NotNull(message = "产品分类属性id不能为空")
    private Long productCategoryPropertiesId;

    @Schema(description = "产品属性产品id", example = "24270")
    private Long productPropertiesProductId;

    @Schema(description = "产品分类属性值")
    private String productCategoryPropertiesValue;

}