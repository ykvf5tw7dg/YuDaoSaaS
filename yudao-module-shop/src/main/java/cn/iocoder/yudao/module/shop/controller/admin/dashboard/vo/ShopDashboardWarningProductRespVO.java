package cn.iocoder.yudao.module.shop.controller.admin.dashboard.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - Shop 仪表盘库存预警商品 Response VO")
@Data
public class ShopDashboardWarningProductRespVO {

    @Schema(description = "商品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "商品图片地址")
    private String imageUrl;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "矿泉水")
    private String name;

    @Schema(description = "分类编号", example = "1")
    private Long categoryId;

    @Schema(description = "分类名称", example = "饮料")
    private String categoryName;

    @Schema(description = "当前库存", requiredMode = Schema.RequiredMode.REQUIRED, example = "3")
    private Integer stockCount;

    @Schema(description = "预警库存", requiredMode = Schema.RequiredMode.REQUIRED, example = "5")
    private Integer warningStockCount;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Integer status;

}
