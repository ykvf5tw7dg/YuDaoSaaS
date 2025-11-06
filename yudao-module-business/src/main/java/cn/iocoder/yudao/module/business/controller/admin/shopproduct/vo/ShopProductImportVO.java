package cn.iocoder.yudao.module.business.controller.admin.shopproduct.vo;

import com.alibaba.excel.annotation.ExcelProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import lombok.experimental.Accessors;

@Schema(description = "管理后台 - 店铺商品导入 Request VO")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = false) 
public class ShopProductImportVO {

    @Schema(description = "规格ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "123")
    @ExcelProperty("规格id")
    private String skuId;

    @Schema(description = "itemId", requiredMode = Schema.RequiredMode.REQUIRED, example = "2097")
    @ExcelProperty("itemId")
    private String itemId;


    @Schema(description = "商品标题", requiredMode = Schema.RequiredMode.REQUIRED, example = "李四")
    @ExcelProperty("商品标题")
    private String productName;

}