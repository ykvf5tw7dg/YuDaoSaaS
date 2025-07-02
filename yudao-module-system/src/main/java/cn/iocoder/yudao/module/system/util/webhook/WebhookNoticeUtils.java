package cn.iocoder.yudao.module.system.util.webhook;

import cn.hutool.http.*;
import cn.hutool.json.JSONUtil;
import cn.iocoder.yudao.module.system.util.webhook.builder.IMessageBuilder;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Slf4j
public class WebhookNoticeUtils {

//
    public static void sendMessage(final String url, final String data) {
        doSend(url, data);
    }
//    public static void sendMessage(final String url,IMessageBuilder builder) {
//        doSend(url, JSONUtil.toJsonStr(builder.build()));
//    }
//    public static void sendMessage(final String url,final String accessToken, final String secret, final String data) {
//        try {
////            String data = String.format(templateText, content);
//            doSend(getSignUrl(url, accessToken, secret),data);
//        } catch (Exception e) {
//            log.error("[钉钉群机器人]发送消息异常", e);
//        }
//    }
//    public static void sendMessage(String url,String accessToken, String secret,String data) {
//        try {
//            String signUrl = getSignUrl(url,accessToken, secret);
//            doSend(signUrl,data);
//        } catch (Exception e) {
//            log.error("[钉钉群机器人]发送消息异常", e);
//        }
//    }
//    public static void sendMessage(String url,String accessToken, String secret, IMessageBuilder builder) {
//        try {
//            String requestBody= JSONUtil.toJsonStr( builder.build());
//            doSend(getSignUrl(url, accessToken, secret), requestBody);
//        } catch (Exception e) {
//            log.error("[钉钉群机器人]发送消息异常", e);
//        }
//    }
//
    private static boolean doSend(final String url, final String requestBody) {
        HttpRequest httpRequest = HttpUtil.createPost(url).body(requestBody).timeout(5000).contentType(ContentType.JSON.toString());
        try (HttpResponse response = httpRequest.execute()){
            log.info("[群机器人]消息发送结果[{}] ### requestBody [{}] ### response [{}] ", url, requestBody,response.body());
            return response.getStatus() == HttpStatus.HTTP_OK;
        } catch (Exception e) {
            log.error("[群机器人]消息发送异常[{}]:{} ", url, requestBody, e);
        }
        return false;
    }
//
//    /**
//     * 获取带签名的请求地址
//     */
//    public static String getSignUrl(String url, String accessToken, String secret) throws Exception {
//        Long timestamp = System.currentTimeMillis();
//        String stringToSign = timestamp + "\n" + secret;
//        Mac mac = Mac.getInstance("HmacSHA256");
//        mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
//        byte[] signData = mac.doFinal(stringToSign.getBytes(StandardCharsets.UTF_8));
//        String sign = URLEncoder.encode(new String(Base64.encodeBase64(signData)), StandardCharsets.UTF_8);
//        return String.format(url, accessToken, timestamp, sign);
//    }
}
