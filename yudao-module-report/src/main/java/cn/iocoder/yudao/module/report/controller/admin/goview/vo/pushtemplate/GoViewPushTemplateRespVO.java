package cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushtemplate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 推送模板 Response VO")
@Data
public class GoViewPushTemplateRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "推送渠道编号", example = "1")
    private Long channelId;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "告警通知模板")
    private String templateName;

    @Schema(description = "模板编码", example = "ALERT_NOTIFY")
    private String templateCode;

    @Schema(description = "模板参数", example = "{\"title\":\"\",\"content\":\"\"}")
    private String templateParam;

    @Schema(description = "模板描述", example = "用于系统告警通知")
    private String templateDesc;

    @Schema(description = "备注", example = "告警类推送模板")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
