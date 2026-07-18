package cn.iocoder.yudao.module.report.controller.admin.goview.recycle.vo;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "管理后台 - GoView 回收站分页 Request VO")
@Data
@EqualsAndHashCode(callSuper = true)
public class GoViewRecyclePageReqVO extends PageParam {

    @Schema(description = "工作空间编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1001")
    private Long workspaceId;

    @Schema(description = "类型", example = "project")
    private String type;
}
