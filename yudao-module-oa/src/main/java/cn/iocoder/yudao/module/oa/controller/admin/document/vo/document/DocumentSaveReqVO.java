package cn.iocoder.yudao.module.oa.controller.admin.document.vo.document;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.constraints.*;

@Schema(description = "管理后台 - 公文新增/修改 Request VO")
@Data
public class DocumentSaveReqVO {

    @Schema(description = "ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "标题", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "标题不能为空")
    private String title;

    @Schema(description = "文号（如 XX字〔2026〕1号）", example = "XX字〔2026〕1号")
    private String docNumber;

    @Schema(description = "公文类型（incoming-收文，outgoing-发文，internal-内部签报）", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "公文类型不能为空")
    private String docType;

    @Schema(description = "来文/发文单位", example = "XX部")
    private String sendUnit;

    @Schema(description = "主送/抄送单位", example = "XX局,Y局")
    private String receiveUnit;

    @Schema(description = "密级（public-公开，internal-内部，confidential-机密，secret-秘密）")
    private String securityLevel;

    @Schema(description = "紧急程度（normal-普通，urgent-加急，emergency-特急）")
    private String urgency;

    @Schema(description = "正文内容（富文本）")
    private String content;

    @Schema(description = "附件（逗号分隔的URL列表）")
    private String attachmentUrls;

    @Schema(description = "标签（逗号分隔）")
    private String tags;

    @Schema(description = "备注", example = "备注信息")
    private String remark;

}
