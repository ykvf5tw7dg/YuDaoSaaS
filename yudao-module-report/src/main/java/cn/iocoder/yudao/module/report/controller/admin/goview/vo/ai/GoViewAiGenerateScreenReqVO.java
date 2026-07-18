package cn.iocoder.yudao.module.report.controller.admin.goview.vo.ai;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - GoView AI 生成大屏 Request VO")
@Data
public class GoViewAiGenerateScreenReqVO {

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1001")
    @NotNull
    private Long workspaceId;

    @Schema(description = "文件夹编号", example = "0")
    private Long folderId;

    @Schema(description = "提示词", requiredMode = Schema.RequiredMode.REQUIRED, example = "生成一个智慧园区运营大屏")
    @NotEmpty
    private String prompt;

    @Schema(description = "行业", example = "智慧党建")
    private String industry;

    @Schema(description = "宽度", example = "1920")
    private Integer width;

    @Schema(description = "高度", example = "1080")
    private Integer height;

    @Schema(description = "主题", example = "dark-blue")
    private String theme;
}
