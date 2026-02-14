package cn.iocoder.yudao.module.infra.dal.dataobject.autocode;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sun.xml.bind.v2.TODO;
import lombok.*;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@TableName("infra_auto_code_part")
@KeySequence("infra_auto_code_part_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AutoCodePartDO extends BaseDO
{

    /**
     * 分段ID
     */
    @TableId
    private Long partId;

    /**
     * 规则ID
     */
    private Long ruleId;

    /**
     * 分段序号
     */
    private Integer partIndex;

    /**
     * 分段类型，INPUTCHAR：输入字符，NOWDATE：当前日期时间，FIXCHAR：固定字符，SERIALNO：流水号
     * <p>
     * 枚举 {@link TODO infra_autocode_parttype 对应的类}
     */
    private String partType;

    /**
     * 分段编号
     */
    private String partCode;

    /**
     * 分段名称
     */
    private String partName;

    /**
     * 分段长度
     */
    private Integer partLength;

    /**
     * 日期格式化
     */
    private String dateFormat;

    /**
     * 输入字符
     */
    private String inputCharacter;

    /**
     * 固定字符
     */
    private String fixCharacter;

    /**
     * 流水号起始值
     */
    private Integer serialStartNo;

    /**
     * 流水号步长
     */
    private Integer serialStep;

    /**
     * 流水号当前值
     */
    private Integer serialNowNo;

    /**
     * 流水号是否循环
     * <p>
     * 枚举 {@link TODO common_status 对应的类}
     */
    private Integer cycleFlag;

    /**
     * 循环方式，YEAR：按年，MONTH：按月，DAY：按天，HOUR：按小时，MINITE：按分钟，OTHER：按传入字符变
     * <p>
     * 枚举 {@link TODO infra_autocode_cyclemethod 对应的类}
     */
    private String cycleMethod;

    /**
     * 备注
     */
    private String remark;

    /**
     * 预留字段1
     */
    private String attr1;

    /**
     * 预留字段2
     */
    private String attr2;

    /**
     * 预留字段3
     */
    private Integer attr3;

    /**
     * 预留字段4
     */
    private Integer attr4;

}

