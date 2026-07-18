package cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 工作空间成员添加/更新 Request VO")
@Data
public class GoViewWorkspaceMemberSaveReqVO {

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "工作空间编号不能为空")
    private Long workspaceId;

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "admin")
    @NotEmpty(message = "用户编号不能为空")
    private String userId;

    @Schema(description = "角色：owner-拥有者 admin-管理员 editor-编辑者 viewer-查看者", requiredMode = Schema.RequiredMode.REQUIRED, example = "editor")
    @NotEmpty(message = "角色不能为空")
    private String role;
}
