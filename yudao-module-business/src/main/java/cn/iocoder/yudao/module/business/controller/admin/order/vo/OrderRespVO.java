package cn.iocoder.yudao.module.business.controller.admin.order.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.alibaba.excel.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.VO;

import cn.iocoder.yudao.module.business.controller.admin.orderitem.vo.OrderItemRespVO;
import cn.iocoder.yudao.module.business.dal.dataobject.shop.ShopDO;

@Schema(description = "管理后台 - 订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrderRespVO implements VO {

    @Schema(description = "产品ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "19159")
    @ExcelProperty("产品ID")
    private Long id;

    @Schema(description = "用户id", requiredMode = Schema.RequiredMode.REQUIRED, example = "1923")
    @ExcelProperty("用户id")
    private String buyerOpenId;

    @Schema(description = "店铺ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "18283")
    @ExcelProperty("店铺ID")
    @Trans(type = TransType.SIMPLE, target = ShopDO.class, uniqueField = "shopId", fields = "name", ref = "shopName")
    private String platformId;

    @Schema(description = "小红书订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12507")
    @ExcelProperty("小红书订单ID")
    private String tid;

    @Schema(description = "订单状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("订单状态")
    private String status;

    @Schema(description = "状态描述")
    @ExcelProperty("状态描述")
    private String statusDesc;

    @Schema(description = "支付时间")
    @ExcelProperty("支付时间")
    private LocalDateTime payTime;

    @Schema(description = "支付金额", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("支付金额")
    private BigDecimal payment;

    @Schema(description = "销售价格", example = "32600")
    @ExcelProperty("销售价格")
    private BigDecimal sellerPrice;

    @Schema(description = "总价", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("总价")
    private BigDecimal totalFee;

    @Schema(description = "优惠金额")
    @ExcelProperty("优惠金额")
    private Long totalPromotionAmount;

    @Schema(description = "运单信息")
    @ExcelProperty("运单信息")
    private List<OrderSyncReqVO.LogisticsInfo> logisticsInfoList;

    @Schema(description = "收货人城市")
    @ExcelProperty("收货人城市")
    private String receiverCity;

    @Schema(description = "收货人区县")
    @ExcelProperty("收货人区县")
    private String receiverDistrict;

    @Schema(description = "收货人省份/州")
    @ExcelProperty("收货人省份/州")
    private String receiverState;

    @Schema(description = "创建时间")
    @ExcelProperty("创建时间")
    private LocalDateTime created;

    @Schema(description = "结束时间")
    @ExcelProperty("结束时间")
    private LocalDateTime endTime;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @ExcelProperty("店铺名称")
    private String shopName;


    @Schema(description = "订单子项列表")
    private List<OrderItemRespVO> orderItems;

    @Schema(description = "系统结算状态")
    @ExcelProperty("系统结算状态")
    private Integer sysSettlementStatus;

    @Schema(description = "系统退款状态")
    @ExcelProperty("系统退款状态")
    private Integer sysRefundStatus;


    @Schema(description = "退款状态")
    @ExcelProperty("退款状态")
    private String refundStatus;

    @Schema(description = "退款状态描述")
    @ExcelProperty("退款状态描述")
    private String refundStatusStr;

    @Schema(description = "发货时间")
    @ExcelProperty("发货时间")
    private LocalDateTime shipTime;

}