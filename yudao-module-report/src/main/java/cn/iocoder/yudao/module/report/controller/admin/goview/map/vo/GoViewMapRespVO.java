package cn.iocoder.yudao.module.report.controller.admin.goview.map.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 地图 Response VO")
@Data
public class GoViewMapRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "地图名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "中国地图")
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

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
