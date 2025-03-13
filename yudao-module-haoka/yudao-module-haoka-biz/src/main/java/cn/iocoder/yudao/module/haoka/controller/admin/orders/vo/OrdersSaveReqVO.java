package cn.iocoder.yudao.module.haoka.controller.admin.orders.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "管理后台 - 订单新增/修改 Request VO")
@Data
public class OrdersSaveReqVO {

    @Schema(description = "订单ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "5205")
    private Long id;

    @Schema(description = "生产商ID", example = "15511")
    private Long producerId;

    @Schema(description = "商品名称", example = "张三")
    private String supplierProductName;

    @Schema(description = "商品编码")
    private String supplierProductSku;

    @Schema(description = "外部订单编号", example = "2357")
    private String sourceId;

    @Schema(description = "外部SKU")
    private String sourceSku;

    @Schema(description = "分享ID", example = "26263")
    private Long shareId;

    @Schema(description = "订单来源")
    private String source;

    @Schema(description = "用户ID", example = "31769")
    private Long userId;

    @Schema(description = "产品ID", example = "24383")
    private Long productId;

    @Schema(description = "在售商品ID")
    private Long onSaleProductId;

    @Schema(description = "上游接口ID")
    private Long superiorApiId;

    @Schema(description = "产品上游接口配置ID")
    private Long superiorProductConfigId;

    @Schema(description = "产品编码")
    private String productSku;

    @Schema(description = "用户下单时间")
    private LocalDateTime orderedAt;

    @Schema(description = "购买号码")
    private String planMobile;

    @Schema(description = "生产时间")
    private LocalDateTime producedAt;

    @Schema(description = "生产号码")
    private String planMobileProduced;

    @Schema(description = "发货时间")
    private LocalDateTime deliveredAt;

    @Schema(description = "证件姓名", example = "李四")
    private String idCardName;

    @Schema(description = "激活时间")
    private LocalDateTime activatedAt;

    @Schema(description = "身份证号")
    private String idCardNum;

    @Schema(description = "充值时间")
    private LocalDateTime rechargedAt;

    @Schema(description = "地址省编码")
    private String addressProvinceCode;

    @Schema(description = "卖家备注", example = "你猜")
    private String memo;

    @Schema(description = "地址市编码")
    private String addressCityCode;

    @Schema(description = "数量")
    private String amount;

    @Schema(description = "地址区编码")
    private String addressDistrictCode;

    @Schema(description = "状态变更时间")
    private LocalDateTime statusUpdatedAt;

    @Schema(description = "地址省")
    private String addressProvince;

    @Schema(description = "交易状态", example = "2")
    private String refundStatus;

    @Schema(description = "地址市")
    private String addressCity;

    @Schema(description = "激活状态", example = "2")
    private String activeStatus;

    @Schema(description = "地址区")
    private String addressDistrict;

    @Schema(description = "ICCID", example = "3384")
    private String iccid;

    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "外部订单编号", example = "3091")
    private String realSourceId;

    @Schema(description = "收件人电话")
    private String addressMobile;

    @Schema(description = "图片大小")
    private Long picSize;

    @Schema(description = "收件人姓名", example = "李四")
    private String addressName;

    @Schema(description = "归属地省")
    private String regionP;

    @Schema(description = "物流公司ID", example = "29667")
    private Long trackingCompanyId;

    @Schema(description = "归属地市")
    private String regionC;

    @Schema(description = "物流单号")
    private String trackingNumber;

    @Schema(description = "供应商", example = "王五")
    private String merchantName;

    @Schema(description = "买家备注", example = "你说的对")
    private String buyerMemo;

    @Schema(description = "上游状态", example = "1")
    private String upStatus;

    @Schema(description = "卖家备注", example = "随便")
    private String sellerMemo;

    @Schema(description = "上游订单号", example = "27223")
    private String upstreamOrderId;

    @Schema(description = "生产备注", example = "你猜")
    private String producerMemo;

    @Schema(description = "镇/乡")
    private String town;

    @Schema(description = "订单状态", example = "1")
    private Long status;

    @Schema(description = "物流公司名称")
    private String trackingCompany;

    @Schema(description = "标旗")
    private Long flag;

    @Schema(description = "订单状态名称", example = "张三")
    private String statusName;

    @Schema(description = "预警区域")
    private String warnArea;

    @Schema(description = "加密收货电话")
    private String encryptAddressMobile;

    @Schema(description = "原因", example = "不对")
    private String reason;

    @Schema(description = "加密收货人姓名", example = "张三")
    private String encryptAddressName;

    @Schema(description = "加密证件姓名", example = "赵六")
    private String encryptIdCardName;

    @Schema(description = "加密证件号码")
    private String encryptIdCardNum;

    @Schema(description = "加密详细地址")
    private String encryptAddress;
    @Schema(description = "身份证人像面")
    private String font;
    @Schema(description = "身份证国徽面")
    private String backend;
    @Schema(description = "身份证人脸")
    private String face;
    @Schema(description = "订单联系状态码")
    private Long callStatus;
    /**
     * 生产方式 1 手动生产  2自动生产
     */
    @Schema(description = "生产方式")
    private Integer autoType;
    /**
     * 请求参数
     */
    @Schema(description = "请求参数")
    private String orderCreateRequest;
    /**
     * 返回参数
     */
    @Schema(description = "返回参数")
    private String orderCreateResponse;
    /**
     * 是否加急 0或空 不加急  1 加急
     */
    @Schema(description = "是否加急")
    private Integer isUrgent;

    /**
     * 上游订单状态（生产异常 -430 开卡失败-460 提交异常 0 开卡中470  待发货500 已发货550 已激活700）
     */
    @Schema(description = "上游订单状态")
    private Integer upstreamOrderStatus;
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
