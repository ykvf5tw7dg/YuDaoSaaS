package cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo;

import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 数据源 Response VO")
@Data
public class GoViewDatasourceRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("数据源编号")
    private Long id;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "数据源名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "生产数据库")
    @ExcelProperty("数据源名称")
    private String name;

    @Schema(description = "数据库类型标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "mysql_5_7")
    @ExcelProperty("数据库类型")
    private String dbType;

    @Schema(description = "JDBC 驱动类名", requiredMode = Schema.RequiredMode.REQUIRED, example = "com.mysql.cj.jdbc.Driver")
    @ExcelProperty("驱动类名")
    private String driverClass;

    @Schema(description = "数据库主机", example = "127.0.0.1")
    private String host;

    @Schema(description = "数据库端口", example = "3306")
    private Integer port;

    @Schema(description = "数据库名称", example = "system-pro")
    private String databaseName;

    @Schema(description = "JDBC 连接地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "jdbc:mysql://localhost:3306/test")
    @ExcelProperty("连接地址")
    private String url;

    @Schema(description = "数据库用户名", example = "root")
    @ExcelProperty("用户名")
    private String username;

    @Schema(description = "数据库结构可视化配置（JSON）")
    private String options;

    @Schema(description = "数据库 DSL 配置（JSON）")
    private String dsl;

    @Schema(description = "备注", example = "主数据库")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
}
