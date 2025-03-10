package cn.iocoder.yudao.module.erp.controller.admin.product.vo.properties.value;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - ERP 产品分类属性值新增/修改 Request VO")
@Data
public class ErpProductCategoryPropertiesValueSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "12742")
    private Long id;

    @Schema(description = "产品分类属性", requiredMode = Schema.RequiredMode.REQUIRED, example = "19012")
    @NotNull(message = "产品分类属性不能为空")
    private Long productCategoryPropertiesId;

    @Schema(description = "产品分类属性值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "产品分类属性值不能为空")
    private String productCategoryPropertiesValue;

}