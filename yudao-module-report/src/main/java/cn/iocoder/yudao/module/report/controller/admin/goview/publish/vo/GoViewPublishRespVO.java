package cn.iocoder.yudao.module.report.controller.admin.goview.publish.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 发布记录 Response VO")
@Data
public class GoViewPublishRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long projectId;

    @Schema(description = "预览短码", requiredMode = Schema.RequiredMode.REQUIRED, example = "abc123")
    private String code;

    @Schema(description = "预览地址", example = "https://domain/chart/preview/abc123")
    private String previewUrl;

    @Schema(description = "分享地址", example = "https://domain/share/abc123")
    private String shareUrl;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "发布时间")
    private LocalDateTime publishedAt;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;

    @Schema(description = "是否需要预览密码", requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean hasPassword;
}
