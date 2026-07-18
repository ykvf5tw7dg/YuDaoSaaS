package cn.iocoder.yudao.module.report.service.goview.pushchannel;

import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.mail.MailAccount;
import cn.hutool.extra.mail.MailUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.report.config.DatasourceSecurityConfig;
import cn.iocoder.yudao.module.report.controller.admin.goview.pushchannel.vo.GoViewPushSendReqVO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushChannelDO;
import cn.iocoder.yudao.module.report.dal.dataobject.goview.pushchannel.GoViewPushTemplateDO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.report.enums.ErrorCodeConstants.*;

@Service
@Slf4j
public class GoViewPushRuntimeServiceImpl implements GoViewPushRuntimeService {
    @Resource private GoViewPushChannelService channelService;
    @Resource private GoViewPushTemplateService templateService;

    @Override
    public void send(GoViewPushSendReqVO reqVO) {
        GoViewPushChannelDO channel = channelService.getPushChannel(reqVO.getChannelId());
        if (channel == null) throw exception(GO_VIEW_PUSH_CHANNEL_NOT_EXISTS);
        String content = reqVO.getContent();
        if (reqVO.getTemplateId() != null) {
            GoViewPushTemplateDO template = templateService.getPushTemplate(reqVO.getTemplateId());
            if (template == null) throw exception(GO_VIEW_PUSH_TEMPLATE_NOT_EXISTS);
            content = StrUtil.blankToDefault(content, template.getTemplateParam());
        }
        content = render(StrUtil.blankToDefault(content, "GoView 消息通道测试成功"), reqVO.getVariables());
        try {
            if (Integer.valueOf(3).equals(channel.getPushType())) sendEmail(channel, reqVO.getTitle(), content);
            else sendWebhook(channel, content);
        } catch (Exception ex) {
            log.error("GoView 消息通道发送失败, channelId={}", channel.getId(), ex);
            throw exception(GO_VIEW_PUSH_SEND_FAILED, ex.getMessage());
        }
    }

    private void sendWebhook(GoViewPushChannelDO channel, String content) throws Exception {
        if (StrUtil.isBlank(channel.getWebhook())) throw new IllegalArgumentException("当前渠道未配置 Webhook");
        URI uri = URI.create(channel.getWebhook());
        DatasourceSecurityConfig.validateRemoteUri(uri);
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("msgtype", "text");
        body.put("text", Map.of("content", content));
        HttpRequest request = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(15))
                .header("Content-Type", "application/json;charset=UTF-8")
                .POST(HttpRequest.BodyPublishers.ofString(JsonUtils.toJsonString(body))).build();
        HttpResponse<String> response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build()
                .send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IllegalStateException("Webhook 返回 HTTP " + response.statusCode());
        }
    }

    private void sendEmail(GoViewPushChannelDO channel, String title, String content) {
        MailAccount account = new MailAccount();
        account.setHost(channel.getEmailHost());
        account.setPort(Integer.parseInt(StrUtil.blankToDefault(channel.getEmailPort(), "465")));
        account.setAuth(true);
        account.setUser(StrUtil.blankToDefault(channel.getUsername(), channel.getSenderEmail()));
        account.setPass(channel.getPassword());
        account.setFrom(channel.getSenderEmail());
        account.setSslEnable(account.getPort() == 465);
        MailUtil.send(account, channel.getRecipientEmail(), StrUtil.blankToDefault(title, "GoView 通知"), content, true);
    }

    private String render(String template, Map<String, Object> variables) {
        if (variables == null) return template;
        String result = template;
        for (Map.Entry<String, Object> entry : variables.entrySet()) {
            result = result.replace("${" + entry.getKey() + "}", String.valueOf(entry.getValue()))
                    .replace("{{" + entry.getKey() + "}}", String.valueOf(entry.getValue()));
        }
        return result;
    }
}
