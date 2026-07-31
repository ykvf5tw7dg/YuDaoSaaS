package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - MES 设备状态分布 Response VO")
@Data
public class MesReportMachineryStatusRespVO {

    @Schema(description = "设备状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Integer status;

    @Schema(description = "设备状态名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "运行中")
    private String statusName;

    @Schema(description = "数量", requiredMode = Schema.RequiredMode.REQUIRED, example = "15")
    private Long count;

}
