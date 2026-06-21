package cn.iocoder.yudao.module.shop.dal.dataobject.sale;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 出售订单明细 DO。
 */
@TableName("shop_sale_order_item")
@KeySequence("shop_sale_order_item_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopSaleOrderItemDO extends TenantBaseDO {

    /**
     * 明细编号。
     */
    private Long id;
    /**
     * 订单编号。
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
     * 分类编号快照。
     */
    private Long categoryIdSnapshot;
    /**
     * 分类名称快照。
     */
    private String categoryNameSnapshot;
    /**
     * 商品售价快照。
     */
    private BigDecimal salePriceSnapshot;
    /**
     * 实际付款单价。
     */
    private BigDecimal actualPrice;
    /**
     * 购买数量。
     */
    private Integer count;
    /**
     * 明细实付金额。
     */
    private BigDecimal totalAmount;

}
