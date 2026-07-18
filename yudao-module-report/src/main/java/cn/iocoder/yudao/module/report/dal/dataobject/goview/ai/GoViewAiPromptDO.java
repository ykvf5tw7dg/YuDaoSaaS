package cn.iocoder.yudao.module.report.dal.dataobject.goview.ai;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView AI提示词模板表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_ai_prompt", autoResultMap = true)
@KeySequence("report_go_view_ai_prompt_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewAiPromptDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 提示词编码
     */
    private String code;
    /**
     * 提示词标识
     */
    private String idx;
    /**
     * 提示词名称
     */
    private String name;
    /**
     * 提示词模板
     */
    private String temp;
    /**
     * 示例
     */
    private String exam;
    /**
     * 规则
     */
    private String rules;
    /**
     * 占位符
     */
    private String placeholder;
    /**
     * 备注
     */
    private String remark;
}
