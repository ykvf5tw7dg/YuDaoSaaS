package cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.workreport;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;

@Schema(description = "管理后台 - 工作汇报 Response VO")
@Data
@ExcelIgnoreUnannotated
public class WorkReportRespVO {

    @Schema(description = "编号", example = "1")
    @ExcelProperty("编号")
    private Long id;

    @Schema(description = "标题", requiredMode = Schema.RequiredMode.REQUIRED, example = "本周工作总结")
    @ExcelProperty("标题")
    private String title;

    @Schema(description = "报告类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "daily")
    @ExcelProperty("报告类型")
    private String reportType;

    @Schema(description = "报告周期", requiredMode = Schema.RequiredMode.REQUIRED, example = "2026-W27")
    @ExcelProperty("报告周期")
    private String reportPeriod;

    @Schema(description = "内容", example = "本周完成了XX功能的开发")
    @ExcelProperty("内容")
    private String content;

    @Schema(description = "附件URL", example = "https://www.ruoyioffice.com/file1.pdf")
    @ExcelProperty("附件URL")
    private String attachmentUrls;

    @Schema(description = "状态", requiredMode = Schema.RequiredMode.REQUIRED, example = "submitted")
    @ExcelProperty("状态")
    private String status;

    @Schema(description = "创建人姓名", example = "张三")
    @ExcelProperty("创建人姓名")
    private String creatorName;

    @Schema(description = "部门ID", example = "100")
    @ExcelProperty("部门ID")
    private Long deptId;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime createTime;

}
