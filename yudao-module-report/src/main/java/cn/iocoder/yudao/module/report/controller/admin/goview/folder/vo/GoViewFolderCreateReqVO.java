package cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 文件夹创建 Request VO")
@Data
public class GoViewFolderCreateReqVO {

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "工作空间编号不能为空")
    private Long workspaceId;

    @Schema(description = "父文件夹编号（0 表示根目录）", example = "0")
    private Long parentId;

    @Schema(description = "文件夹名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "项目文件夹")
    @NotEmpty(message = "文件夹名称不能为空")
    private String name;

    @Schema(description = "文件夹封面/图标")
    private String iconUrl;
}
