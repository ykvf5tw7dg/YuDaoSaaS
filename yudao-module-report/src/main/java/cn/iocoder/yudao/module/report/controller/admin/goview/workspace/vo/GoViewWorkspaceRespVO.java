package cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 工作空间 Response VO")
@Data
public class GoViewWorkspaceRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "空间名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "产研可视化空间")
    private String name;

    @Schema(description = "空间描述", example = "团队大屏项目")
    private String description;

    @Schema(description = "空间头像")
    private String avatarUrl;

    @Schema(description = "空间主题色")
    private String color;

    @Schema(description = "类型：1-个人空间 2-共享空间", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer type;

    @Schema(description = "拥有者", example = "admin")
    private String owner;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
