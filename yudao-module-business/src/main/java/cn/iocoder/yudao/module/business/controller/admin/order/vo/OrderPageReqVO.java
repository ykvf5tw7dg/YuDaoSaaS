package cn.iocoder.yudao.module.business.controller.admin.order.vo;

import lombok.*;
import java.util.*;
import io.swagger.v3.oas.annotations.media.Schema;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import java.math.BigDecimal;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 订单分页 Request VO")
@Data
public class OrderPageReqVO extends PageParam {

    @Schema(description = "用户id", example = "1923")
    private String buyerOpenId;

    @Schema(description = "店铺ID", example = "18283")
    private String platformId;

    @Schema(description = "小红书订单ID", example = "12507")
    private String tid;

    @Schema(description = "订单状态", example = "1")
    private String status;

    @Schema(description = "状态描述")
    private String statusDesc;

    @Schema(description = "支付时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] payTime;

    @Schema(description = "支付金额")
    private BigDecimal payment;

    @Schema(description = "销售价格", example = "32600")
    private BigDecimal sellerPrice;

    @Schema(description = "总价")
    private BigDecimal totalFee;

    @Schema(description = "优惠金额")
    private Long totalPromotionAmount;

    @Schema(description = "运单信息")
    private String logisticsInfoList;

    @Schema(description = "收货人城市")
    private String receiverCity;

    @Schema(description = "收货人区县")
    private String receiverDistrict;

    @Schema(description = "收货人省份/州")
    private String receiverState;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] created;

    @Schema(description = "结束时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] endTime;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "系统退款状态")
    private Integer sysRefundStatus;

    @Schema(description = "系统结算状态")
    private Integer sysSettlementStatus;

    @Schema(description = "退款状态")
    private String refundStatus;

    @Schema(description = "发货时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate[] shipTime;

}