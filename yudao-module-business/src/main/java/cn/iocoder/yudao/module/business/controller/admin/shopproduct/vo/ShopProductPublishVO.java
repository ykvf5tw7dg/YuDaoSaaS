package cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ShopProductPublishVO {

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String productName;

    @Schema(description = "标题", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> title;

    @Schema(description = "副标题", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> subtitle;


    @Schema(description = "卖点", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> sellingPoint;

    @Schema(description = "日记图片", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<String> noteImages;

}
