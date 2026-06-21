package cn.iocoder.yudao.module.shop.dal.dataobject.product;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Shop 商品库存流水 DO。
 */
@TableName("shop_stock_record")
@KeySequence("shop_stock_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopStockRecordDO extends TenantBaseDO {

    private Long id;
    private Long productId;
    private String productNameSnapshot;
    private Integer bizType;
    private String bizId;
    private String bizNo;
    private Integer stockDelta;
    private Integer stockBefore;
    private Integer stockAfter;
    private Long operatorId;
    private String remark;

}
