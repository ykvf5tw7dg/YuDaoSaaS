package cn.iocoder.yudao.module.report.controller.admin.goview.reportconfig.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 报表 Request VO")
@Data
public class GoViewReportSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "报表名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "销售报表")
    @jakarta.validation.constraints.NotEmpty(message = "报表名称不能为空")
    private String name;

    @Schema(description = "报表类型", example = "bar")
    private String type;

    @Schema(description = "报表配置（JSON）", example = "{\"xField\":\"month\",\"yField\":\"amount\"}")
    private String options;

    @Schema(description = "备注", example = "月度销售统计报表")
    private String remark;
}
