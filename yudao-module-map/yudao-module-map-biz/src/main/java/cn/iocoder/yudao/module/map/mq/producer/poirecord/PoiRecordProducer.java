package cn.iocoder.yudao.module.map.mq.producer.poirecord;
import cn.iocoder.yudao.module.map.mq.message.poirecord.PoiRecordMessage;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;


/**
 * PoiRecord 高德POI相关消息的  Producer
 *
 * @author an
 * @since 2025/3/18 22:16
 */
@Slf4j
@Component
public class PoiRecordProducer {
    @Resource
    private ApplicationContext applicationContext;

    /**
     * 发送 {@link PoiRecordMessage} 消息
     *
     * @param porRecordMessage 消息
     */
    public void sendPoiRecordMessage(PoiRecordMessage porRecordMessage) {
        applicationContext.publishEvent(porRecordMessage);
    }
}
