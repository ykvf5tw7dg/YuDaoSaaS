package cn.iocoder.yudao.module.shop.dal.dataobject.purchase;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.shop.enums.purchase.ShopPurchaseOrderStatusEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 进货记录 DO。
 */
@TableName("shop_purchase_order")
@KeySequence("shop_purchase_order_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopPurchaseOrderDO extends TenantBaseDO {

    /**
     * 进货单编号。
     */
    private Long id;
    /**
     * 进货单号。
     */
    private String no;
    /**
     * 供应商编号。
     */
    private Long supplierId;
    /**
     * 供应商名称快照。
     */
    private String supplierNameSnapshot;
    /**
     * 供应商负责人姓名快照。
     */
    private String supplierContactNameSnapshot;
    /**
     * 供应商电话快照。
     */
    private String supplierPhoneSnapshot;
    /**
     * 供应商地址快照。
     */
    private String supplierAddressSnapshot;
    /**
     * 进货单状态。
     *
     * 枚举 {@link ShopPurchaseOrderStatusEnum}
     */
    private Integer status;
    /**
     * 进货时间。
     */
    private LocalDateTime purchaseTime;
    /**
     * 进货总金额。
     */
    private BigDecimal totalAmount;
    /**
     * 已付金额。
     */
    private BigDecimal paidAmount;
    /**
     * 欠款金额。
     */
    private BigDecimal debtAmount;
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
