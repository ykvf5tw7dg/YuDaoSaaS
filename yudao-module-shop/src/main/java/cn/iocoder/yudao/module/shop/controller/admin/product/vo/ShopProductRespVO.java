package cn.iocoder.yudao.module.shop.controller.admin.product.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 商品信息 Response VO")
@Data
public class ShopProductRespVO {

    @Schema(description = "商品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "商品图片地址", example = "https://example.com/product.png")
    private String imageUrl;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "矿泉水")
    private String name;

    @Schema(description = "分类编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long categoryId;

    @Schema(description = "售价", requiredMode = Schema.RequiredMode.REQUIRED, example = "3.50")
    private BigDecimal salePrice;

    @Schema(description = "当前库存", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    private Integer stockCount;

    @Schema(description = "预警库存", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer warningStockCount;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Integer status;

    @Schema(description = "排序", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    private Integer sort;

    @Schema(description = "备注", example = "收银台常用商品")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

}
