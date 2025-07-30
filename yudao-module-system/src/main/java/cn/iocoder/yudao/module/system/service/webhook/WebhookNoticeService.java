package cn.iocoder.yudao.module.system.service.webhook;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.module.system.dal.dataobject.webhook.WebhookDO;
import cn.iocoder.yudao.module.system.enums.webhook.WebhookBizPlatformEnum;
import cn.iocoder.yudao.module.system.enums.webhook.WebhookBizTypeConstants;
import cn.iocoder.yudao.module.system.util.webhook.AsyncWebhookNoticeUtils;
import cn.iocoder.yudao.module.system.util.webhook.builder.MessageBuilder;
import cn.iocoder.yudao.module.system.util.webhook.fs.FSRichTextBuilder;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/30 10:47
 */
@Service
@Slf4j
public class WebhookNoticeService {
    /**
     * 企微机器人发送消息URL
     */
    private static final String SEND_MESSAGE_URL = "https://qyapi.weixin.qq.com/cgi-bin/webhook/send?key=%s";
    private static final String DD_WEBHOOK_URL = "https://oapi.dingtalk.com/robot/send?access_token=%s&timestamp=%s&sign=%s";
    private static final String FS_WEBHOOK_URL = "https://open.feishu.cn/open-apis/bot/v2/hook/%s";
    /**
     * 文本消息格式,钉钉和微信群机器人通用
     */
    protected static String templateText = "{\"text\":{\"content\":\"%s\"},\"msgtype\":\"text\"}\n";
    /**
     * 飞书文本消息格式
     */
    protected static String templateTextFS = "{\"timestamp\":\"%s\",\"sign\":\"%s\",\"msg_type\":\"text\",\"content\":{\"text\":\"%s\"}}";
    private final WebhookService webhookService;
    public WebhookNoticeService(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @Async
    public void sendMessage(String bizName, MessageBuilder builder) {
        WebhookDO webhook = getWebhookDO(bizName);
        if (webhook == null) {
            return;
        }
        String accessToken = webhook.getAccessToken();
        String secret = webhook.getSecret();
        try{
            String content = JSONUtil.toJsonStr(builder.build());
            log.info("content: {}", content);
            if (ObjectUtil.equals(webhook.getType(), WebhookBizPlatformEnum.DING_DING.getType())) {
                AsyncWebhookNoticeUtils.sendMessage(getSignUrlDD(DD_WEBHOOK_URL,accessToken, secret), content);
            } else if (ObjectUtil.equals(webhook.getType(), WebhookBizPlatformEnum.QW.getType())) {
                AsyncWebhookNoticeUtils.sendMessage(String.format(SEND_MESSAGE_URL, accessToken), content);
            }else if (ObjectUtil.equals(webhook.getType(), WebhookBizPlatformEnum.FEI_SHU.getType())) {
                int timestamp = Math.toIntExact(System.currentTimeMillis() / 1000);
                FSRichTextBuilder fsRichTextBuilder = (FSRichTextBuilder) builder;
                fsRichTextBuilder.setTimestamp(timestamp);
                String signData = genSignData(secret, timestamp);
                fsRichTextBuilder.addSignData(signData);
                String data = JSONUtil.toJsonStr(fsRichTextBuilder.build());
                AsyncWebhookNoticeUtils.sendMessage(String.format(FS_WEBHOOK_URL, accessToken),data);
            }else {
                log.error("不支持的 webhook 类型{} ,bizName {}", webhook.getType(), bizName);
            }
        }
        catch (Exception e){
            log.error("群机器人发送消息异常", e);
        }

    }

    /**
     * 一句话文本消息
     * @param bizName 业务名称
     * @param content 消息内容
     */
    public void sendMessage(String bizName, String content) {
        WebhookDO webhook = getWebhookDO(bizName);
        if (webhook == null) {
            log.error("webhook 不存在,bizName {}", bizName);
            return;
        }
        String accessToken = webhook.getAccessToken();
        String secret = webhook.getSecret();
        try{
            if (ObjectUtil.equals(webhook.getType(), WebhookBizPlatformEnum.DING_DING.getType())) {
                AsyncWebhookNoticeUtils.sendMessage(getSignUrlDD(DD_WEBHOOK_URL,accessToken, secret),String.format(templateText, content));
            } else if (ObjectUtil.equals(webhook.getType(), WebhookBizPlatformEnum.QW.getType())) {
                AsyncWebhookNoticeUtils.sendMessage(String.format(SEND_MESSAGE_URL, accessToken),String.format(templateText, content));
            }else if (ObjectUtil.equals(webhook.getType(), WebhookBizPlatformEnum.FEI_SHU.getType())) {
                int timestamp = Math.toIntExact(System.currentTimeMillis() / 1000);
                String signData = genSignData(secret, timestamp);
                String data = String.format(templateTextFS,timestamp,signData, content);
                AsyncWebhookNoticeUtils.sendMessage(String.format(FS_WEBHOOK_URL, accessToken),data);
            }else {
                log.error("不支持的 webhook 类型{} ,bizName {}", webhook.getType(), bizName);
            }
        }
        catch (Exception e){
            log.error("群机器人发送消息异常", e);
        }

    }

    private WebhookDO getWebhookDO(String bizName) {
        return webhookService.getWebhookByBizName(bizName);
    }
    /**
     * 获取带签名的请求地址
     */
    public  String getSignUrlDD(String url, String accessToken, String secret) throws Exception {
        Long timestamp = System.currentTimeMillis();
        String stringToSign = timestamp + "\n" + secret;
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        byte[] signData = mac.doFinal(stringToSign.getBytes(StandardCharsets.UTF_8));
        String sign = URLEncoder.encode(new String(Base64.encodeBase64(signData)), StandardCharsets.UTF_8);
        return String.format(url, accessToken, timestamp, sign);
    }
    private  String genSignData(String secret, int timestamp) throws NoSuchAlgorithmException, InvalidKeyException {
        //把timestamp+"\n"+密钥当做签名字符串
        String stringToSign = timestamp + "\n" + secret;
        //使用HmacSHA256算法计算签名
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(stringToSign.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
        byte[] signData = mac.doFinal(new byte[]{});
        return new String(Base64.encodeBase64(signData));
    }
}
