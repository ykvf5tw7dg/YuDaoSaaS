package cn.iocoder.yudao.module.report.controller.admin.goview.ai.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView AI 会话 Response VO")
@Data
public class GoViewAiSessionRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1001")
    private Long workspaceId;

    @Schema(description = "项目编号", example = "1")
    private Long projectId;

    @Schema(description = "标题", example = "智慧园区运营大屏")
    private String title;

    @Schema(description = "提示词", requiredMode = Schema.RequiredMode.REQUIRED, example = "生成一个智慧园区运营大屏")
    private String prompt;

    @Schema(description = "结果内容")
    private String resultContent;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "错误信息")
    private String errorMsg;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
