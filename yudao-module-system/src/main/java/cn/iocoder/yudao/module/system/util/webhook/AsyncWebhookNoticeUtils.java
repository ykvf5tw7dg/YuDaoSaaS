package cn.iocoder.yudao.module.system.util.webhook;

import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.module.system.util.async.AsyncTaskUtil;
import cn.iocoder.yudao.module.system.util.dict.DictNoticeKeyUtils;
import cn.iocoder.yudao.module.system.util.webhook.builder.IMessageBuilder;

/**
 * @author xubinbin
 * {@code @datetime} 2025/6/12 13:39
 */
public class AsyncWebhookNoticeUtils {
    public static void sendMessage(String url, String content) {
        AsyncTaskUtil.execute(() -> {
            WebhookNoticeUtils.sendMessage(url, content);
        });
    }
}
