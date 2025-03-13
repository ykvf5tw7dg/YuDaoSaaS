package cn.iocoder.yudao.module.haoka.controller.admin.orders.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.*;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;

@Schema(description = "管理后台 - 订单 Response VO")
@Data
@ExcelIgnoreUnannotated
public class OrdersRespVO {

    @Schema(description = "订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5205")
    @ExcelProperty("订单ID")
    private Long id;

    @Schema(description = "生产商ID", example = "15511")
    @ExcelProperty("生产商ID")
    private Long producerId;

    @Schema(description = "商品名称", example = "张三")
    @ExcelProperty("商品名称")
    private String supplierProductName;

    @Schema(description = "商品编码")
    @ExcelProperty("商品编码")
    private String supplierProductSku;

    @Schema(description = "外部订单编号", example = "2357")
    @ExcelProperty("外部订单编号")
    private String sourceId;

    @Schema(description = "外部SKU")
    @ExcelProperty("外部SKU")
    private String sourceSku;

    @Schema(description = "分享ID", example = "26263")
    @ExcelProperty("分享ID")
    private Long shareId;

    @Schema(description = "订单来源")
    @ExcelProperty(value = "订单来源", converter = DictConvert.class)
    @DictFormat("haoka_order_channel") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String source;

    @Schema(description = "用户ID", example = "31769")
    @ExcelProperty("用户ID")
    private Long userId;

    @Schema(description = "产品ID", example = "24383")
    @ExcelProperty("产品ID")
    private Long productId;

    @Schema(description = "在售商品ID")
    @ExcelProperty("在售商品ID")
    private Long onSaleProductId;

    @Schema(description = "上游接口ID")
    @ExcelProperty("上游接口ID")
    private Long superiorApiId;

    @Schema(description = "产品上游接口配置ID")
    @ExcelProperty("产品上游接口配置ID")
    private Long superiorProductConfigId;

    @Schema(description = "产品编码")
    @ExcelProperty("产品编码")
    private String productSku;

    @Schema(description = "用户下单时间")
    @ExcelProperty("用户下单时间")
    private LocalDateTime orderedAt;

    @Schema(description = "购买号码")
    @ExcelProperty("购买号码")
    private String planMobile;

    @Schema(description = "生产时间")
    @ExcelProperty("生产时间")
    private LocalDateTime producedAt;

    @Schema(description = "生产号码")
    @ExcelProperty("生产号码")
    private String planMobileProduced;

    @Schema(description = "发货时间")
    @ExcelProperty("发货时间")
    private LocalDateTime deliveredAt;

    @Schema(description = "证件姓名", example = "李四")
    @ExcelProperty("证件姓名")
    private String idCardName;

    @Schema(description = "激活时间")
    @ExcelProperty("激活时间")
    private LocalDateTime activatedAt;

    @Schema(description = "身份证号")
    @ExcelProperty("身份证号")
    private String idCardNum;

    @Schema(description = "充值时间")
    @ExcelProperty("充值时间")
    private LocalDateTime rechargedAt;

    @Schema(description = "地址省编码")
    @ExcelProperty("地址省编码")
    private String addressProvinceCode;

    @Schema(description = "卖家备注", example = "你猜")
    @ExcelProperty("卖家备注")
    private String memo;

    @Schema(description = "地址市编码")
    @ExcelProperty("地址市编码")
    private String addressCityCode;

    @Schema(description = "数量")
    @ExcelProperty("数量")
    private String amount;

    @Schema(description = "地址区编码")
    @ExcelProperty("地址区编码")
    private String addressDistrictCode;

    @Schema(description = "状态变更时间")
    @ExcelProperty("状态变更时间")
    private LocalDateTime statusUpdatedAt;

    @Schema(description = "地址省")
    @ExcelProperty("地址省")
    private String addressProvince;

