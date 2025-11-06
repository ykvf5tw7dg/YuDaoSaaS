package cn.iocoder.yudao.module.business.controller.admin.product.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 小红书同步商品 Request VO")
@Data
public class ProductXhsSyncReqVO {

    @Schema(description = "产品分类ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @NotNull(message = "产品分类ID不能为空")
    private String type;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋艿")
    @NotEmpty(message = "产品名称不能为空")
    private String name;

    @Schema(description = "日记图片")
    private List<String> noteImages;

    @Schema(description = "成本价")
    private BigDecimal costPrice;

}
