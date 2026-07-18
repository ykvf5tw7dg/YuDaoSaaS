package cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 数据源 Request VO")
@Data
public class GoViewDatasourceSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "数据源名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "生产数据库")
    @jakarta.validation.constraints.NotEmpty(message = "数据源名称不能为空")
    private String name;

    @Schema(description = "数据库类型标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "mysql_5_7")
    @jakarta.validation.constraints.NotEmpty(message = "数据库类型不能为空")
    private String dbType;

    @Schema(description = "JDBC 驱动类名", requiredMode = Schema.RequiredMode.REQUIRED, example = "com.mysql.cj.jdbc.Driver")
    @jakarta.validation.constraints.NotEmpty(message = "驱动类名不能为空")
    private String driverClass;

    @Schema(description = "数据库主机", example = "127.0.0.1")
    private String host;

    @Schema(description = "数据库端口", example = "3306")
    private Integer port;

    @Schema(description = "数据库名称", example = "system-pro")
    private String databaseName;

    @Schema(description = "JDBC 连接地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "jdbc:mysql://localhost:3306/test")
    @jakarta.validation.constraints.NotEmpty(message = "连接地址不能为空")
    private String url;

    @Schema(description = "数据库用户名", example = "root")
    private String username;

    @Schema(description = "数据库密码（加密存储）", example = "123456")
    private String password;

    @Schema(description = "数据库结构可视化配置（JSON）")
    private String options;

    @Schema(description = "数据库 DSL 配置（JSON）")
    private String dsl;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "备注", example = "主数据库")
    private String remark;
}
