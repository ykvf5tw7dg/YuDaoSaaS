package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * @Author gnomeshgh
 * @Date 2025/9/19
 */
@Schema(description = "INFRA后台 - 编码生成规则精简信息 Response VO")
@Data
public class AutoCodeRuleSimpleRespVO
{

    @Schema(description = "规则ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25640")
    private Long ruleId;

    @Schema(description = "规则编码", requiredMode = Schema.RequiredMode.REQUIRED)
    private String ruleCode;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "那你走吧")
    private String ruleName;

}
