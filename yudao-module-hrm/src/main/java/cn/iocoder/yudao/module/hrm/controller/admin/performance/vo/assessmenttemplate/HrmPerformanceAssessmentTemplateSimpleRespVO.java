package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

// TODO @AI：不用这个；直接使用 RespVO，只设置需要的值；
@Schema(description = "管理后台 - HRM 绩效考核模板精简 Response VO")
@Data
public class HrmPerformanceAssessmentTemplateSimpleRespVO {

    @Schema(description = "模板编号", example = "1024")
    private Long id;
    @Schema(description = "模板名称", example = "季度绩效模板")
    private String name;
    @Schema(description = "计分方式", example = "1")
    private Integer scoreCalculation;
    @Schema(description = "分数上限类型", example = "1")
    private Integer upperLimitType;
    @Schema(description = "分数上限", example = "100")
    private BigDecimal upperLimitScore;

}
