package cn.iocoder.yudao.module.business.dal.dataobject.settlement;

import lombok.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;

/**
 * 结算 DO
 *
 * @author 德鲁艾萌
 */
@TableName(value = "business_settlement", autoResultMap = true)
@KeySequence("business_settlement_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SettlementDO extends BaseDO {

    /**
     * 结算单id
     */
    @TableId
    private Long id;
    /**
     * 店铺id
     */
    private Long shopId;
    /**
     * 店铺在线id
     */
    private String shopOnlineId;
    /**
     * 结算日期(结算哪天的订单)
     */
    private LocalDateTime settlementTime;
    /**
     * 结算支付时间
     */
    private LocalDateTime payTime;
    /**
     * 状态(1.已结算, 2.未结算)
     */
    private Integer status;
    /**
     * 总支付金额
     */
    private BigDecimal totalPayPrice;
    /**
     * 总结算价格
     */
    private BigDecimal totalSettlementPrice;


    /**
     * 正常订单子项id
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Long> normalItems;
    /**
     * 退款订单子项id
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<Long> refundItems;

}