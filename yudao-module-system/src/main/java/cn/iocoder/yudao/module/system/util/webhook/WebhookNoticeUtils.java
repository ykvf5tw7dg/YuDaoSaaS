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
    public static void sendMessage(final String url, final String data) {
        doSend(url, data);
    }
    private static boolean doSend(final String url, final String requestBody) {
        HttpRequest httpRequest = HttpUtil.createPost(url).body(requestBody).timeout(5000).contentType(ContentType.JSON.toString());
        try (HttpResponse response = httpRequest.execute()){
            log.info("[群机器人]消息发送结果[{}] ### requestBody [== {} ==] ### response [{}] ", url, requestBody,response.body());
            return response.getStatus() == HttpStatus.HTTP_OK;
        } catch (Exception e) {
            log.error("[群机器人]消息发送异常[{}]:{} ", url, requestBody, e);
        }
        return false;
    }
}
