package cn.iocoder.yudao.module.report.controller.admin.goview.vo.recycle;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - GoView 回收站彻底删除 Request VO")
@Data
public class GoViewRecyclePurgeReqVO {

    @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "project")
    @NotEmpty
    private String type;

    @Schema(description = "编号列表", requiredMode = Schema.RequiredMode.REQUIRED, example = "[1,2,3]")
    @NotEmpty
    private List<Long> ids;
}
