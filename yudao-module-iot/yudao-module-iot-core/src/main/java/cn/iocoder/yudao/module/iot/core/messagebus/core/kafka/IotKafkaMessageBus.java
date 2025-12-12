package cn.iocoder.yudao.module.iot.core.messagebus.core.kafka;

import cn.hutool.core.util.TypeUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageBus;
import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageSubscriber;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.MessageListener;
import org.springframework.kafka.support.SendResult;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * 基于 Kafka 的 {@link IotMessageBus} 实现类
 *
 * @author 芋道源码
 */
@Slf4j
public class IotKafkaMessageBus implements IotMessageBus {

    private final KafkaTemplate<String, String> kafkaTemplate;
    
    private final String bootstrapServers;

    /**
     * 主题对应的消费者容器列表
     */
    private final List<ConcurrentMessageListenerContainer<String, String>> consumerContainers = new ArrayList<>();

    public IotKafkaMessageBus(KafkaTemplate<String, String> kafkaTemplate, String bootstrapServers) {
        this.kafkaTemplate = kafkaTemplate;
        this.bootstrapServers = bootstrapServers;
    }

    /**
     * 销毁时关闭所有消费者
     */
    @PreDestroy
    public void destroy() {
        for (ConcurrentMessageListenerContainer<String, String> container : consumerContainers) {
            try {
                container.stop();
                log.info("[destroy][关闭 Kafka 消费者容器成功] listenerId: {}", container.getListenerId());
            } catch (Exception e) {
                log.error("[destroy][关闭 Kafka 消费者容器异常] listenerId: {}", container.getListenerId(), e);
            }
        }
    }

    @Override
    public void post(String topic, Object message) {
        try {
            String messageJson = JsonUtils.toJsonString(message);
            log.debug("[post][发送消息到 topic] topic: {}, message: {}", topic, messageJson);
            CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topic, messageJson);
            
            future.whenComplete((result, ex) -> {
                if (ex != null) {
                    log.error("[post][topic({}) 发送消息失败] message: {}", topic, message, ex);
                } else {
                    log.debug("[post][topic({}) 发送消息成功] partition: {}, offset: {}", 
                            topic, result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
                }
            });
        } catch (Exception e) {
            log.error("[post][topic({}) 发送消息异常] message: {}", topic, message, e);
        }
    }

    @Override
    public void register(IotMessageSubscriber<?> subscriber) {
        Type type = TypeUtil.getTypeArgument(subscriber.getClass(), 0);
        if (type == null) {
            throw new IllegalStateException(String.format("类型(%s) 需要设置消息类型", getClass().getName()));
        }

        // 1. 创建 Kafka Consumer 配置
        Map<String, Object> consumerProps = new HashMap<>();
        consumerProps.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        consumerProps.put(ConsumerConfig.GROUP_ID_CONFIG, subscriber.getGroup());
        consumerProps.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        consumerProps.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        consumerProps.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, true);
        consumerProps.put(ConsumerConfig.AUTO_COMMIT_INTERVAL_MS_CONFIG, 1000);
        consumerProps.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "latest"); // 从最新的消息开始消费

        // 2. 创建 ConsumerFactory
        ConsumerFactory<String, String> consumerFactory = new DefaultKafkaConsumerFactory<>(consumerProps);

        // 3. 创建监听器容器工厂
        ConcurrentKafkaListenerContainerFactory<String, String> factory = 
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        factory.setConcurrency(1); // 单线程消费，保证顺序
        factory.getContainerProperties().setAckMode(org.springframework.kafka.listener.ContainerProperties.AckMode.BATCH);

        // 4. 创建消息监听器容器
        ConcurrentMessageListenerContainer<String, String> container = 
                factory.createContainer(subscriber.getTopic());
        
        // 5. 设置消息监听器
        container.setupMessageListener((MessageListener<String, String>) record -> {
            try {
                String value = record.value();
                log.debug("[onMessage][topic({}) group({}) 收到消息] partition: {}, offset: {}", 
                        record.topic(), subscriber.getGroup(), record.partition(), record.offset());
                
                // 解析并处理消息
                invokeSubscriber(subscriber, value, type);
                
            } catch (Exception ex) {
                log.error("[onMessage][topic({}) group({}) 处理消息异常] record: {}", 
                        subscriber.getTopic(), subscriber.getGroup(), record, ex);
            }
        });

        // 6. 启动消费者容器
        container.start();
        log.info("[register][Kafka 消费者启动成功] topic: {}, group: {}", subscriber.getTopic(), subscriber.getGroup());

        // 7. 保存容器引用
        consumerContainers.add(container);
    }

    /**
     * 调用订阅者的 onMessage 方法（处理泛型类型转换）
     *
     * @param subscriber 订阅者
     * @param value JSON 字符串
     * @param type 消息类型
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private void invokeSubscriber(IotMessageSubscriber subscriber, String value, Type type) {
        Object message = JsonUtils.parseObject(value, type);
        subscriber.onMessage(message);
    }

}

