package cn.iocoder.yudao.module.shop.dal.dataobject.point;

import cn.iocoder.yudao.framework.tenant.core.db.TenantBaseDO;
import cn.iocoder.yudao.module.shop.enums.point.ShopPointBizTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 会员积分流水 DO。
 */
@TableName("shop_member_point_record")
@KeySequence("shop_member_point_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
public class ShopMemberPointRecordDO extends TenantBaseDO {

    /**
     * 流水编号。
     */
    private Long id;
    /**
     * 会员编号。
     */
    private Long memberId;
    /**
     * 业务类型。
     *
     * 枚举 {@link ShopPointBizTypeEnum}
     */
    private Integer bizType;
    /**
     * 业务编号。
     */
    private String bizId;
    /**
     * 业务单号。
     */
    private String bizNo;
    /**
     * 变动积分，正数增加，负数减少。
     */
    private Integer pointDelta;
    /**
     * 变动后积分。
     */
    private Integer pointAfter;
    /**
     * 变动原因。
     */
    private String reason;
    /**
     * 参与积分计算的实付金额。
     */
    private BigDecimal paidAmount;
    /**
     * 积分规则编号快照。
     */
    private Long ruleId;
    /**
     * 积分规则名称快照。
     */
    private String ruleName;
    /**
     * 积分比例快照。
     */
    private BigDecimal ruleRate;
    /**
     * 舍入方式快照。
     */
    private Integer roundingMode;
    /**
     * 积分规则完整快照 JSON。
     */
    private String ruleSnapshot;
    /**
     * 操作人编号。
     */
    private Long operatorId;

}
