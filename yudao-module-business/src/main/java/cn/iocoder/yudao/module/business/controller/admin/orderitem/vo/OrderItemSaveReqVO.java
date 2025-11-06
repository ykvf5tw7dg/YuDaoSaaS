package cn.iocoder.yudao.module.business.controller.admin.orderitem.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Schema(description = "管理后台 - 订单条目新增/修改 Request VO")
@Data
public class OrderItemSaveReqVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21033")
    private Long id;

    @Schema(description = "系统订单id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10431")
    @NotNull(message = "系统订单id不能为空")
    private Long orderId;

    @Schema(description = "小红书订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28177")
    @NotEmpty(message = "小红书订单ID不能为空")
    private String tid;

    @Schema(description = "oid", requiredMode = Schema.RequiredMode.REQUIRED, example = "5103")
    @NotEmpty(message = "oid不能为空")
    private String oid;

    @Schema(description = "sku id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5843")
    @NotEmpty(message = "sku id不能为空")
    private String skuId;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "订单退款标签状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "订单退款标签状态不能为空")
    private Integer orderRefundTagsStatus;

    @Schema(description = "订单状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "订单状态不能为空")
    private String orderStatus;

    @Schema(description = "订单状态描述")
    private String orderStatusDesc;

    @Schema(description = "产品ID(SPU?)", requiredMode = Schema.RequiredMode.REQUIRED, example = "16427")
    @NotEmpty(message = "产品ID(SPU?)不能为空")
    private String outerId;

    @Schema(description = "SKU简称", example = "26973")
    private String outerSkuId;

    @Schema(description = "SKU价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "13273")
    @NotNull(message = "SKU价格不能为空")
    private BigDecimal skuPrice;

    @Schema(description = "SKU属性名称完整描述", example = "王五")
    private String skuPropertiesName;

    @Schema(description = "SKU属性名称简短描述", example = "李四")
    private String skuShortPropertiesName;

    @Schema(description = "数量")
    private Integer num;

    @Schema(description = "图片链接")
    private String picPath;

    @Schema(description = "运单号")
    private String logisticNo;

    @Schema(description = "快递公司名")
    private String logisticCompany;

    @Schema(description = "支付金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "支付金额不能为空")
    private BigDecimal payment;

    @Schema(description = "调整价格")
    private BigDecimal adjustAmount;

    @Schema(description = "成本价")
    private BigDecimal costPrice;

    @Schema(description = "结算价")
    private BigDecimal settlementPrice; 

    @Schema(description = "退款状态")
    private String refundStatus;

    @Schema(description = "退款状态描述")
    private String refundStatusStr; 

    @Schema(description = "系统退款状态")
    private Integer sysRefundStatus;

    @Schema(description = "系统结算状态")
    private Integer sysSettlementStatus;

}