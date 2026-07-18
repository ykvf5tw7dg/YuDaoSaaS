package cn.iocoder.yudao.module.report.controller.admin.goview.project.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;

@Schema(description = "管理后台 - GoView 项目创建 Request VO")
@Data
public class GoViewProjectCreateReqVO {

    @Schema(description = "项目名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "王五")
    @NotEmpty(message = "项目名称不能为空")
    private String name;

    @Schema(description = "工作空间编号", example = "1")
    private Long workspaceId;

    @Schema(description = "文件夹编号", example = "0")
    private Long folderId;

    @Schema(description = "画布宽度", example = "1920")
    private Integer width;

    @Schema(description = "画布高度", example = "1080")
    private Integer height;
}
