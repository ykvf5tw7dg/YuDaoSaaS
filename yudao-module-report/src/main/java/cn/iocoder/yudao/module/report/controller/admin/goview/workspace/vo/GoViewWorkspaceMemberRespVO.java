package cn.iocoder.yudao.module.report.controller.admin.goview.workspace.vo;

import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 工作空间成员 Response VO")
@Data
public class GoViewWorkspaceMemberRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("成员编号")
    private Long id;

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("工作空间编号")
    private Long workspaceId;

    @Schema(description = "用户编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "admin")
    @ExcelProperty("用户编号")
    private String userId;

    @Schema(description = "角色", requiredMode = Schema.RequiredMode.REQUIRED, example = "editor")
    @ExcelProperty("角色")
    private String role;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
}
