package cn.iocoder.yudao.module.shop.dal.dataobject.purchase;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 进货还款记录 DO。
 */
@TableName("shop_purchase_payment_record")
@KeySequence("shop_purchase_payment_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopPurchasePaymentRecordDO extends TenantBaseDO {

    /**
     * 还款记录编号。
     */
    private Long id;
    /**
     * 进货单编号。
     */
    private Long purchaseOrderId;
    /**
     * 供应商编号。
     */
    private Long supplierId;
    /**
     * 还款金额。
     */
    private BigDecimal amount;
    /**
     * 还款时间。
     */
    private LocalDateTime paymentTime;
    /**
     * 还款方式：10 微信，20 支付宝，30 银行卡。
     */
    private Integer paymentMethod;
    /**
     * 操作人编号。
     */
    private Long operatorId;
    /**
     * 备注。
     */
    private String remark;

}
