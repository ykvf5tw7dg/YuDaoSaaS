package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.rule;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Schema(description = "INFRA后台 - 编码生成规则 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AutoCodeRuleRespVO
{

    @Schema(description = "规则ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "25640")
    @ExcelProperty("规则ID")
    private Long ruleId;

    @Schema(description = "规则编码", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("规则编码")
    private String ruleCode;

    @Schema(description = "规则名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "那你走吧")
    @ExcelProperty("规则名称")
    private String ruleName;

    @Schema(description = "描述")
    @ExcelProperty("描述")
    private String ruleDesc;

    @Schema(description = "最大长度")
    @ExcelProperty("最大长度")
    private Integer maxLength;

    @Schema(description = "是否补齐", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty(value = "是否补齐", converter = DictConvert.class)
    @DictFormat("common_status")
    // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer isPadded;

    @Schema(description = "补齐字符")
    @ExcelProperty("补齐字符")
    private String paddedChar;

    @Schema(description = "补齐方式")
    @ExcelProperty("补齐方式")
    private String paddedMethod;

    @Schema(description = "是否启用", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty(value = "是否启用", converter = DictConvert.class)
    @DictFormat("common_status")
    // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer status;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

