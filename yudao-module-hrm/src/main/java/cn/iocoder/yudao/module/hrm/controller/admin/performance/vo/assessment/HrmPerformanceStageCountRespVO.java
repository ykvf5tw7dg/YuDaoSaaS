package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

// TODO @AI：这个是什么的统计，需要名字体现出来；类似 record 还是啥？
@Schema(description = "管理后台 - HRM 绩效阶段统计 Response VO")
@Data
public class HrmPerformanceStageCountRespVO {

    @Schema(description = "阶段状态")
    private Integer stageType;

    @Schema(description = "数量")
    private Long count;

}
