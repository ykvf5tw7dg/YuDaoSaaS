package cn.iocoder.yudao.module.business.dal.dataobject.product;

import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.*;
import java.math.BigDecimal;
import java.util.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 产品管理 DO
 *
 * @author 德鲁艾萌
 */
@TableName(value = "business_product", autoResultMap = true)
@KeySequence("business_product_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDO extends BaseDO {

    /**
     * 产品ID
     */
    @TableId
    private Long id;

    /**
     * 产品分类ID
     */
    private Long type;

    /**
     * 产品名称
     */
    private String name;
    /**
     * 别名
     */
    private String aliasName;
    /**
     * 名称hash
     */
    private String hash;
    /**
     * 日记图片
     */
    @TableField(typeHandler = JacksonTypeHandler.class)
    private List<String> noteImages;
    /**
     * 状态
     */
    private Integer status;

    /**
     * 成本价
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal costPrice;
    /**
     * 结算价
     */
    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private BigDecimal settlementPrice;
    /**
     * 17商品属性
     */
    private String attrs;
}