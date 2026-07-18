package cn.iocoder.yudao.module.report.controller.admin.goview.vo.folder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Schema(description = "管理后台 - GoView 文件夹重命名 Request VO")
@Data
public class GoViewFolderRenameReqVO {

    @Schema(description = "文件夹编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "文件夹编号不能为空")
    private Long id;

    @Schema(description = "文件夹名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "新名称")
    @NotEmpty(message = "文件夹名称不能为空")
    private String name;
}
