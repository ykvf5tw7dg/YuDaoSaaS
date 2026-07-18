package cn.iocoder.yudao.module.report.controller.admin.goview.vo.assets;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 资源 Response VO")
@Data
public class GoViewAssetsRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "资源名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "背景图片")
    private String assetsName;

    @Schema(description = "资源 URL", example = "https://example.com/images/bg.png")
    private String assetsUrl;

    @Schema(description = "资源类型", example = "image")
    private String assetsType;

    @Schema(description = "资源模块", example = "background")
    private String assetsModule;

    @Schema(description = "资源时间", example = "2024-01-01 12:00:00")
    private LocalDateTime assetsTime;

    @Schema(description = "资源大小", example = "2.5MB")
    private String assetsSize;

    @Schema(description = "备注", example = "大屏背景资源")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
