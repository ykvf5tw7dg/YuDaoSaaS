package cn.iocoder.yudao.module.report.dal.dataobject.goview.fill;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/** GoView 数据填报定义表。 */
@TableName(value = "report_go_view_fill", autoResultMap = true)
@KeySequence("report_go_view_fill_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewFillDO extends BaseDO {

    @TableId
    private Long id;
    private Long workspaceId;
    private Long categoryId;
    private String name;
    /** Avue Crud/Form 配置 JSON。 */
    private String options;
    /** 0-停用，1-启用。 */
    private Integer status;
    private Integer sort;
    private String remark;
}
