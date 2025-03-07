package cn.iocoder.yudao.module.erp.controller.admin.product.vo.category;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;


@Schema(description = "管理后台 - ERP 产品分类属性新增/修改 Request VO")
@Data
public class ErpProductCategoryPropertiesSaveReqVO {

    @Schema(description = "类别属性编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7176")
    private Long id;

    @Schema(description = "类别属性id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5877")
    @NotNull(message = "类别属性id不能为空")
    private Long productCategoryId;

    @Schema(description = "是否单数属性", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否单数属性不能为空")
    private Boolean ifSingleProperty;

    @Schema(description = "设备属性英文")
    private String productPropertiesEn;

    @Schema(description = "设备属性中文")
    private String productPropertiesCn;

    @Schema(description = "是否必填", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否必填不能为空")
    private Boolean ifRequired;

    @Schema(description = "产品属性分类", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "产品属性分类不能为空")
    private Boolean productPropertiesCategory;

    @Schema(description = "是否允许记录sn", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否允许记录sn不能为空")
    private Boolean ifSn;

}