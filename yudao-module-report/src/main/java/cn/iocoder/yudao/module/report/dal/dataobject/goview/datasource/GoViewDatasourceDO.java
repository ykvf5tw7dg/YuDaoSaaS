package cn.iocoder.yudao.module.report.dal.dataobject.goview.datasource;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.mybatis.core.type.EncryptTypeHandler;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 数据源配置表
 *
 * 用于管理大屏图表的外部数据源连接，支持各类 JDBC 数据库
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_datasource", autoResultMap = true)
@KeySequence("report_go_view_datasource_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewDatasourceDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    /**
     * 工作空间编号
     */
    private Long workspaceId;
    /**
     * 数据源名称
     */
    private String name;
    /**
     * JDBC 驱动类名（如 com.mysql.cj.jdbc.Driver）
     */
    private String driverClass;
    /**
     * 数据库主机
     */
    private String host;
    /**
     * 数据库端口
     */
    private Integer port;
    /**
     * 数据库名称
     */
    private String databaseName;
    /**
     * JDBC 连接地址
     */
    private String url;
    /**
     * 数据库用户名
     */
    private String username;
    /**
     * 数据库密码（加密存储）
     */
    @TableField(typeHandler = EncryptTypeHandler.class)
    private String password;
    /**
     * 数据库类型标识（如 mysql_5_7、postgresql 等）
     */
    private String dbType;
    /**
     * 数据库结构可视化配置（JSON 格式）
     */
    private String options;
    /**
     * 数据库 DSL 配置（JSON 格式）
     */
    private String dsl;
    /**
     * 排序
     */
    private Integer sort;
    /**
     * 备注
     */
    private String remark;
}
