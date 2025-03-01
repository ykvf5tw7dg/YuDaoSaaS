package cn.iocoder.yudao.module.haoka.dal.dataobject.orders;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 订单 DO
 *
 * @author xiongxiong
 */
@TableName("haoka_orders")
@KeySequence("haoka_orders_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrdersDO extends BaseDO {

    /**
     * 订单ID
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    /**
     * 生产商ID
     */
    private Long producerId;
    /**
     * 商品名称
     */
    private String supplierProductName;
    /**
     * 商品编码
     */
    private String supplierProductSku;
    /**
     * 外部订单编号
     */
    private String sourceId;
    /**
     * 外部SKU
     */
    private String sourceSku;
    /**
     * 分享ID
     */
    private Long shareId;
    /**
     * 订单来源
     * <p>
     * 枚举 {@link TODO haoka_order_channel 对应的类}
     */
    private String source;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 产品ID
     */
    private Long productId;
    /**
     * 在售商品ID
     */
    private Long onSaleProductId;
    /**
     * 上游接口ID
     */
    private Long superiorApiId;
    /**
     * 产品上游接口配置ID
     */
    private Long superiorProductConfigId;
    /**
     * 产品编码
     */
    private String productSku;
    /**
     * 用户下单时间
     */
    private LocalDateTime orderedAt;
    /**
     * 购买号码
     */
    private String planMobile;
    /**
     * 生产时间
     */
    private LocalDateTime producedAt;
    /**
     * 生产号码
     */
    private String planMobileProduced;
    /**
     * 发货时间
     */
    private LocalDateTime deliveredAt;
    /**
     * 证件姓名
     */
    private String idCardName;
    /**
     * 激活时间
     */
    private LocalDateTime activatedAt;
    /**
     * 身份证号
     */
    private String idCardNum;
    /**
     * 充值时间
     */
    private LocalDateTime rechargedAt;
    /**
     * 地址省编码
     */
    private String addressProvinceCode;
    /**
     * 卖家备注
     */
    private String memo;
    /**
     * 地址市编码
     */
    private String addressCityCode;
    /**
     * 数量
     */
    private String amount;
    /**
     * 地址区编码
     */
    private String addressDistrictCode;
    /**
     * 状态变更时间
     */
    private LocalDateTime statusUpdatedAt;
    /**
     * 地址省
     */
    private String addressProvince;
    /**
     * 交易状态
     * <p>
     * 枚举 {@link TODO pay_refund_status 对应的类}
     */
    private String refundStatus;
    /**
     * 地址市
     */
    private String addressCity;
    /**
     * 激活状态
     * <p>
     * 枚举 {@link TODO haoka_order_active_status 对应的类}
     */
    private String activeStatus;
    /**
     * 地址区
     */
    private String addressDistrict;
    /**
     * ICCID
     */
    private String iccid;
    /**
     * 详细地址
     */
    private String address;
    /**
     * 外部订单编号
     */
    private String realSourceId;
    /**
     * 收件人电话
     */
    private String addressMobile;
    /**
     * 图片大小
     */
    private Long picSize;
    /**
     * 收件人姓名
     */
    private String addressName;
    /**
     * 归属地省
     */
    private String regionP;
    /**
     * 物流公司ID
     */
    private Long trackingCompanyId;
    /**
     * 归属地市
     */
    private String regionC;
    /**
     * 物流单号
     */
    private String trackingNumber;
    /**
     * 供应商
     */
    private String merchantName;
    /**
     * 买家备注
     */
    private String buyerMemo;
    /**
     * 上游状态
     */
    private String upStatus;
    /**
     * 卖家备注
     */
    private String sellerMemo;
    /**
     * 上游订单号
     */
    private String upstreamOrderId;
    /**
     * 上游订单状态（-430 生产异常 -460 提交异常 0 开卡中470  待发货500 已发货550 已激活700）
     */
    private Integer upstreamOrderStatus;
    /**
     * 生产备注
     */
    private String producerMemo;
    /**
     * 镇/乡
     */
    private String town;
    /**
     * 订单状态
     * <p>
     * 枚举 {@link TODO haoka_order_status 对应的类}
     */
    private Long status;
    /**
     * 物流公司名称
     */
    private String trackingCompany;
    /**
     * 标旗
     * <p>
     * 枚举 {@link TODO haoka_order_flag 对应的类}
     */
    private Long flag;
    /**
     * 订单状态名称
     */
    private String statusName;
    /**
     * 预警区域
     */
    private String warnArea;
    /**
     * 加密收货电话
     */
    private String encryptAddressMobile;
    /**
     * 原因
     */
    private String reason;
    /**
     * 加密收货人姓名
     */
    private String encryptAddressName;
    /**
     * 加密证件姓名
     */
    private String encryptIdCardName;
    /**
     * 加密证件号码
     */
    private String encryptIdCardNum;
    /**
     * 加密详细地址
     */
    private String encryptAddress;
    /**
     * 订单联系状态码 1未联系 2未接通 3同意 4不同意 5后续跟进 6 有资源再联系
     */
    private Long callStatus;
    /**
     * 身份证人像面
     */
    private String font;
    /**
     * 身份证国徽面
     */
    private String backend;
    /**
     * 身份证人脸
     */
    private String face;
    /**
     * 生产方式 1 手动生产  2自动生产
     */
    private Integer autoType;
    /**
     * 请求参数
     */
    private String orderCreateRequest;
    /**
     * 返回参数
     */
    private String orderCreateResponse;
    /**
     * 是否加急 0或空 不加急  1 加急
     */
    private Integer isUrgent;
    /**
     * 店铺ID
     */
    private String shopId;
    /**
     * 店铺名称
     */
    private String shopName;
    /**
     * 直播间ID
     */
    private String roomId;
    /**
     * 直播间名称
     */
    private String roomName;
    /**
     * 销售归属
     */
    private String salesAttribution;
    /**
     * 销售归属名称
     */
    private String salesAttributionName;
    /*
     * 订单金额
     */
    private BigDecimal orderAmount;
    /**
     * 支付金额
     */
    private BigDecimal payAmount;

}
