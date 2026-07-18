package cn.iocoder.yudao.module.report.controller.admin.goview.map.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 地图 Request VO")
@Data
public class GoViewMapSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "地图名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "中国地图")
    @jakarta.validation.constraints.NotEmpty(message = "地图名称不能为空")
    private String name;

    @Schema(description = "父级地图 ID（0 表示顶级）", example = "0")
    private Long parentId;

    private Integer level;
    private String code;

    @Schema(description = "地图类型", example = "china")
    private String type;

    @Schema(description = "地图配置（JSON）")
    private String config;

    @Schema(description = "地图数据（JSON/GeoJSON）")
    private String data;

    @Schema(description = "备注", example = "全国行政区划")
    private String remark;
}
