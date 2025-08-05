package cn.iocoder.yudao.module.business.dal.dataobject.order;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 订单 DO
 *
 * @author Larry
 */
@TableName("business_order")
@KeySequence("business_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDO extends BaseDO {

    /**
     * 产品ID
     */
    @TableId
    private Long id;
    /**
     * 用户id
     */
    private String buyerOpenId;
    /**
     * 店铺ID
     */
    private String platformId;
    /**
     * 小红书订单ID
     */
    private String tid;
    /**
     * 订单状态
     */
    private String status;
    /**
     * 状态描述
     */
    private String statusDesc;
    /**
     * 支付时间
     */
    private LocalDateTime payTime;
    /**
     * 支付金额
     */
    private BigDecimal payment;
    /**
     * 销售价格
     */
    private BigDecimal sellerPrice;
    /**
     * 总价
     */
    private BigDecimal totalFee;
    /**
     * 优惠金额
     */
    private Long totalPromotionAmount;
    /**
     * 运单信息
     */
    private String logisticsInfoList;
    /**
     * 收货人城市
     */
    private String receiverCity;
    /**
     * 收货人区县
     */
    private String receiverDistrict;
    /**
     * 收货人省份/州
     */
    private String receiverState;
    /**
     * 创建时间
     */
    private LocalDateTime created;
    /**
     * 结束时间
     */
    private LocalDateTime endTime;


}