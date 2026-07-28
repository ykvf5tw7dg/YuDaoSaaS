package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessment;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

// TODO @AI：这个是什么的统计，需要名字体现出来；类似 record 还是啥？
@Schema(description = "管理后台 - HRM 绩效等级统计 Response VO")
@Data
public class HrmPerformanceLevelCountRespVO {

    @Schema(description = "等级名称")
    private String levelName;

    @Schema(description = "数量")
    private Long count;

}
