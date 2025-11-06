package cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ShopProductSelectVO {

    @Schema(description = "店铺产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24103")
    private Long id;

    @Schema(description = "产品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    private String name;

    @Schema(description = "产品在线ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    private String onlineProductId;

    @Schema(description = "产品LOGO图片", requiredMode = Schema.RequiredMode.REQUIRED, example = "https://www.baidu.com/logo.png")
    private String logoImage;

    @Schema(description = "产品类型ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long productTypeId;

    @Schema(description = "产品类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private String productTypeName;
}
