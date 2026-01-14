package cn.iocoder.yudao.module.iot.gateway.protocol.mqtt;

import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageBus;
import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageSubscriber;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils;
import cn.iocoder.yudao.module.iot.gateway.protocol.mqtt.router.IotMqttDownstreamHandler;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

/**
 * IoT 网关 MQTT 协议：下行消息订阅器
 * <p>
 * 负责接收来自消息总线的下行消息，并委托给下行处理器进行业务处理
 *
 * @author 芋道源码
 */
@Slf4j
public class IotMqttDownstreamSubscriber implements IotMessageSubscriber<IotDeviceMessage> {

    private final IotMqttUpstreamProtocol upstreamProtocol;

    private final IotMqttDownstreamHandler downstreamHandler;

    private final IotMessageBus messageBus;

    public IotMqttDownstreamSubscriber(IotMqttUpstreamProtocol upstreamProtocol,
                                       IotMqttDownstreamHandler downstreamHandler,
                                       IotMessageBus messageBus) {
        this.upstreamProtocol = upstreamProtocol;
        this.downstreamHandler = downstreamHandler;
        this.messageBus = messageBus;
    }

    @PostConstruct
    public void subscribe() {
        messageBus.register(this);
        log.info("[subscribe][MQTT 协议下行消息订阅成功，主题：{}]", getTopic());
    }

    @Override
    public String getTopic() {
        return IotDeviceMessageUtils.buildMessageBusGatewayDeviceMessageTopic(upstreamProtocol.getServerId());
    }

    @Override
    public String getGroup() {
        // 保证点对点消费，需要保证独立的 Group，所以使用 Topic 作为 Group
        return getTopic();
    }

    @Override
    public void onMessage(IotDeviceMessage message) {
        log.debug("[onMessage][接收到下行消息, messageId: {}, method: {}, deviceId: {}, requestId: {}]",
                message.getId(), message.getMethod(), message.getDeviceId(), message.getRequestId());
//        log.debug("[onMessage][接收到下行消息, messageId: {}, method: {}, deviceId: {}]",
//                message.getId(), message.getMethod(), message.getDeviceId());
        try {
            // 1. 校验
            String method = message.getMethod();
            if (method == null) {
                log.warn("[onMessage][消息方法为空, messageId: {}, deviceId: {}]",
                        message.getId(), message.getDeviceId());
                return;
            }

            // 2. 检查消息类型：只处理下行消息，忽略上行消息和回复消息
            // 上行消息（如 thing.property.post）应该由 biz 模块的上行订阅器处理
            // 回复消息（code != null）是 biz 模块对上行消息的回复，不应该被下行处理器处理
            try {
                // 2.1 检查是否是回复消息（code != null）
                if (IotDeviceMessageUtils.isReplyMessage(message)) {
                    log.debug("[onMessage][接收到回复消息，跳过处理（应由上行处理器处理）, messageId: {}, method: {}, code: {}]",
                            message.getId(), method, message.getCode());
                    return;
                }

                // 2.2 检查是否是上行消息
                boolean isUpstream = IotDeviceMessageUtils.isUpstreamMessage(message);
                if (isUpstream) {
                    log.info("[onMessage][接收到上行消息，跳过处理（应由 biz 模块处理）, messageId: {}, method: {}, code: {}]",
                            message.getId(), method, message.getCode());
                    return;
                }
                log.debug("[onMessage][确认为下行消息，继续处理, messageId: {}, method: {}, code: {}]",
                        message.getId(), method, message.getCode());
            } catch (Exception e) {
                // 如果检查失败，记录错误但不处理消息（避免错误地处理上行消息）
                log.error("[onMessage][检查消息类型失败，跳过处理, messageId: {}, method: {}]",
                        message.getId(), method, e);
                return;
            }

            // 2.5. 修复 requestId 丢失问题：如果 requestId 为空但 messageId 不为空，使用 messageId 作为 requestId
            // 注意：这可能是消息序列化/反序列化过程中 requestId 丢失导致的
            // 对于 modbus.poll 消息，requestId 是必需的，用于匹配响应
            if (message.getRequestId() == null && message.getId() != null && "modbus.poll".equals(method)) {
                message.setRequestId(message.getId());
                log.warn("[onMessage][修复 requestId 丢失] 方法: {}, 使用 messageId 作为 requestId: {}",
                        method, message.getId());
            }

            // 3. 委托给下行处理器处理业务逻辑
            boolean success = downstreamHandler.handleDownstreamMessage(message);
            if (success) {
                log.debug("[onMessage][下行消息处理成功, messageId: {}, method: {}, deviceId: {}]",
                        message.getId(), message.getMethod(), message.getDeviceId());
            } else {
                log.warn("[onMessage][下行消息处理失败, messageId: {}, method: {}, deviceId: {}]",
                        message.getId(), message.getMethod(), message.getDeviceId());
            }
        } catch (Exception e) {
            log.error("[onMessage][处理下行消息失败, messageId: {}, method: {}, deviceId: {}]",
                    message.getId(), message.getMethod(), message.getDeviceId(), e);
        }
    }
}
