package cn.iocoder.yudao.module.report.controller.admin.goview.vo.templatedata;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 模板数据 Request VO")
@Data
public class GoViewTemplateDataSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "模板 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @jakarta.validation.constraints.NotNull(message = "模板 ID 不能为空")
    private Long templateId;

    @Schema(description = "数据名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "模板配置数据 v1")
    @jakarta.validation.constraints.NotEmpty(message = "数据名称不能为空")
    private String name;

    @Schema(description = "大屏配置数据（detail + component JSON）")
    private String content;

    @Schema(description = "备注", example = "初始配置")
    private String remark;
}
