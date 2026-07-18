package cn.iocoder.yudao.module.report.controller.admin.goview.folder.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 文件夹 Response VO")
@Data
public class GoViewFolderRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long workspaceId;

    @Schema(description = "父文件夹编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Long parentId;

    @Schema(description = "文件夹名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "项目文件夹")
    private String name;

    @Schema(description = "文件夹封面/图标")
    private String iconUrl;

    @Schema(description = "排序", example = "0")
    private Integer sort;

    @Schema(description = "文件夹内直属项目与直属子文件夹数量", example = "3")
    private Long itemCount;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
