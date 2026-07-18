package cn.iocoder.yudao.module.report.controller.admin.goview.datasource.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - GoView 数据源结构 Response VO")
@Data
public class GoViewDatasourceSchemaRespVO {

    @Schema(description = "数据表列表")
    private List<TableSchema> tables;

    @Data
    public static class TableSchema {

        @Schema(description = "表名", example = "system_user")
        private String name;

        @Schema(description = "显示名", example = "用户表")
        private String alias;

        @Schema(description = "表描述")
        private String comment;

        @Schema(description = "字段列表")
        private List<FieldSchema> fields;
    }

    @Data
    public static class FieldSchema {

        @Schema(description = "字段名", example = "id")
        private String name;

        @Schema(description = "显示名", example = "编号")
        private String label;

        @Schema(description = "字段类型", example = "bigint")
        private String type;

        @Schema(description = "字段描述")
        private String comment;

        @Schema(description = "是否主键")
        private Boolean primaryKey;

        @Schema(description = "是否允许为空")
        private Boolean nullable;
    }
}
