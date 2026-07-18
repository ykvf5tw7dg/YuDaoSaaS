package cn.iocoder.yudao.module.report.dal.dataobject.goview.flow;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 流程编排表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_flow", autoResultMap = true)
@KeySequence("report_go_view_flow_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewFlowDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    private Long workspaceId;
    private Long categoryId;
    /**
     * 流程名称
     */
    private String name;
    /**
     * 流程内容
     */
    private String content;
    /**
     * 状态
     */
    private Integer status;
    private Integer version;
    private Integer sort;
    /**
     * 备注
     */
    private String remark;
}
