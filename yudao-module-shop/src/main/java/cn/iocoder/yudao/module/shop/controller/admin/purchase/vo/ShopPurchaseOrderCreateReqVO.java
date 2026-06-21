package cn.iocoder.yudao.module.shop.controller.admin.purchase.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 进货单创建 Request VO")
@Data
public class ShopPurchaseOrderCreateReqVO {

    @Schema(description = "供应商编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "供应商编号不能为空")
    private Long supplierId;

    @Schema(description = "进货时间，为空时使用当前时间")
    private LocalDateTime purchaseTime;

    @Schema(description = "已付金额", requiredMode = Schema.RequiredMode.REQUIRED, example = "100.00")
    @NotNull(message = "已付金额不能为空")
    @DecimalMin(value = "0.00", message = "已付金额不能小于 0")
    private BigDecimal paidAmount;

    @Schema(description = "商品明细", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "进货商品明细不能为空")
    private List<Item> items;

    @Schema(description = "备注", example = "首次进货")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

    @Schema(description = "进货单创建商品明细")
    @Data
    public static class Item {

        @Schema(description = "商品编号，已有商品时填写", example = "1")
        private Long productId;

        @Schema(description = "新商品图片地址", example = "/product-picture/xxx.png")
        @Size(max = 512, message = "新商品图片地址不能超过 512 个字符")
        private String newProductImageUrl;

        @Schema(description = "新商品名称", example = "矿泉水")
        @Size(max = 100, message = "新商品名称不能超过 100 个字符")
        private String newProductName;

        @Schema(description = "新商品分类编号", example = "1")
        private Long newProductCategoryId;

        @Schema(description = "新商品售价", example = "3.50")
        @DecimalMin(value = "0.00", message = "新商品售价不能小于 0")
        private BigDecimal newProductSalePrice;

        @Schema(description = "进价", requiredMode = Schema.RequiredMode.REQUIRED, example = "2.50")
        @NotNull(message = "进价不能为空")
        @DecimalMin(value = "0.00", message = "进价不能小于 0")
        private BigDecimal purchasePrice;

        @Schema(description = "进货数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
        @NotNull(message = "进货数量不能为空")
        @Min(value = 1, message = "进货数量必须大于 0")
        private Integer count;

    }

}
