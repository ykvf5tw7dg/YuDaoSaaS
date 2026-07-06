package cn.iocoder.yudao.module.mes.controller.admin.report.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "管理后台 - MES 共担状态分布 Response VO")
@Data
public class MesReportSharedStatusRespVO {

    @Schema(description = "车间状态分布（堆叠柱状图）")
    private List<DeptStatusItem> deptStatusList;

    @Schema(description = "全厂状态占比（饼图）")
    private List<StatusRatioItem> factoryStatusRatio;

    @Schema(description = "共担工单列表")
    private List<SharedWorkOrderItem> workOrderList;

    @Data
    @Schema(description = "车间状态分布项")
    public static class DeptStatusItem {
        @Schema(description = "车间名称", example = "一车间")
        private String workshopName;
        @Schema(description = "运行中数量", example = "5")
        private Long running;
        @Schema(description = "待机数量", example = "2")
        private Long standby;
        @Schema(description = "故障数量", example = "1")
        private Long fault;
        @Schema(description = "换模数量", example = "0")
        private Long dieChange;
        @Schema(description = "维保数量", example = "1")
        private Long maintenance;
    }

    @Data
    @Schema(description = "状态占比项")
    public static class StatusRatioItem {
        @Schema(description = "状态名", example = "运行中")
        private String name;
        @Schema(description = "数量", example = "80")
        private Long count;
    }

    @Data
    @Schema(description = "共担工单项")
    public static class SharedWorkOrderItem {
        @Schema(description = "工单ID", example = "1")
        private Long id;
        @Schema(description = "工单编码", example = "WO-2026-001")
        private String code;
        @Schema(description = "工单名称", example = "产品A生产工单")
        private String name;
        @Schema(description = "关联工作站数", example = "3")
        private Integer workstationCount;
        @Schema(description = "工单状态", example = "1")
        private Integer status;
        @Schema(description = "工单状态名", example = "已确认")
        private String statusName;
    }
}
