package cn.iocoder.yudao.module.report.controller.admin.goview.vo.component;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 自定义组件 Response VO")
@Data
public class GoViewComponentRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "组件名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "柱状图")
    private String name;

    @Schema(description = "组件内容", example = "{\"type\":\"bar\"}")
    private String content;

    @Schema(description = "组件图片", example = "https://example.com/img.png")
    private String img;

    @Schema(description = "组件类型", example = "1")
    private Integer type;

    @Schema(description = "是否公开", example = "true")
    private Boolean isPublic;

    @Schema(description = "备注", example = "自定义柱状图组件")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
