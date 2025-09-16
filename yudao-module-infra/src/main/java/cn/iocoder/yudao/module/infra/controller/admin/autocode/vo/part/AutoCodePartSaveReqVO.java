package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Schema(description = "INFRA后台 - 编码生成规则组成新增/修改 Request VO")
@Data
public class AutoCodePartSaveReqVO
{

    @Schema(description = "分段ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "12737")
    private Long partId;

    @Schema(description = "规则ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31736")
    @NotNull(message = "规则ID不能为空")
    private Long ruleId;

    @Schema(description = "分段序号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "分段序号不能为空")
    private Integer partIndex;

    @Schema(description = "分段类型，INPUTCHAR：输入字符，NOWDATE：当前日期时间，FIXCHAR：固定字符，SERIALNO：流水号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "分段类型，INPUTCHAR：输入字符，NOWDATE：当前日期时间，FIXCHAR：固定字符，SERIALNO：流水号不能为空")
    private String partType;

    @Schema(description = "分段编号")
    private String partCode;

    @Schema(description = "分段名称", example = "李四")
    private String partName;

    @Schema(description = "分段长度", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "分段长度不能为空")
    private Integer partLength;

    @Schema(description = "日期格式化")
    private String dateFormat;

    @Schema(description = "输入字符")
    private String inputCharacter;

    @Schema(description = "固定字符")
    private String fixCharacter;

    @Schema(description = "流水号起始值")
    private Integer serialStartNo;

    @Schema(description = "流水号步长")
    private Integer serialStep;

    @Schema(description = "流水号当前值")
    private Integer serialNowNo;

    @Schema(description = "流水号是否循环")
    private Integer cycleFlag;

    @Schema(description = "循环方式，YEAR：按年，MONTH：按月，DAY：按天，HOUR：按小时，MINITE：按分钟，OTHER：按传入字符变")
    private String cycleMethod;

    @Schema(description = "备注", example = "你说的对")
    private String remark;

}
