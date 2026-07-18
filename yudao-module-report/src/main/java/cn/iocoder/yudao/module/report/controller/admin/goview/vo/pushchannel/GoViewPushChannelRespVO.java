package cn.iocoder.yudao.module.report.controller.admin.goview.vo.pushchannel;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "管理后台 - GoView 推送渠道 Response VO")
@Data
public class GoViewPushChannelRespVO {

    @Schema(description = "编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1")
    private Long id;

    @Schema(description = "推送名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "企业微信通知")
    private String pushName;

    @Schema(description = "推送类型", example = "1")
    private Integer pushType;

    @Schema(description = "Webhook 地址", example = "https://qyapi.weixin.qq.com/cgi-bin/webhook/send")
    private String webhook;

    @Schema(description = "机器人签名", example = "sec_xxx")
    private String robotSign;

    @Schema(description = "发件人邮箱", example = "sender@example.com")
    private String senderEmail;

    @Schema(description = "邮件服务器地址", example = "smtp.example.com")
    private String emailHost;

    @Schema(description = "邮件服务器端口", example = "465")
    private String emailPort;

    @Schema(description = "用户名", example = "admin")
    private String username;

    @Schema(description = "密码", example = "******")
    private String password;

    @Schema(description = "收件人邮箱", example = "recipient@example.com")
    private String recipientEmail;

    @Schema(description = "Access Key", example = "LTAI5txxx")
    private String accessKey;

    @Schema(description = "Secret Key", example = "******")
    private String secretKey;

    @Schema(description = "区域 ID", example = "cn-hangzhou")
    private String regionId;

    @Schema(description = "应用 ID", example = "app_001")
    private String appId;

    @Schema(description = "应用 Key", example = "******")
    private String appKey;

    @Schema(description = "短信签名", example = "【公司名称】")
    private String smsSign;

    @Schema(description = "推送参数", example = "{}")
    private String pushParam;

    @Schema(description = "备注", example = "企业微信机器人推送")
    private String remark;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime createTime;
}
