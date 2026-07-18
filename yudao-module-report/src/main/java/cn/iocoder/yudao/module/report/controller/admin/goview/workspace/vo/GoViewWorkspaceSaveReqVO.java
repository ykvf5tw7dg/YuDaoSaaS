package cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - GoView 工作空间创建/更新 Request VO")
@Data
public class GoViewWorkspaceSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "空间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "产研可视化空间")
    @NotEmpty(message = "空间名称不能为空")
    private String name;

    @Schema(description = "空间描述", example = "团队大屏项目")
    private String description;

    @Schema(description = "空间头像")
    private String avatarUrl;

    @Schema(description = "空间主题色")
    private String color;
}
