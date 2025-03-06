package cn.iocoder.yudao.module.erp.controller.admin.product.vo.category;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - ERP 产品分类部位新增/修改 Request VO")
@Data
public class ErpProductCategoryPartSaveReqVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "7428")
    private Long id;

    @Schema(description = "类别", requiredMode = Schema.RequiredMode.REQUIRED, example = "6029")
    @NotNull(message = "类别不能为空")
    private Long productCategoryId;

    @Schema(description = "部位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "部位不能为空")
    private String productFaultPart;

}