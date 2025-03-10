package cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - ERP 产品分类属性绑定新增/修改 Request VO")
@Data
public class ErpProductCategoryPropertiesCategoryMapSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "20938")
    private Long id;

    @Schema(description = "类别属性", requiredMode = Schema.RequiredMode.REQUIRED, example = "8374")
    @NotNull(message = "类别属性不能为空")
    private Long productCategoryPropertiesId;

    @Schema(description = "产品分类", example = "25229")
    private Long productCategoryId;

    @Schema(description = "类别属性值")
    private String productCategoryPropertiesValue;

}