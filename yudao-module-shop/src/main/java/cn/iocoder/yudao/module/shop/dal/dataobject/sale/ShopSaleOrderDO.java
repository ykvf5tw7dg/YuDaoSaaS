package cn.iocoder.yudao.module.shop.dal.dataobject.sale;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.shop.enums.sale.ShopSaleOrderStatusEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 出售订单 DO。
 */
@TableName("shop_sale_order")
@KeySequence("shop_sale_order_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopSaleOrderDO extends TenantBaseDO {

    /**
     * 订单编号。
     */
    private Long id;
    /**
     * 订单号。
     */
    private String no;
    /**
     * 会员编号，无会员时为空。
     */
    private Long memberId;
    /**
     * 会员姓名快照。
     */
    private String memberNameSnapshot;
    /**
     * 会员手机号快照。
     */
    private String memberMobileSnapshot;
    /**
     * 订单状态。
     *
     * 枚举 {@link ShopSaleOrderStatusEnum}
     */
    private Integer status;
    /**
     * 商品原价合计。
     */
    private BigDecimal totalAmount;
    /**
     * 实付金额。
     */
    private BigDecimal paidAmount;
    private BigDecimal paidAdjustmentAmount;
    private String paidAdjustmentReason;
    /**
     * 本单赠送积分。
     */
    private Integer givePoint;
    /**
     * 积分规则快照 JSON。
     */
    private String pointRuleSnapshot;
    /**
     * 下单时间。
     */
    private LocalDateTime orderTime;
    /**
     * 取消时间。
     */
    private LocalDateTime cancelTime;
    /**
     * 取消原因。
     */
    private String cancelReason;
    /**
     * 操作人编号。
     */
    private Long operatorId;
    /**
     * 备注。
     */
    private String remark;

}
