package cn.iocoder.yudao.module.system.util.robotnotice;

import cn.iocoder.yudao.framework.common.util.notice.builder.DDLinkMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.builder.DDMarkdownMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.builder.DDTextMessageBuilder;
import cn.iocoder.yudao.framework.common.util.notice.dd.DDRobotUtils;
import cn.iocoder.yudao.module.system.util.async.AsyncTaskUtil;
import cn.iocoder.yudao.module.system.util.dict.DictNoticeKeyUtils;
import lombok.extern.slf4j.Slf4j;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/12 13:39
 */
@Slf4j
public class DDNoticeUtils {
    private static final String ACCESS_TOKEN = DictNoticeKeyUtils.getDDNoticeOrderCreatedAccessToken();
    private static final String SIGN_SECRET = DictNoticeKeyUtils.getDDNoticeOrderCreatedSignSecret();
    public static void sendTextMessage(DDTextMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            DDRobotUtils.sendTextMessage(ACCESS_TOKEN, SIGN_SECRET,builder);
        });
    }
    public static void sendMarkdownMessage(DDMarkdownMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            DDRobotUtils.sendMarkdownMessage(ACCESS_TOKEN, SIGN_SECRET,builder);
        });
    }

    public static void sendLinkMessage(DDLinkMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            DDRobotUtils.sendLinkMessage(ACCESS_TOKEN, SIGN_SECRET,builder);
        });
    }
    public static void sendTextMessage(String accessToken, String signSecret, DDTextMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            DDRobotUtils.sendTextMessage(accessToken, signSecret, builder);
        });
    }

    public static void sendMarkdownMessage(String accessToken, String signSecret, DDMarkdownMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            DDRobotUtils.sendMarkdownMessage(accessToken, signSecret, builder);
        });
    }

    public static void sendLinkMessage(String accessToken, String signSecret, DDLinkMessageBuilder builder) {
        AsyncTaskUtil.execute(() -> {
            DDRobotUtils.sendLinkMessage(accessToken, signSecret, builder);
        });
    }
    /**
     * // 发送链接消息
     *         DDRobotUtils.sendLinkMessage("your_access_token",
     *                 "https://www.example.com",
     *                 "https://www.example.com/image.png",
     *                 "示例标题",
     *                 "这是一个链接消息");
     *
     * //// 发送Markdown消息
     * //        DDRobotUtils.sendMarkdownMessage("your_access_token",
     * //                "系统告警",
     * //                "### 系统出现异常\n> 错误码：500",
     * //                Arrays.asList("13800001111"),
     * //                false);
     * //
     * //// 发送ActionCard消息
     * //        DDRobotUtils.sendActionCardMessage("your_access_token",
     * //                "系统告警",
     * //                "### 系统出现严重错误\n> 查看详情",
     * //                "查看详情",
     * //                "https://monitor.example.com/error");
     * //
     * //// 发送FeedCard消息
     * //        List<Map<String, String>> links = new ArrayList<>();
     * //        Map<String, String> link1 = new HashMap<>();
     * //        link1.put("messageUrl", "https://example.com/1");
     * //        link1.put("picUrl", "https://example.com/image1.png");
     * //        link1.put("title", "新闻1");
     * //        links.add(link1);
     * //
     * //        Map<String, String> link2 = new HashMap<>();
     * //        link2.put("messageUrl", "https://example.com/2");
     * //        link2.put("picUrl", "https://example.com/image2.png");
     * //        link2.put("title", "新闻2");
     * //        links.add(link2);
     * //
     * //        DDRobotUtils.sendFeedCardMessage("your_access_token", links);
     */
}
