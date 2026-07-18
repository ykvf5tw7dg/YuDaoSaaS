package cn.iocoder.yudao.module.report.dal.dataobject.goview.global;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 全局变量表
 *
 * 用于存储大屏项目中可跨组件引用的全局变量，支持多种变量类型
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_global", autoResultMap = true)
@KeySequence("report_go_view_global_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewGlobalDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /** 工作空间编号 */
    private Long workspaceId;
    /**
     * 变量名
     */
    private String name;
    /**
     * 变量值（支持文本、JSON 等格式）
     */
    private String value;
    /**
     * 变量类型（string/number/boolean/json 等）
     */
    private String varType;
    /**
     * 备注
     */
    private String remark;
}
