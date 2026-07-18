package cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushtemplate;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - GoView 推送模板 Request VO")
@Data
public class GoViewPushTemplateSaveReqVO {

    @Schema(description = "编号（更新时必填）", example = "1")
    private Long id;

    @Schema(description = "推送渠道编号", example = "1")
    private Long channelId;

    @Schema(description = "模板名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "告警通知模板")
    @jakarta.validation.constraints.NotEmpty(message = "模板名称不能为空")
    private String templateName;

    @Schema(description = "模板编码", example = "ALERT_NOTIFY")
    private String templateCode;

    @Schema(description = "模板参数", example = "{\"title\":\"\",\"content\":\"\"}")
    private String templateParam;

    @Schema(description = "模板描述", example = "用于系统告警通知")
    private String templateDesc;

    @Schema(description = "备注", example = "告警类推送模板")
    private String remark;
}
