package cn.iocoder.yudao.module.oa.controller.admin.workreport.vo.workreport;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 工作汇报 新增/修改 Request VO")
@Data
public class WorkReportSaveReqVO {

    @Schema(description = "编号", example = "1")
    private Long id;

    @Schema(description = "标题", requiredMode = Schema.RequiredMode.REQUIRED, example = "本周工作总结")
    @NotEmpty(message = "标题不能为空")
    private String title;

    @Schema(description = "报告类型：daily-日报, weekly-周报, monthly-月报", requiredMode = Schema.RequiredMode.REQUIRED, example = "daily")
    @NotEmpty(message = "报告类型不能为空")
    private String reportType;

    @Schema(description = "报告周期，如 2026-07-05 / 2026-W27 / 2026-07", requiredMode = Schema.RequiredMode.REQUIRED, example = "2026-W27")
    @NotEmpty(message = "报告周期不能为空")
    private String reportPeriod;

    @Schema(description = "内容（本周工作/下周计划/总结心得等，富文本）", example = "本周完成了XX功能的开发")
    private String content;

    @Schema(description = "附件URL，逗号分隔", example = "https://www.ruoyioffice.com/file1.pdf,https://www.ruoyioffice.com/file2.pdf")
    private String attachmentUrls;

    @Schema(description = "状态：draft-草稿, submitted-已提交", example = "draft")
    private String status;

    @Schema(description = "创建人姓名", example = "张三")
    private String creatorName;

    @Schema(description = "部门ID", example = "100")
    private Long deptId;

}
