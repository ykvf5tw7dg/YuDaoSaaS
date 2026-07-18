package cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "管理后台 - GoView 数据源类型信息 Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GoViewDatasourceTypeRespVO {

    @Schema(description = "类型标识", requiredMode = Schema.RequiredMode.REQUIRED, example = "mysql_5_7")
    private String type;

    @Schema(description = "显示名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "MySQL 5.7+")
    private String displayName;

    @Schema(description = "驱动类名", example = "com.mysql.cj.jdbc.Driver")
    private String driverClass;

    @Schema(description = "JDBC URL 模板", example = "jdbc:mysql://{host}:{port}/{database}?useSSL=false")
    private String urlTemplate;

    @Schema(description = "默认端口", example = "3306")
    private Integer defaultPort;
}
