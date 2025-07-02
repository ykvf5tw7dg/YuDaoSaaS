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
//    public static void sendMessage(String url, IMessageBuilder builder) {
//        AsyncTaskUtil.execute(() -> {
//            WebhookNoticeUtils.sendMessage(url, JSONUtil.toJsonStr(builder.build()));
//        });
//    }
//    public static void sendMessage(String url,String accessToken, String secret, String title, String content){
//        AsyncTaskUtil.execute(() -> {
//            WebhookNoticeUtils.sendMessage(url,accessToken, secret, title,content);
//        });
//    }
//    public static void sendMessage(String url,String key,String content) {
//        AsyncTaskUtil.execute(() -> {
//            WebhookNoticeUtils.sendMessage(url,key, content);
//        });
//    }
//
//    public static void sendMessage(String url,String key, IMessageBuilder builder) {
//        AsyncTaskUtil.execute(() -> {
//            WebhookNoticeUtils.sendMessage(url,key, builder);
//        });
//    }
}
