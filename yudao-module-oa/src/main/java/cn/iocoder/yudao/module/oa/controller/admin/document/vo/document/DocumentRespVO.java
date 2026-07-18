package cn.iocoder.yudao.module.oa.controller.admin.document.vo.document;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - 公文 Response VO")
@Data
@ExcelIgnoreUnannotated
public class DocumentRespVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    @ExcelProperty("ID")
    private Long id;

    @Schema(description = "标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("标题")
    private String title;

    @Schema(description = "文号（如 XX字〔2026〕1号）")
    @ExcelProperty("文号")
    private String docNumber;

    @Schema(description = "公文类型（incoming-收文，outgoing-发文，internal-内部签报）")
    @ExcelProperty("公文类型")
    private String docType;

    @Schema(description = "来文/发文单位")
    @ExcelProperty("来文/发文单位")
    private String sendUnit;

    @Schema(description = "主送/抄送单位")
    @ExcelProperty("主送/抄送单位")
    private String receiveUnit;

    @Schema(description = "密级（public-公开，internal-内部，confidential-机密，secret-秘密）")
    @ExcelProperty("密级")
    private String securityLevel;

    @Schema(description = "紧急程度（normal-普通，urgent-加急，emergency-特急）")
    @ExcelProperty("紧急程度")
    private String urgency;

    @Schema(description = "正文内容（富文本）")
    @ExcelProperty("正文内容")
    private String content;

    @Schema(description = "附件（逗号分隔的URL列表）")
    @ExcelProperty("附件")
    private String attachmentUrls;

    @Schema(description = "标签（逗号分隔）")
    @ExcelProperty("标签")
    private String tags;

    @Schema(description = "状态（draft-草稿，published-已发布，archived-已归档）")
    @ExcelProperty("状态")
    private String status;

    @Schema(description = "备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
