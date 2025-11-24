package cn.iocoder.yudao.module.system.util.webhook;


/**
 * @author jingliushuishen
 * {@code @datetime} 2025/6/12 13:39
 */
public class AsyncWebhookNoticeUtils {
    public static void sendMessage(String url, String content) {
        WebhookNoticeUtils.sendMessage(url, content);
    }
}
