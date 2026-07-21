package cn.iocoder.yudao.module.hrm.dal.dataobject.attendance;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.enums.DictTypeConstants;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * HRM 考勤规则 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_attendance_rule")
@KeySequence("hrm_attendance_rule_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmAttendanceRuleDO extends BaseDO {

    /**
     * 考勤规则编号
     */
    @TableId
    private Long id;
    /**
     * 规则名称
     */
    private String name;
    /**
     * 迟到计算方式
     *
     * 字典 {@link DictTypeConstants#HRM_ATTENDANCE_RULE_METHOD}
     */
    private Integer lateRuleMethod;
    /**
     * 迟到扣款金额
     */
    private BigDecimal lateDeductMoney;
    /**
     * 早退计算方式
     *
     * 字典 {@link DictTypeConstants#HRM_ATTENDANCE_RULE_METHOD}
     */
    private Integer earlyRuleMethod;
    /**
     * 早退扣款金额
     */
    private BigDecimal earlyDeductMoney;
    /**
     * 缺卡计算方式
     *
     * 字典 {@link DictTypeConstants#HRM_ATTENDANCE_RULE_METHOD}
     */
    private Integer misscardRuleMethod;
    /**
     * 缺卡扣款金额
     */
    private BigDecimal misscardDeductMoney;
    /**
     * 旷工计算方式
     *
     * 字典 {@link DictTypeConstants#HRM_ATTENDANCE_RULE_METHOD}
     */
    private Integer absenteeismRuleMethod;
    /**
     * 旷工扣款金额
     */
    private BigDecimal absenteeismDeductMoney;
    /**
     * 是否启用个性化扣款上限
     */
    private Boolean personalization;
    /**
     * 迟到扣款分钟数或次数上限
     */
    private Integer lateMinutesOrCounts;
    /**
     * 早退扣款分钟数或次数上限
     */
    private Integer earlyMinutesOrCounts;
    /**
     * 是否默认规则
     */
    private Boolean defaultSetting;

}
