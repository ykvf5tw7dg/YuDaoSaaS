package cn.iocoder.yudao.module.shop.dal.dataobject.purchase;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 进货明细 DO。
 */
@TableName("shop_purchase_order_item")
@KeySequence("shop_purchase_order_item_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopPurchaseOrderItemDO extends TenantBaseDO {

    /**
     * 明细编号。
     */
    private Long id;
    /**
     * 进货单编号。
     */
    private Long orderId;
    /**
     * 商品编号。
     */
    private Long productId;
    /**
     * 商品名称快照。
     */
    private String productNameSnapshot;
    /**
     * 商品图片快照。
     */
    private String productImageSnapshot;
    /**
     * 进价。
     */
    private BigDecimal purchasePrice;
    /**
     * 进货数量。
     */
    private Integer count;
    /**
     * 明细金额。
     */
    private BigDecimal totalAmount;

}
