package cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.util.*;
import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 店铺商品新增/修改 Request VO")
@Data
public class ShopProductSaveReqVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24103")
    private Long id;

    @Schema(description = "店铺ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5468")
    @NotNull(message = "店铺ID不能为空")
    private Long shopId;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    private String name;

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    @NotEmpty(message = "产品ID不能为空")
    private Long productId;

    @Schema(description = "产品在线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    @NotEmpty(message = "产品在线ID不能为空")
    private String onlineProductId;

}