package cn.iocoder.yudao.module.business.controller.admin.orderitem.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;

@Schema(description = "管理后台 - 订单条目 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrderItemRespVO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "21033")
    @ExcelProperty("产品ID")
    private Long id;

    @Schema(description = "系统订单id", requiredMode = Schema.RequiredMode.REQUIRED, example = "10431")
    @ExcelProperty("系统订单id")
    private Long orderId;

    @Schema(description = "小红书订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "28177")
    @ExcelProperty("小红书订单ID")
    private String tid;

    @Schema(description = "oid", requiredMode = Schema.RequiredMode.REQUIRED, example = "5103")
    @ExcelProperty("oid")
    private String oid;

    @Schema(description = "sku id", requiredMode = Schema.RequiredMode.REQUIRED, example = "5843")
    @ExcelProperty("sku id")
    private String skuId;

    @Schema(description = "标题")
    @ExcelProperty("标题")
    private String title;

    @Schema(description = "订单退款标签状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("订单退款标签状态")
    private Integer orderRefundTagsStatus;

    @Schema(description = "订单状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty("订单状态")
    private String orderStatus;

    @Schema(description = "订单状态描述")
    @ExcelProperty("订单状态描述")
    private String orderStatusDesc;

    @Schema(description = "产品ID(SPU?)", requiredMode = Schema.RequiredMode.REQUIRED, example = "16427")
    @ExcelProperty("产品ID(SPU?)")
    private String outerId;

    @Schema(description = "SKU简称", example = "26973")
    @ExcelProperty("SKU简称")
    private String outerSkuId;

    @Schema(description = "SKU价格", requiredMode = Schema.RequiredMode.REQUIRED, example = "13273")
    @ExcelProperty("SKU价格")
    private BigDecimal skuPrice;

    @Schema(description = "SKU属性名称完整描述", example = "王五")
    @ExcelProperty("SKU属性名称完整描述")
    private String skuPropertiesName;

    @Schema(description = "SKU属性名称简短描述", example = "李四")
    @ExcelProperty("SKU属性名称简短描述")
    private String skuShortPropertiesName;

    @Schema(description = "数量")
    @ExcelProperty("数量")
    private Integer num;

    @Schema(description = "图片链接")
    @ExcelProperty("图片链接")
    private String picPath;

    @Schema(description = "运单号")
    @ExcelProperty("运单号")
    private String logisticNo;

    @Schema(description = "快递公司名")
    @ExcelProperty("快递公司名")
    private String logisticCompany;

    @Schema(description = "支付金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("支付金额")
    private BigDecimal payment;

    @Schema(description = "调整价格")
    @ExcelProperty("调整价格")
    private BigDecimal adjustAmount;

    @Schema(description = "成本价")
    @ExcelProperty("成本价")
    private BigDecimal costPrice;

    @Schema(description = "结算价")
    @ExcelProperty("结算价")
    private BigDecimal settlementPrice; 

    @Schema(description = "退款状态")
    @ExcelProperty("退款状态")
    private String refundStatus;

    @Schema(description = "退款状态描述")
    @ExcelProperty("退款状态描述")
    private String refundStatusStr;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "系统退款状态")
    @ExcelProperty("系统退款状态")
    private Integer sysRefundStatus;

    @Schema(description = "系统结算状态")
    @ExcelProperty("系统结算状态")
    private Integer sysSettlementStatus;

}