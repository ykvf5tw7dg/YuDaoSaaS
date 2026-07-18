package cn.iocoder.yudao.module.report.dal.dataobject.goview.version;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 版本历史表
 *
 * 用于保存大屏项目的编辑快照，支持版本回滚
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_version", autoResultMap = true)
@KeySequence("report_go_view_version_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewVersionDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 大屏项目 ID（关联 report_go_view_project）
     */
    private Long projectId;
    /**
     * 快照数据（完整的 content JSON，包含 detail + component）
     */
    private String data;
    /**
     * 版本号（如 v1.0.0）
     */
    private String versionNo;
    /**
     * 版本备注
     */
    private String remark;
}
