package cn.iocoder.yudao.module.trade.controller.admin.order.vo;

import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import cn.iocoder.yudao.framework.excel.core.convert.MoneyConvert;
import cn.iocoder.yudao.module.trade.enums.DictTypeConstants;
import cn.iocoder.yudao.module.trade.controller.admin.base.member.user.MemberUserRespVO;
import cn.iocoder.yudao.module.trade.controller.admin.base.product.property.ProductPropertyValueDetailRespVO;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.sun.org.apache.xpath.internal.objects.XString;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "输出 Response VO")
@Data
@ExcelIgnoreUnannotated
public class TradeOrderExcelRespVO {

//    @Schema(description = "订单编号", example = "1024")
//    @ExcelProperty("订单编号")
//    private Long id;

    @Schema(description = "订单流水号", example = "1146347329394184195")
    @ExcelProperty("订单流水号")
    private String no;

    @Schema(description = "下单时间")
    @ExcelProperty("下单时间")
    private LocalDateTime createTime;

    @Schema(description = "用户编号", example = "2048")
    @ExcelProperty("用户编号")
    private Long userId;

    @Schema(description = "订单状态", example = "你猜")
    @ExcelProperty(value = "订单状态", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TRADE_ORDER_STATUS)
    private Integer status;

    @Schema(description = "购买的商品数量", example = "10")
    @ExcelProperty("订单商品总数")
    private Integer productCount;

    @Schema(description = "商品名称", example = "1024")
    @ExcelProperty("商品名称")
    private String spuName;

    @Schema(description = "商品条码", example = "1024")
    @ExcelProperty("商品条码")
    private String spuBarCode;

    @Schema(description = "单品数量", example = "1024")
    @ExcelProperty("单品数量")
    private String spuCount;

    @Schema(description = "订单完成时间")
    @ExcelProperty("订单完成时间")
    private LocalDateTime finishTime;

    @Schema(description = "订单取消时间")
    @ExcelProperty("订单取消时间")
    private LocalDateTime cancelTime;

    @Schema(description = "取消类型", example = "10")
    @ExcelProperty(value = "取消类型", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TRADE_ORDER_CANCEL_TYPE_ENUM)
    private Integer cancelType;

    @Schema(description = "支付订单编号", example = "1024")
    @ExcelProperty("支付订单编号")
    private Long payOrderId;

    @Schema(description = "是否已支付", example = "true")
    @ExcelProperty(value = "已支付", converter = DictConvert.class)
    @DictFormat(cn.iocoder.yudao.module.infra.enums.DictTypeConstants.BOOLEAN_STRING)
    private Boolean payStatus;

    @Schema(description = "付款时间")
    @ExcelProperty("付款时间")
    private LocalDateTime payTime;

    @Schema(description = "支付渠道", example = "wx_lite")
    @ExcelProperty(value = "支付渠道", converter = DictConvert.class)
    @DictFormat(cn.iocoder.yudao.module.pay.enums.DictTypeConstants.CHANNEL_CODE)
    private String payChannelCode;

    @Schema(description = "商品原价（总）", example = "1000")
    @ExcelProperty(value = "商品原价（总）", converter = MoneyConvert.class)
    private Integer totalPrice;

    @Schema(description = "订单优惠（总）", example = "100")
    @ExcelProperty(value = "订单优惠（总）", converter = MoneyConvert.class)
    private Integer discountPrice;

    @Schema(description = "运费金额", example = "100")
    @ExcelProperty(value = "运费金额", converter = MoneyConvert.class)
    private Integer deliveryPrice;

    @Schema(description = "订单调价（总）", example = "100")
    @ExcelProperty(value = "订单调价（总）", converter = MoneyConvert.class)
    private Integer adjustPrice;

    @Schema(description = "应付金额（总）",  example = "1000")
    @ExcelProperty(value = "应付金额（总）", converter = MoneyConvert.class)
    private Integer payPrice;

    @Schema(description = "退款金额", example = "100")
    @ExcelProperty(value = "退款金额", converter = MoneyConvert.class)
    private Integer refundPrice;

    @Schema(description = "优惠劵编号", example = "1024")
    @ExcelProperty("优惠劵编号")
    private Long couponId;

    @Schema(description = "优惠劵减免金额", example = "100")
    @ExcelProperty(value = "优惠劵减免金额", converter = MoneyConvert.class)
    private Integer couponPrice;

    @Schema(description = "积分抵扣的金额", example = "100")
    @ExcelProperty(value = "积分抵扣的金额", converter = MoneyConvert.class)
    private Integer pointPrice;

    @Schema(description = "VIP 减免金额", example = "888")
    @ExcelProperty(value = "VIP 减免金额", converter = MoneyConvert.class)
    private Integer vipPrice;
    // ========== 收件 + 物流基本信息 ==========

//    @Schema(description = "配送方式", example = "10")
//    @ExcelProperty("配送方式")
//    private Integer deliveryType;

    @Schema(description = "物流公司", example = "1024")
    @ExcelProperty(value = "物流公司", converter = DictConvert.class)
    @DictFormat(DictTypeConstants.TRADE_EXPRESS_COMPANY)
    private Long logisticsId;

    @Schema(description = "发货物流单号", example = "1024")
    @ExcelProperty("发货物流单号")
    private String logisticsNo;

    @Schema(description = "发货时间")
    @ExcelProperty("发货时间")
    private LocalDateTime deliveryTime;

    @Schema(description = "收货时间")
    @ExcelProperty("收货时间")
    private LocalDateTime receiveTime;

    @Schema(description = "收件人名称", example = "张三")
    @ExcelProperty("收件人名称")
    private String receiverName;

    @Schema(description = "收件人手机", example = "13800138000")
    @ExcelProperty("收件人手机")
    private String receiverMobile;

    @Schema(description = "收件人地区编号", example = "110000")
    @ExcelProperty("收件人地区编号")
    private Integer receiverAreaId;

    @Schema(description = "收件人地区", example = "上海 上海市 普陀区")
    @ExcelProperty("收件人地区名字")
    private String receiverAreaName;

    @Schema(description = "收件人详细地址", example = "中关村大街 1 号")
    @ExcelProperty("收件人详细地址")
    private String receiverDetailAddress;

    @Schema(description = "售后状态", example = "1")
    @ExcelProperty("售后状态")
    private Integer afterSaleStatus;

    @Schema(description = "用户备注", example = "你猜")
    @ExcelProperty("用户备注")
    private String userRemark;

    @Schema(description = "商家备注", example = "你猜一下")
    @ExcelProperty("商家备注")
    private String remark;
}
