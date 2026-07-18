package cn.iocoder.yudao.module.report.dal.dataobject.goview.record;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * GoView 数据集表
 *
 * 用于管理大屏图表的数据源配置，支持 API、SQL、WebSocket、MQTT 等多种数据接入方式
 *
 * @see <a href="https://www.mtruning.club">avue-data</a>
 */
@TableName(value = "report_go_view_record", autoResultMap = true)
@KeySequence("report_go_view_record_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GoViewRecordDO extends BaseDO {

    /**
     * 编号，数据库自增
     */
    @TableId
    private Long id;
    private Long workspaceId;
    private Long categoryId;
    /**
     * 数据集名称
     */
    private String name;
    /**
     * 数据地址（API URL）
     */
    private String url;
    /**
     * 模块类型（API/SQL/WebSocket/MQTT 等）
     */
    private String dataModule;
    /**
     * 数据类型
     *
     * 0 - Static
     * 1 - API
     * 2 - SQL
     * 3 - WebSocket
     * 3 - WebSocket
     * 4 - Record
     * 5 - Public
     * 6 - MQTT
     * 7 - Parse
     * 8 - Fill
     * 9 - Flow
     * 10 - SSE
     */
    private Integer dataType;
    /** SQL 类型关联的数据库数据源。 */
    private Long datasourceId;
    /**
     * HTTP 请求方法（GET/POST 等）
     */
    private String dataMethod;
    /**
     * 请求头（JSON 格式）
     */
    private String dataHeader;
    /**
     * SQL 语句/数据集内容（加密存储）
     */
    private String dataData;
    /**
     * 数据查询表达式（JSONPath/XPath 等）
     */
    private String dataQuery;
    /**
     * 数据查询类型
     */
    private String dataQueryType;
    /**
     * 数据格式化函数（JavaScript 代码）
     */
    private String dataFormatter;
    /**
     * WebSocket 连接地址
     */
    private String wsUrl;
    /**
     * MQTT 连接地址
     */
    private String mqttUrl;
    /**
     * MQTT 配置（JSON 格式）
     */
    private String mqttConfig;
    /** 统一扩展配置，承载 Fill/Flow/SSE/解析等类型参数。 */
    private String sourceConfig;
    /** 0-停用，1-启用。 */
    private Integer status;
    private Integer sort;
    /**
     * 备注
     */
    private String remark;
}
