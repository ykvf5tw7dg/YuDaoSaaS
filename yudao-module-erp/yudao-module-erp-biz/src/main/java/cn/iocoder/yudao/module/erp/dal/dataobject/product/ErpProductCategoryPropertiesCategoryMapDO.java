package cn.iocoder.yudao.module.erp.dal.dataobject.product;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 产品分类属性绑定 DO
 *
 * @author 管理员
 */
@TableName("erp_product_category_properties_category_map")
@KeySequence("erp_product_category_properties_category_map_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpProductCategoryPropertiesCategoryMapDO extends BaseDO {

    /**
     * 编号
     */
    @TableId
    private Long id;
    /**
     * 类别属性
     */
    private Long productCategoryPropertiesId;
    /**
     * 产品分类
     */
    private Long productCategoryId;
    /**
     * 类别属性值
     */
    private String productCategoryPropertiesValue;

}