package cn.iocoder.yudao.module.haoka.controller.admin.orders.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 订单分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class OrdersPageReqVO extends PageParam {

    @Schema(description = "订单ID", example = "5205")
    private Long id;

    @Schema(description = "商品编码")
    private String supplierProductSku;

    @Schema(description = "商品名称")
    private String supplierProductName;

    @Schema(description = "订单来源")
    private String source;

    @Schema(description = "用户下单时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] orderedAt;

    @Schema(description = "生产时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] producedAt;

    @Schema(description = "生产号码")
    private String planMobileProduced;

    @Schema(description = "激活时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] activatedAt;

    @Schema(description = "身份证号")
    private String idCardNum;

    @Schema(description = "充值时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] rechargedAt;

    @Schema(description = "卖家备注", example = "你猜")
    private String memo;

    @Schema(description = "数量")
    private String amount;

    @Schema(description = "状态变更时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] statusUpdatedAt;

    @Schema(description = "交易状态", example = "2")
    private String refundStatus;

    @Schema(description = "激活状态", example = "2")
    private String activeStatus;

    @Schema(description = "购买号码", example = "3384")
    private String planMobile;

    @Schema(description = "外部订单编号", example = "3091")
    private String realSourceId;

    @Schema(description = "收件人电话")
    private String addressMobile;

    @Schema(description = "物流单号")
    private String trackingNumber;

    @Schema(description = "供应商", example = "王五")
    private String merchantName;

    @Schema(description = "订单状态", example = "1")
    private List<Long> status;

    @Schema(description = "标旗")
    private Long flag;
    @Schema(description = "是否加急")
    private Long isUrgent;

    @Schema(description = "平台创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}