package cn.iocoder.yudao.module.business.dal.dataobject.shopproduct;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.KeySequence;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;

@TableName("business_shop_product_sku")
@KeySequence("business_shop_product_sku_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopProductSkuDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;

    /**
     * 店铺ID
     */
    private Long shopId;

    /**
     * 产品在线ID
     */
    private String onlineProductId;


    /**
     * 规格ID
     */
    private String skuId;


    /**
     * 店铺规格
     */
    private String shopSku;


    /**
     * 系统商品ID
     */
    private Long productId;
}
