package cn.iocoder.yudao.module.system.service.webhook;

import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.module.system.dal.dataobject.webhook.WebhookDO;
import cn.iocoder.yudao.module.system.enums.WebhookBizTypeConstants;
import cn.iocoder.yudao.module.system.util.webhook.builder.IMessageBuilder;
import cn.iocoder.yudao.module.system.util.webhook.AsyncWebhookNoticeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/30 10:47
 */
@Service
@Slf4j
public class WebhookNoticeService {

    private final WebhookService webhookService;
    public WebhookNoticeService(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    public void sendMessage(String bizName, IMessageBuilder builder) {
        WebhookDO webhook = getWebhookDO(bizName);
        if (webhook == null) {
            return;
        }
        if (ObjectUtil.equals(webhook.getType(), WebhookBizTypeConstants.Platform.DING_DING.getType())) {
            AsyncWebhookNoticeUtils.sendMessage(webhook.getAccessToken(),webhook.getSecret(),builder);
        } else if (ObjectUtil.equals(webhook.getType(), WebhookBizTypeConstants.Platform.QW.getType())) {
            AsyncWebhookNoticeUtils.sendMessage(webhook.getAccessToken(),builder);
        }else if (ObjectUtil.equals(webhook.getType(), WebhookBizTypeConstants.Platform.FEI_SHU.getType())) {
            //todo:飞书
        }else {
            log.error("不支持的 webhook 类型{} ,bizName {}", webhook.getType(), bizName);
        }
    }
    public void sendMessage(String bizName, String content) {
        WebhookDO webhook = getWebhookDO(bizName);
        if (webhook == null) {
            log.error("webhook 不存在,bizName {}", bizName);
            return;
        }
        if (ObjectUtil.equals(webhook.getType(), WebhookBizTypeConstants.Platform.DING_DING.getType())) {
            AsyncWebhookNoticeUtils.sendMessage(webhook.getAccessToken(),webhook.getSecret(),content);
        } else if (ObjectUtil.equals(webhook.getType(), WebhookBizTypeConstants.Platform.QW.getType())) {
            AsyncWebhookNoticeUtils.sendMessage(webhook.getAccessToken(),content);
        }else if (ObjectUtil.equals(webhook.getType(), WebhookBizTypeConstants.Platform.FEI_SHU.getType())) {
            //todo:飞书
        }else {
            log.error("不支持的 webhook 类型{} ,bizName {}", webhook.getType(), bizName);
        }
    }

    private WebhookDO getWebhookDO(String bizName) {
        WebhookDO webhook = webhookService.getWebhookByBizName(bizName);
        return webhook;
    }
}
