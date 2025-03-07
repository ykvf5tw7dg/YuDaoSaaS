package cn.iocoder.yudao.module.erp.dal.dataobject.product;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 产品分类属性 DO
 *
 * @author Panda
 */
@TableName("erp_product_category_properties")
@KeySequence("erp_product_category_properties_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpProductCategoryPropertiesDO extends BaseDO {

    /**
     * 类别属性编号
     */
    @TableId
    private Long id;
    /**
     * 类别属性id
     */
    private Long productCategoryId;
    /**
     * 是否单数属性
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean ifSingleProperty;
    /**
     * 设备属性英文
     */
    private String productPropertiesEn;
    /**
     * 设备属性中文
     */
    private String productPropertiesCn;
    /**
     * 是否必填
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean ifRequired;
    /**
     * 产品属性分类
     *
     * 枚举 {@link TODO infra_boolean_string 对应的类}
     */
    private Boolean productPropertiesCategory;
    /**
     * 是否允许记录sn
     */
    private Boolean ifSn;

}