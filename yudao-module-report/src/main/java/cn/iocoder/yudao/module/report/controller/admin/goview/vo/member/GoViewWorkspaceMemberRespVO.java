package cn.iocoder.yudao.module.report.controller.admin.goview.vo.member;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 工作空间成员 Response VO")
@Data
public class GoViewWorkspaceMemberRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long workspaceId;

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "admin")
    private String userId;

    @Schema(description = "角色", requiredMode = Schema.RequiredMode.REQUIRED, example = "editor")
    private String role;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
