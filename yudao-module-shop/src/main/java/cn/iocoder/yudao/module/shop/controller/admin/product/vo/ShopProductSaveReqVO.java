package cn.iocoder.yudao.module.shop.controller.admin.product.vo;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.validation.InEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - 商品信息新增/修改 Request VO")
@Data
public class ShopProductSaveReqVO {

    @Schema(description = "商品编号", example = "1024")
    private Long id;

    @Schema(description = "商品图片地址", example = "https://example.com/product.png")
    @Size(max = 512, message = "商品图片地址不能超过 512 个字符")
    private String imageUrl;

    @Schema(description = "商品名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "矿泉水")
    @NotBlank(message = "商品名称不能为空")
    @Size(max = 100, message = "商品名称不能超过 100 个字符")
    private String name;

    @Schema(description = "分类编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "分类编号不能为空")
    private Long categoryId;

    @Schema(description = "售价", requiredMode = Schema.RequiredMode.REQUIRED, example = "3.50")
    @NotNull(message = "售价不能为空")
    @DecimalMin(value = "0.00", message = "售价不能小于 0")
    private BigDecimal salePrice;

    @Schema(description = "当前库存", requiredMode = Schema.RequiredMode.REQUIRED, example = "100")
    @NotNull(message = "当前库存不能为空")
    @Min(value = 0, message = "当前库存不能小于 0")
    private Integer stockCount;

    @Schema(description = "预警库存", example = "10")
    @Min(value = 0, message = "预警库存不能小于 0")
    private Integer warningStockCount;

    @Schema(description = "状态，参见 CommonStatusEnum 枚举类", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    @NotNull(message = "状态不能为空")
    @InEnum(CommonStatusEnum.class)
    private Integer status;

    @Schema(description = "排序", requiredMode = Schema.RequiredMode.REQUIRED, example = "10")
    @NotNull(message = "排序不能为空")
    private Integer sort;

    @Schema(description = "备注", example = "收银台常用商品")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

}
