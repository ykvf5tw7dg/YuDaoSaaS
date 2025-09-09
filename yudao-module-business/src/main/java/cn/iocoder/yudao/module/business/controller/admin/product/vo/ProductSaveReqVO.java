package cn.iocoder.yudao.module.business.controller.admin.product.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 产品管理新增/修改 Request VO")
@Data
public class ProductSaveReqVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "6085")
    private Long id;

    @Schema(description = "产品分类ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "产品分类ID不能为空")
    private Long type;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "产品名称不能为空")
    private String name;

    @Schema(description = "别名", example = "芋艿")
    private String aliasName;

    @Schema(description = "名称hash", requiredMode = Schema.RequiredMode.REQUIRED)
    private String hash;

    @Schema(description = "日记图片")
    private List<String> noteImages;

    @Schema(description = "状态", example = "1")
    private Integer status;

    @Schema(description = "成本价")
    private BigDecimal costPrice;

    @Schema(description = "结算价")
    private BigDecimal settlementPrice;

    @Schema(description = "17商品属性")
    private String attrs;

}