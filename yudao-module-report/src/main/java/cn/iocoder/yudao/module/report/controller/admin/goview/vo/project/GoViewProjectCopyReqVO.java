package cn.iocoder.yudao.module.report.controller.admin.goview.vo.project;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 项目复制 Request VO")
@Data
public class GoViewProjectCopyReqVO {

    @Schema(description = "项目编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "项目编号不能为空")
    private Long id;

    @Schema(description = "目标工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "目标工作空间不能为空")
    private Long targetWorkspaceId;

    @Schema(description = "目标文件夹编号", example = "0")
    private Long targetFolderId;

    @Schema(description = "新项目名称", example = "项目名称 copy")
    private String name;
}
