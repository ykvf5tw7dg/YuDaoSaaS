package cn.iocoder.yudao.module.hrm.controller.admin.portal.performance.vo.review;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "管理后台 - HRM 员工绩效指标保存 Request VO")
@Data
public class HrmPortalPerformanceQuotaSaveReqVO {

    @Schema(description = "编号")
    private Long id;

    @Schema(description = "员工绩效维度编号")
    private Long dimensionId;

    @Schema(description = "指标名称")
    private String name;

    @Schema(description = "指标说明")
    private String description;

    @Schema(description = "标准值")
    private String standard;

    @Schema(description = "指标权重")
    private BigDecimal weight;

    @Schema(description = "分数类型")
    private Integer scoreType;

    @Schema(description = "目标值")
    private String targetValue;

    @Schema(description = "实际值")
    private String actualValue;

    @Schema(description = "自评分数")
    private BigDecimal selfScore;

    @Schema(description = "评分人得分")
    private BigDecimal reviewerScore;

    @Schema(description = "最终得分")
    private BigDecimal finalScore;

    @Schema(description = "说明")
    private String comment;

    @Schema(description = "排序")
    private Integer sort;

}
