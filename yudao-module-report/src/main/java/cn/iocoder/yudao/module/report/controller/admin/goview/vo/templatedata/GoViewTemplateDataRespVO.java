package cn.iocoder.yudao.module.report.controller.admin.goview.vo.templatedata;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 模板数据 Response VO")
@Data
public class GoViewTemplateDataRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "模板 ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long templateId;

    @Schema(description = "数据名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "模板配置数据 v1")
    private String name;

    @Schema(description = "备注", example = "初始配置")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
