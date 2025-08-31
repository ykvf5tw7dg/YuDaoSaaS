package cn.iocoder.yudao.module.business.controller.admin.orderitem.vo;

import lombok.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 订单条目分页 Request VO")
@Data
public class OrderItemPageReqVO extends PageParam {

    @Schema(description = "系统订单id", example = "10431")
    private Long orderId;

    @Schema(description = "小红书订单ID", example = "28177")
    private String tid;

    @Schema(description = "oid", example = "5103")
    private String oid;

    @Schema(description = "sku id", example = "5843")
    private String skuId;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "订单退款标签状态", example = "1")
    private Integer orderRefundTagsStatus;

    @Schema(description = "订单状态", example = "2")
    private String orderStatus;

    @Schema(description = "订单状态描述")
    private String orderStatusDesc;

    @Schema(description = "产品ID(SPU?)", example = "16427")
    private String outerId;

    @Schema(description = "SKU简称", example = "26973")
    private String outerSkuId;

    @Schema(description = "SKU价格", example = "13273")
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

    @Schema(description = "支付金额")
    private BigDecimal payment;

    @Schema(description = "调整价格")
    private BigDecimal adjustAmount;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "退款状态")
    private String refundStatus;


    @Schema(description = "系统退款状态")
    private Integer sysRefundStatus;      

    @Schema(description = "系统结算状态")
    private Integer sysSettlementStatus;

}