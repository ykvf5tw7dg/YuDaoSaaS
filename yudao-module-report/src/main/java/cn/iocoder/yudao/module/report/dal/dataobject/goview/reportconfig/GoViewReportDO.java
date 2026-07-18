package cn.iocoder.yudao.module.report.dal.dataobject.goview.reportconfig;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 报表配置表
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_report", autoResultMap = true)
@KeySequence("report_go_view_report_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewReportDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 报表名称
     */
    private String name;
    /**
     * 报表类型
     */
    private String type;
    /**
     * 报表配置（JSON）
     */
    private String options;
    /**
     * 备注
     */
    private String remark;
}
