package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.part;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @Author gnomeshgh
 * @Date 2025/9/19
 */
@Schema(description = "INFRA后台 - 编码生成规则组成 Response VO")
@Data
public class AutoCodePartSimpleRespVO
{
    @Schema(description = "规则ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "31736")
    private Long ruleId;

    @Schema(description = "分段类型，INPUTCHAR：输入字符，NOWDATE：当前日期时间，FIXCHAR：固定字符，SERIALNO：流水号", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    private String partType;

    @Schema(description = "分段编号")
    private String partCode;

    @Schema(description = "分段名称", example = "李四")
    private String partName;
}
