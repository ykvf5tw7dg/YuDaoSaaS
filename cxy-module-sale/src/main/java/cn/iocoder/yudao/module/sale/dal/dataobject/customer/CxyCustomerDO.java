package cn.iocoder.yudao.module.sale.dal.dataobject.customer;

import lombok.*;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * 订单 DO
 *
 * @author 芋道源码
 */
@TableName("cxy_customer")
@KeySequence("cxy_customer_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CxyCustomerDO extends BaseDO {

    /**
     * 集团编号
     */
    @TableId
    private Long id;
    /**
     * 集团名称
     */
    private String name;
    /**
     * 集团等级
     */
    private Integer tier;
    /**
     * 行业
     */
    private Integer industry;

}
