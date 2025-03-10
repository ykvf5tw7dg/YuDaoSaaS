package cn.iocoder.yudao.module.erp.controller.admin.product.vo.fault;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - ERP 产品分类故障新增/修改 Request VO")
@Data
public class ErpProductCategoryFaultSaveReqVO {

    @Schema(description = "类别故障编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "23093")
    private Long id;

    @Schema(description = "类别id", requiredMode = Schema.RequiredMode.REQUIRED, example = "3137")
    @NotNull(message = "类别id不能为空")
    private Long productCategoryId;

    @Schema(description = "故障部位", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "故障部位不能为空")
    private String productFaultPart;

    @Schema(description = "具体故障", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "具体故障不能为空")
    private String productFault;

    @Schema(description = "影响销售")
    private Boolean ifAffectSale;

    @Schema(description = "影响销售%")
    private String affectSalePercentage;

    @Schema(description = "影响销售金额")
    private BigDecimal affectSaleMoney;

    @Schema(description = "影响回收")
    private Boolean ifAffectRecycle;

    @Schema(description = "影响回收%")
    private String affectRecyclePercentage;

    @Schema(description = "影响回收金额")
    private BigDecimal affectRecycleMoney;

}