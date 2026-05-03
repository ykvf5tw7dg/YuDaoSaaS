package cn.iocoder.yudao.module.system.mq.consumer.wxa;

import cn.iocoder.yudao.module.system.mq.message.wxa.WxMaOrderShippingInfoUploadMessage;
import cn.iocoder.yudao.module.system.service.social.SocialClientService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 针对 {@link WxMaOrderShippingInfoUploadMessage} 的消费者
 *
 * @author wuKong
 */
@Component
@Slf4j
public class WxMaConsumer {

    @Resource
    private SocialClientService socialClientService;

    @EventListener
    @Async // Spring Event 默认在 Producer 发送的线程，通过 @Async 实现异步
    public void onMessage(WxMaOrderShippingInfoUploadMessage message) {
        log.info("[onMessage][消息内容({})]", message);
        socialClientService.retryUploadWxaOrderShippingInfo(message);
    }

}
