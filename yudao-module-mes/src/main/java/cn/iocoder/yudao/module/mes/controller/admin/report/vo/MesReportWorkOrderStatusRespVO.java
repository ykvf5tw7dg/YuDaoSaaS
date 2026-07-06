package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - MES 工单状态分布 Response VO")
@Data
public class MesReportWorkOrderStatusRespVO {

    @Schema(description = "工单状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "0")
    private Integer status;

    @Schema(description = "工单状态名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "已确认")
    private String statusName;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "5")
    private Long count;

}
