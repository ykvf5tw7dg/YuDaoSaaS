package cn.iocoder.yudao.module.business.dal.dataobject.shopproduct;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 店铺商品 DO
 *
 * @author 德鲁艾萌
 */
@TableName("business_shop_product")
@KeySequence("business_shop_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShopProductDO extends BaseDO {

    /**
     * 产品ID
     */
    @TableId
    private Long id;
    /**
     * 店铺ID
     */
    private Long shopId;
    /**
     * 产品名称
     */
    private String name;

    /**
     * 产品ID
     */
    private Long productId;
    /**
     * 产品在线ID
     */
    private String onlineProductId;


}