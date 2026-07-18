package cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 文件夹移动 Request VO")
@Data
public class GoViewFolderMoveReqVO {

    @Schema(description = "文件夹编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "文件夹编号不能为空")
    private Long id;

    @Schema(description = "目标工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "目标工作空间不能为空")
    private Long targetWorkspaceId;

    @Schema(description = "目标父文件夹编号", example = "0")
    private Long targetParentId;
}
