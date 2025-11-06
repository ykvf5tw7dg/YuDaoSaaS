package cn.iocoder.yudao.module.business.dal.dataobject.settlement;

import lombok.*;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 结算订单关联 DO
 *
 * @author 德鲁艾萌
 */
@TableName("business_settlement_order")
@KeySequence("business_settlement_order_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SettlementOrderDO extends BaseDO {

    /**
     * 结算单id
     */
    @TableId
    private Long id;
    /**
     * 结算单id
     */
    private Long settlementId;
    /**
     * 订单id
     */
    private Long orderId;
    /**
     * 支付金额
     */
    private BigDecimal payPrice;
    /**
     * 结算价格
     */
    private BigDecimal settlementPrice;
    /**
     * 退款金额
     */
    private BigDecimal refundPrice;


    /**
     * 状态（1.正常，2.待退款，3.已退款)
     */
    private Integer status;
}