    @Schema(description = "交易状态", example = "2")
    @ExcelProperty(value = "交易状态", converter = DictConvert.class)
    @DictFormat("pay_refund_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String refundStatus;

    @Schema(description = "地址市")
    @ExcelProperty("地址市")
    private String addressCity;

    @Schema(description = "激活状态", example = "2")
    @ExcelProperty(value = "激活状态", converter = DictConvert.class)
    @DictFormat("haoka_order_active_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String activeStatus;

    @Schema(description = "地址区")
    @ExcelProperty("地址区")
    private String addressDistrict;

    @Schema(description = "ICCID", example = "3384")
    @ExcelProperty("ICCID")
    private String iccid;

    @Schema(description = "详细地址")
    @ExcelProperty("详细地址")
    private String address;

    @Schema(description = "外部订单编号", example = "3091")
    @ExcelProperty("外部订单编号")
    private String realSourceId;

    @Schema(description = "收件人电话")
    @ExcelProperty("收件人电话")
    private String addressMobile;

    @Schema(description = "图片大小")
    @ExcelProperty("图片大小")
    private Long picSize;

    @Schema(description = "收件人姓名", example = "李四")
    @ExcelProperty("收件人姓名")
    private String addressName;

    @Schema(description = "归属地省")
    @ExcelProperty("归属地省")
    private String regionP;

    @Schema(description = "物流公司ID", example = "29667")
    @ExcelProperty("物流公司ID")
    private Long trackingCompanyId;

    @Schema(description = "归属地市")
    @ExcelProperty("归属地市")
    private String regionC;

    @Schema(description = "物流单号")
    @ExcelProperty("物流单号")
    private String trackingNumber;

    @Schema(description = "供应商", example = "王五")
    @ExcelProperty("供应商")
    private String merchantName;

    @Schema(description = "买家备注", example = "你说的对")
    @ExcelProperty("买家备注")
    private String buyerMemo;

    @Schema(description = "上游状态", example = "1")
    @ExcelProperty("上游状态")
    private String upStatus;

    @Schema(description = "卖家备注", example = "随便")
    @ExcelProperty("卖家备注")
    private String sellerMemo;

    @Schema(description = "上游订单号", example = "27223")
    @ExcelProperty("上游订单号")
    private String upstreamOrderId;

    @Schema(description = "上游订单状态", example = "2")
    private String upstreamOrderStatus;

    @Schema(description = "生产备注", example = "你猜")
    @ExcelProperty("生产备注")
    private String producerMemo;

    @Schema(description = "镇/乡")
    @ExcelProperty("镇/乡")
    private String town;

    @Schema(description = "订单状态", example = "1")
    @ExcelProperty(value = "订单状态", converter = DictConvert.class)
    @DictFormat("haoka_order_status") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long status;

    @Schema(description = "物流公司名称")
    @ExcelProperty("物流公司名称")
    private String trackingCompany;

    @Schema(description = "标旗")
    @ExcelProperty(value = "标旗", converter = DictConvert.class)
    @DictFormat("haoka_order_flag") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long flag;

    @Schema(description = "订单状态名称", example = "张三")
    @ExcelProperty("订单状态名称")
    private String statusName;

    @Schema(description = "预警区域")
    @ExcelProperty("预警区域")
    private String warnArea;

    @Schema(description = "加密收货电话")
    @ExcelProperty("加密收货电话")
    private String encryptAddressMobile;

    @Schema(description = "原因", example = "不对")
    @ExcelProperty("原因")
    private String reason;

    @Schema(description = "加密收货人姓名", example = "张三")
    @ExcelProperty("加密收货人姓名")
    private String encryptAddressName;

    @Schema(description = "加密证件姓名", example = "赵六")
    @ExcelProperty("加密证件姓名")
    private String encryptIdCardName;

    @Schema(description = "加密证件号码")
    @ExcelProperty("加密证件号码")
    private String encryptIdCardNum;

    @Schema(description = "加密详细地址")
    @ExcelProperty("加密详细地址")
    private String encryptAddress;

    @Schema(description = "平台创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("平台创建时间")
    private LocalDateTime createTime;

    /**
     * 订单联系状态码 1未联系 2未接通 3同意 4不同意 5后续跟进 6 有资源再联系
     */
    @Schema(description = "订单联系状态码")
    private Long callStatus;
    /**
     * 身份证人像面
     */
    @Schema(description = "身份证人像面")
    private String font;
    /**
     * 身份证国徽面
     */
    @Schema(description = "身份证国徽面")
    private String backend;
    /**
     * 身份证人脸
     */
    @Schema(description = "身份证人脸")
    private String face;
    /**
     * 店铺ID
     */
    @Schema(description = "店铺ID")
    private String shopId;
    /**
     * 店铺名称
     */
    @Schema(description = "店铺名称")
    private String shopName;
    /**
     * 直播间ID
     */
    @Schema(description = "直播间ID")
    private String roomId;
    /**
     * 直播间名称
     */
    @Schema(description = "直播间名称")
    private String roomName;
    /**
     * 销售归属
     */
    @Schema(description = "销售归属")
    private String salesAttribution;
    /**
     * 销售归属名称
     */
    @Schema(description = "销售归属名称")
    private String salesAttributionName;
    /*
     * 订单金额
     */
    @Schema(description = "订单金额")
    private BigDecimal orderAmount;
    /**
     * 支付金额
     */
    @Schema(description = "支付金额")
    private BigDecimal payAmount;
}
