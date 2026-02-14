package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part;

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
@Schema(description = "INFRA后台 - 编码生成规则组成 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AutoCodePartRespVO
{

    @Schema(description = "分段ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12737")
    @ExcelProperty("分段ID")
    private Long partId;

    @Schema(description = "规则ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31736")
    @ExcelProperty("规则ID")
    private Long ruleId;

    @Schema(description = "分段序号", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("分段序号")
    private Integer partIndex;

    @Schema(description = "分段类型，INPUTCHAR：输入字符，NOWDATE：当前日期时间，FIXCHAR：固定字符，SERIALNO：流水号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty(value = "分段类型，INPUTCHAR：输入字符，NOWDATE：当前日期时间，FIXCHAR：固定字符，SERIALNO：流水号", converter = DictConvert.class)
    @DictFormat("infra_autocode_parttype")
    // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String partType;

    @Schema(description = "分段编号")
    @ExcelProperty("分段编号")
    private String partCode;

    @Schema(description = "分段名称", example = "李四")
    @ExcelProperty("分段名称")
    private String partName;

    @Schema(description = "分段长度", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("分段长度")
    private Integer partLength;

    @Schema(description = "日期格式化")
    @ExcelProperty("日期格式化")
    private String dateFormat;

    @Schema(description = "输入字符")
    @ExcelProperty("输入字符")
    private String inputCharacter;

    @Schema(description = "固定字符")
    @ExcelProperty("固定字符")
    private String fixCharacter;

    @Schema(description = "流水号起始值")
    @ExcelProperty("流水号起始值")
    private Integer serialStartNo;

    @Schema(description = "流水号步长")
    @ExcelProperty("流水号步长")
    private Integer serialStep;

    @Schema(description = "流水号当前值")
    @ExcelProperty("流水号当前值")
    private Integer serialNowNo;

    @Schema(description = "流水号是否循环")
    @ExcelProperty(value = "流水号是否循环", converter = DictConvert.class)
    @DictFormat("common_status")
    // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Integer cycleFlag;

    @Schema(description = "循环方式，YEAR：按年，MONTH：按月，DAY：按天，HOUR：按小时，MINITE：按分钟，OTHER：按传入字符变")
    @ExcelProperty(value = "循环方式，YEAR：按年，MONTH：按月，DAY：按天，HOUR：按小时，MINITE：按分钟，OTHER：按传入字符变", converter = DictConvert.class)
    @DictFormat("infra_autocode_cyclemethod")
    // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String cycleMethod;

    @Schema(description = "备注", example = "你说的对")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

