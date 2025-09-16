package cn.iocoder.yudao.module.infra.controller.admin.autocode.vo.record;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @Author gnomeshgh
 * @Date 2025/9/15
 */
@Schema(description = "INFRA后台 - 编码生成记录 Response VO")
@Data
@ExcelIgnoreUnannotated
public class AutoCodeRecordRespVO
{

    @Schema(description = "记录ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "13916")
    @ExcelProperty("记录ID")
    private Long recordId;

    @Schema(description = "规则ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "4586")
    @ExcelProperty("规则ID")
    private Long ruleId;

    @Schema(description = "生成日期时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("生成日期时间")
    private String genDate;

    @Schema(description = "最后产生的序号")
    @ExcelProperty("最后产生的序号")
    private Integer genIndex;

    @Schema(description = "最后产生的值")
    @ExcelProperty("最后产生的值")
    private String lastResult;

    @Schema(description = "最后产生的流水号")
    @ExcelProperty("最后产生的流水号")
    private Integer lastSerialNo;

    @Schema(description = "最后传入的参数")
    @ExcelProperty("最后传入的参数")
    private String lastInputChar;

    @Schema(description = "备注", example = "随便")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}

