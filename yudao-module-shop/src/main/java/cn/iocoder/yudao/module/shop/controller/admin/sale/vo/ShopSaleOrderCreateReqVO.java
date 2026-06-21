package cn.iocoder.yudao.module.shop.controller.admin.sale.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - 出售订单创建 Request VO")
@Data
public class ShopSaleOrderCreateReqVO {

    @Schema(description = "会员编号，无会员结算时为空", example = "1024")
    private Long memberId;

    @Schema(description = "商品明细", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "商品明细不能为空")
    private List<Item> items;

    @Schema(description = "最终实付合计；为空时按商品明细实付单价汇总", example = "15.50")
    @DecimalMin(value = "0.00", message = "最终实付合计不能小于 0")
    private BigDecimal paidAmount;

    @Schema(description = "鏈€缁堝疄浠樹笌鏄庣粏瀹炰粯鍚堣涓嶄竴鑷存椂鐨勬敼浠峰師鍥?", example = "整单抹零")
    @Size(max = 500, message = "paid adjustment reason must be at most 500 chars")
    private String paidAdjustmentReason;

    @Schema(description = "备注", example = "现金结算")
    @Size(max = 500, message = "备注不能超过 500 个字符")
    private String remark;

    @Schema(description = "出售订单创建商品明细")
    @Data
    public static class Item {

        @Schema(description = "商品编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
        @NotNull(message = "商品编号不能为空")
        private Long productId;

        @Schema(description = "购买数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
        @NotNull(message = "购买数量不能为空")
        @Min(value = 1, message = "购买数量必须大于 0")
        private Integer count;

        @Schema(description = "实际付款单价", requiredMode = Schema.RequiredMode.REQUIRED, example = "3.00")
        @NotNull(message = "实际付款单价不能为空")
        @DecimalMin(value = "0.00", message = "实际付款单价不能小于 0")
        private BigDecimal actualPrice;

    }

}
