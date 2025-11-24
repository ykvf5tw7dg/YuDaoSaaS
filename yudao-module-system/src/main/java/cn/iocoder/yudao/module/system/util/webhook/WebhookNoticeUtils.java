package cn.iocoder.yudao.module.system.util.webhook;

import cn.hutool.http.*;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class WebhookNoticeUtils {
    public static void sendMessage(final String url, final String requestBody) {
        try{
            log.debug("准备发送消息到: {}, 内容: {}", url, requestBody);
            HttpRequest httpRequest = HttpUtil.createPost(url).body(requestBody).timeout(5000).contentType(ContentType.JSON.toString());
            try (HttpResponse response = httpRequest.execute()){
                log.info("[群机器人]消息发送结果[{}] ### requestBody [== {} ==] ### response [{}] ", url, requestBody,response.body());
            } catch (Exception e) {
                log.error("[群机器人]消息发送异常[{}]:{} ", url, requestBody, e);
            }
        }catch (Exception e){
            log.error("[群机器人]消息发送异常[{}]:{} ", url, requestBody, e);
        }
    }
}
