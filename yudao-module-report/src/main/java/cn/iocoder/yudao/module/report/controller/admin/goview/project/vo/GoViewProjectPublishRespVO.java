package cn.iocoder.yudao.module.report.controller.admin.goview.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 项目发布 Response VO")
@Data
public class GoViewProjectPublishRespVO {

    @Schema(description = "预览地址", example = "https://domain/chart/preview/abc123")
    private String previewUrl;

    @Schema(description = "分享地址", example = "https://domain/share/abc123")
    private String shareUrl;

    @Schema(description = "预览短码", example = "abc123")
    private String code;
}
