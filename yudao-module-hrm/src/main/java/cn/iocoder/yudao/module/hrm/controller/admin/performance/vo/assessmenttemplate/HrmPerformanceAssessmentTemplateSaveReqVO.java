package cn.iocoder.yudao.module.hrm.controller.admin.performance.vo.assessmenttemplate;

import cn.iocoder.yudao.framework.common.validation.InEnum;
import cn.iocoder.yudao.module.hrm.dal.dataobject.performance.HrmPerformanceAssessmentTemplateDO;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceScoreCalculationEnum;
import cn.iocoder.yudao.module.hrm.enums.performance.HrmPerformanceUpperLimitTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "管理后台 - HRM 绩效考核模板保存 Request VO")
@Data
public class HrmPerformanceAssessmentTemplateSaveReqVO {

    @Schema(description = "模板编号", example = "1024")
    private Long id;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "季度绩效模板")
    @NotBlank(message = "模板名称不能为空")
    private String name;

    @Schema(description = "模板说明", example = "适用于季度绩效考核")
    private String illustrate;

    @Schema(description = "计分方式", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @NotNull(message = "计分方式不能为空")
    @InEnum(value = HrmPerformanceScoreCalculationEnum.class, message = "计分方式必须是 {value}")
    private Integer scoreCalculation;

    @Schema(description = "分数上限类型", example = "1")
    @InEnum(value = HrmPerformanceUpperLimitTypeEnum.class, message = "分数上限类型必须是 {value}")
    private Integer upperLimitType;

    @Schema(description = "分数上限", example = "100")
    private BigDecimal upperLimitScore;

    @Schema(description = "考核维度列表", requiredMode = Schema.RequiredMode.REQUIRED)
    @Valid
    @NotEmpty(message = "至少需要一个考核维度")
    private List<HrmPerformanceAssessmentTemplateDO.Dimension> dimensions;

}
