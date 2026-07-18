package cn.iocoder.yudao.module.report.controller.admin.goview.data.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - GoView 使用 SQL 查询数据 Request VO")
@Data
public class GoViewDataGetBySqlReqVO {

    @Schema(description = "GoView 数据源编号；为空时查询系统默认数据源")
    private Long datasourceId;

    @Schema(description = "SQL 语句", requiredMode = Schema.RequiredMode.REQUIRED, example = "SELECT * FROM user")
    @NotEmpty(message = "SQL 语句不能为空")
    private String sql;

    @Schema(description = "最大返回行数", example = "1000")
    private Integer maxRows;

}
