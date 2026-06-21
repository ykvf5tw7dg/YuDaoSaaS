package cn.iocoder.yudao.module.shop.dal.dataobject.point;

import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 积分规则 DO。
 */
@TableName("shop_point_rule")
@KeySequence("shop_point_rule_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopPointRuleDO extends TenantBaseDO {

    /**
     * 规则编号。
     */
    private Long id;
    /**
     * 规则名称。
     */
    private String name;
    /**
     * 积分比例，例如每 1 元获得多少积分。
     */
    private BigDecimal rate;
    /**
     * 舍入方式：10 向下取整，20 四舍五入，30 向上取整。
     */
    private Integer roundingMode;
    /**
     * 状态。
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;
    /**
     * 生效开始时间。
     */
    private LocalDateTime effectiveStartTime;
    /**
     * 生效结束时间。
     */
    private LocalDateTime effectiveEndTime;
    /**
     * 备注。
     */
    private String remark;

}
