package cn.iocoder.yudao.module.system.util.webhook;

import cn.iocoder.yudao.module.system.util.async.AsyncTaskUtil;
import cn.iocoder.yudao.module.system.util.dict.DictNoticeKeyUtils;
import cn.iocoder.yudao.module.system.util.webhook.builder.IMessageBuilder;

/**
 * @author xubinbin
 * {@code @datetime} 2025/6/12 13:39
 */
public class AsyncWebhookNoticeUtils {
    public static void sendMessage(String accessToken, String secret, String content) {
        AsyncTaskUtil.execute(() -> {
            WebhookNoticeUtils.sendMessage(accessToken, secret, content);
        });
    }

    public static void sendMessage(String accessToken, String secret, IMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            WebhookNoticeUtils.sendMessage(accessToken, secret, builder);
        });
    }
    public static void sendMessage(String accessToken, String secret, String title, String content){
        AsyncTaskUtil.execute(() -> {
            WebhookNoticeUtils.sendMessage(accessToken, secret, title,content);
        });
    }
    public static void sendMessage(String key,String content) {
        AsyncTaskUtil.execute(() -> {
            WebhookNoticeUtils.sendMessage(key, content);
        });
    }

    public static void sendMessage(String key, IMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            WebhookNoticeUtils.sendMessage(key, builder);
        });
    }
}
