package cn.iocoder.yudao.framework.sse.core;

import cn.iocoder.yudao.framework.common.util.spring.SpringUtils;
import org.redisson.api.RTopic;
import org.redisson.api.RedissonClient;

import java.util.function.Consumer;

/**
 * @author xiaoxin
 */
public class RedisHelper {


    private static final RedissonClient REDISSON_CLIENT = SpringUtils.getBean(RedissonClient.class);

    /**
     * 订阅 Topic
     *
     * @param topicName 主题名
     * @param clazz     消息类型
     * @param consumer  自定义处理
     */
    public static <T> void subscribe(String topicName, Class<T> clazz, Consumer<T> consumer) {
        RTopic topic = REDISSON_CLIENT.getTopic(topicName);
        topic.addListener(clazz, (channel, msg) -> consumer.accept(msg));
    }


    /**
     * 发布通道消息
     *
     * @param topicName 主题名
     * @param msg       发送数据
     * @param consumer  自定义处理
     */
    public static <T> void publish(String topicName, T msg, Consumer<T> consumer) {
        RTopic topic = REDISSON_CLIENT.getTopic(topicName);
        topic.publish(msg);
        consumer.accept(msg);
    }


}
