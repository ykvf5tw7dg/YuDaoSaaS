package cn.iocoder.yudao.module.report.controller.admin.goview.vo.datasource;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 数据源 Response VO")
@Data
public class GoViewDatasourceRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "数据源名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "生产数据库")
    private String name;

    @Schema(description = "JDBC 驱动类名", requiredMode = Schema.RequiredMode.REQUIRED, example = "com.mysql.cj.jdbc.Driver")
    private String driverClass;

    @Schema(description = "JDBC 连接地址", requiredMode = Schema.RequiredMode.REQUIRED, example = "jdbc:mysql://localhost:3306/test")
    private String url;

    @Schema(description = "数据库用户名", example = "root")
    private String username;

    @Schema(description = "备注", example = "主数据库")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
