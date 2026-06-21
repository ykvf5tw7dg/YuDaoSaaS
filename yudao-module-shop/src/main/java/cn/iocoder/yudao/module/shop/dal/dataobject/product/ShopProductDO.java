package cn.iocoder.yudao.module.shop.dal.dataobject.product;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 商品信息 DO。
 */
@TableName("shop_product")
@KeySequence("shop_product_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopProductDO extends TenantBaseDO {

    /**
     * 商品编号。
     */
    private Long id;
    /**
     * 商品图片地址。
     */
    private String imageUrl;
    /**
     * 商品名称。
     */
    private String name;
    /**
     * 分类编号。
     */
    private Long categoryId;
    /**
     * 售价。
     */
    private BigDecimal salePrice;
    /**
     * 当前库存。
     */
    private Integer stockCount;
    /**
     * 预警库存。
     */
    private Integer warningStockCount;
    /**
     * 状态。
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 排序。
     */
    private Integer sort;
    /**
     * 备注。
     */
    private String remark;

}
