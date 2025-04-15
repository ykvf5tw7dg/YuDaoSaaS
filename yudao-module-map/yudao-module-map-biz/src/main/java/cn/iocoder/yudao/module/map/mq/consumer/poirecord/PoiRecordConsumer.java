package cn.iocoder.yudao.module.map.mq.consumer.poirecord;
import cn.iocoder.yudao.module.map.api.poirecord.MapPoiRecordApi;
import cn.iocoder.yudao.module.map.mq.message.poirecord.PoiRecordMessage;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PoiRecordConsumer {
    @Resource
    private MapPoiRecordApi mapPoiRecordApi;

    @EventListener
    @Async // Spring Event 默认在 Producer 发送的线程，通过 @Async 实现异步
    public void onMessage(PoiRecordMessage message) {
        log.info("[onMessage][消息内容({})]", message);
        mapPoiRecordApi.doCreate(message);
    }

}
