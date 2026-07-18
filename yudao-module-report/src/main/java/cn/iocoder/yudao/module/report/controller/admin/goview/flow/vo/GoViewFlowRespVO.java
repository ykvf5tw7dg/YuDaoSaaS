package cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 流程编排 Response VO")
@Data
public class GoViewFlowRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;
    private Long workspaceId;
    private Long categoryId;

    @Schema(description = "流程名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "数据处理流程")
    private String name;

    @Schema(description = "流程内容", example = "{\"nodes\":[]}")
    private String content;

    @Schema(description = "状态", example = "1")
    private Integer status;
    private Integer version;
    private Integer sort;

    @Schema(description = "备注", example = "数据处理流程编排")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
