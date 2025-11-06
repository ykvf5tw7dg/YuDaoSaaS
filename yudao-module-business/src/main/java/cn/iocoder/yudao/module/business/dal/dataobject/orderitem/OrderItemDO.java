package cn.iocoder.yudao.module.business.dal.dataobject.orderitem;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 订单条目 DO
 *
 * @author Larry
 */
@TableName("business_order_item")
@KeySequence("business_order_item_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemDO extends BaseDO {

    /**
     * 产品ID
     */
    @TableId
    private Long id;
    /**
     * 系统订单id
     */
    private Long orderId;
    /**
     * 小红书订单ID
     */
    private String tid;
    /**
     * oid
     */
    private String oid;
    /**
     * sku id
     */
    private String skuId;
    /**
     * 标题
     */
    private String title;
    /**
     * 订单退款标签状态
     */
    private Integer orderRefundTagsStatus;
    /**
     * 订单状态
     */
    private String orderStatus;
    /**
     * 订单状态描述
     */
    private String orderStatusDesc;
    /**
     * 产品ID(SPU?)
     */
    private String outerId;
    /**
     * SKU简称
     */
    private String outerSkuId;
    /**
     * SKU价格
     */
    private BigDecimal skuPrice;
    /**
     * SKU属性名称完整描述
     */
    private String skuPropertiesName;
    /**
     * SKU属性名称简短描述
     */
    private String skuShortPropertiesName;
    /**
     * 数量
     */
    private Integer num;
    /**
     * 图片链接
     */
    private String picPath;
    /**
     * 运单号
     */
    private String logisticNo;
    /**
     * 快递公司名
     */
    private String logisticCompany;
    /**
     * 支付金额
     */
    private BigDecimal payment;
    /**
     * 调整价格
     */
    private BigDecimal adjustAmount;


    /**
     * 成本价
     */
    private BigDecimal costPrice;

    /**
     * 结算价
     */
    private BigDecimal settlementPrice;

  
    /**
     * 退款状态
     */
    private String refundStatus;    

    /**
     * 退款状态描述
     */
    private String refundStatusStr;


        /**
     * 系统退款状态
     */ 
    private Integer sysRefundStatus;

    /**
     * 系统结算状态
     */
    private Integer sysSettlementStatus;

}