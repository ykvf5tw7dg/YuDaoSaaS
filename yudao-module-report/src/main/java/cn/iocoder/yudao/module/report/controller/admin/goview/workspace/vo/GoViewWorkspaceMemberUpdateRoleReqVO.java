package cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 工作空间成员更新角色 Request VO")
@Data
public class GoViewWorkspaceMemberUpdateRoleReqVO {

    @Schema(description = "成员编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "成员编号不能为空")
    private Long id;

    @Schema(description = "角色：admin-管理员 editor-编辑者 viewer-查看者", requiredMode = Schema.RequiredMode.REQUIRED, example = "editor")
    @NotEmpty(message = "角色不能为空")
    private String role;

}
