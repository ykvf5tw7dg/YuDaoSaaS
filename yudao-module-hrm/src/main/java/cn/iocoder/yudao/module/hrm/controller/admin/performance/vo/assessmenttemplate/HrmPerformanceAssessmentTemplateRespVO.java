package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate;

import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.config.HrmPerformanceAssessmentTemplateDO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - HRM 绩效考核模板 Response VO")
@Data
public class HrmPerformanceAssessmentTemplateRespVO {

    @Schema(description = "模板编号", example = "1024")
    private Long id;

    @Schema(description = "模板名称", example = "季度绩效模板")
    private String name;

    @Schema(description = "模板说明", example = "适用于季度绩效考核")
    private String illustrate;

    @Schema(description = "计分方式", example = "1")
    private Integer scoreCalculation;

    @Schema(description = "分数上限类型", example = "1")
    private Integer upperLimitType;

    @Schema(description = "分数上限", example = "100")
    private BigDecimal upperLimitScore;

    @Schema(description = "维度数量", example = "3")
    private Integer dimensionCount;

    @Schema(description = "指标数量", example = "12")
    private Integer quotaCount;

    @Schema(description = "状态", example = "0")
    private Integer status;

    @Schema(description = "考核维度列表")
    private List<HrmPerformanceAssessmentTemplateDO.Dimension> dimensions;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String creatorName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

}
