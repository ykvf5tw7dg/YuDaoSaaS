package cn.iocoder.yudao.module.report.controller.admin.goview.vo.publish;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "GoView 公开预览项目 Response VO")
@Data
public class GoViewPublishedProjectRespVO {

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED)
    private String name;

    @Schema(description = "大屏完整配置")
    private String content;

    @Schema(description = "画布宽度")
    private Integer width;

    @Schema(description = "画布高度")
    private Integer height;
}
