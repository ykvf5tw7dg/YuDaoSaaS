package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Schema(description = "INFRA后台 - 编码生成规则新增/修改 Request VO")
@Data
public class AutoCodeRuleSaveReqVO
{

    @Schema(description = "规则ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25640")
    private Long ruleId;

    @Schema(description = "规则编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "规则编码不能为空")
    private String ruleCode;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "那你走吧")
    @NotEmpty(message = "规则名称不能为空")
    private String ruleName;

    @Schema(description = "描述")
    private String ruleDesc;

    @Schema(description = "最大长度")
    private Integer maxLength;

    @Schema(description = "是否补齐", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "是否补齐不能为空")
    private Integer isPadded;

    @Schema(description = "补齐字符")
    private String paddedChar;

    @Schema(description = "补齐方式")
    private String paddedMethod;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotNull(message = "是否启用不能为空")
    private Integer status;

    @Schema(description = "备注", example = "随便")
    private String remark;

}
