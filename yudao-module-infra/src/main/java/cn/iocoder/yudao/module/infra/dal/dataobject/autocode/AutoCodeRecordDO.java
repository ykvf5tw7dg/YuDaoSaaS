package cn.iocoder.yudao.module.infra.dal.dataobject.autocode;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * @Author gnomeshgh
 * @Date 2025/9/16
 */
@TableName("infra_auto_code_record")
@KeySequence("infra_auto_code_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AutoCodeRecordDO extends BaseDO
{

    /**
     * 记录ID
     */
    @TableId
    private Long recordId;

    /**
     * 规则ID
     */
    private Long ruleId;

    /**
     * 生成日期时间
     */
    private String genDate;

    /**
     * 最后产生的序号
     */
    private Integer genIndex;

    /**
     * 最后产生的值
     */
    private String lastResult;

    /**
     * 最后产生的流水号
     */
    private Integer lastSerialNo;

    /**
     * 最后传入的参数
     */
    private String lastInputChar;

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
