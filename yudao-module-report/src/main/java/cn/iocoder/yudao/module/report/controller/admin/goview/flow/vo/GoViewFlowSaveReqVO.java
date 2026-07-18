package cn.iocoder.yudao.module.report.controller.admin.goview.flow.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 流程编排 Request VO")
@Data
public class GoViewFlowSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;
    private Long workspaceId;
    private Long categoryId;

    @Schema(description = "流程名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "数据处理流程")
    @jakarta.validation.constraints.NotEmpty(message = "流程名称不能为空")
    private String name;

    @Schema(description = "流程内容", example = "{\"nodes\":[]}")
    private String content;

    @Schema(description = "状态", example = "1")
    private Integer status;
    private Integer version;
    private Integer sort;

    @Schema(description = "备注", example = "数据处理流程编排")
    private String remark;
}
