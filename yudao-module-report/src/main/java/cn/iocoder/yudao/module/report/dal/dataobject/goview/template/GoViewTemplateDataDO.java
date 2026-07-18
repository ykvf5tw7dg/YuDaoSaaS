package cn.iocoder.yudao.module.report.dal.dataobject.goview.template;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 模板数据表
 *
 * 存储模板关联的大屏完整配置数据（detail + component JSON）
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_template_data", autoResultMap = true)
@KeySequence("report_go_view_template_data_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewTemplateDataDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 模板 ID（关联 report_go_view_template）
     */
    private Long templateId;
    /**
     * 数据名称
     */
    private String name;
    /**
     * 大屏配置数据（detail + component JSON，完整的大屏内容）
     */
    private String content;
    /**
     * 备注
     */
    private String remark;
}
