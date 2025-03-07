package cn.iocoder.yudao.module.erp.dal.dataobject.product;

import lombok.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * ERP 产品分类故障 DO
 *
 * @author Panda
 */
@TableName("erp_product_category_fault")
@KeySequence("erp_product_category_fault_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErpProductCategoryFaultDO extends BaseDO {

    /**
     * 类别故障编号
     */
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    /**
     * 类别id
     */
    private Long productCategoryId;
    /**
     * 故障部位
     *
     * 枚举 {@link TODO erp_product_fault_part 对应的类}
     */
    private String productFaultPart;
    /**
     * 具体故障
     */
    private String productFault;
    /**
     * 影响销售
     */
    private Boolean ifAffectSale;
    /**
     * 影响销售%
     */
    private String affectSalePercentage;
    /**
     * 影响销售金额
     */
    private BigDecimal affectSaleMoney;
    /**
     * 影响回收
     */
    private Boolean ifAffectRecycle;
    /**
     * 影响回收%
     */
    private String affectRecyclePercentage;
    /**
     * 影响回收金额
     */
    private BigDecimal affectRecycleMoney;

}