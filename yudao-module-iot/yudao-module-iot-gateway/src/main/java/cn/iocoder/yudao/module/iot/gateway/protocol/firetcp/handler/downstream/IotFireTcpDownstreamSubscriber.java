package cn.iocoder.yudao.module.iot.gateway.protocol.firetcp.handler.downstream;

import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageBus;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.gateway.protocol.AbstractIotProtocolDownstreamSubscriber;
import cn.iocoder.yudao.module.iot.gateway.protocol.IotProtocol;
import lombok.extern.slf4j.Slf4j;

/**
 * IoT 网关消防 TCP 下游订阅者：接收下行给设备的消息
 *
 * @author eli
 */
@Slf4j
public class IotFireTcpDownstreamSubscriber extends AbstractIotProtocolDownstreamSubscriber {

    private final IotFireTcpDownstreamHandler downstreamHandler;

    public IotFireTcpDownstreamSubscriber(IotProtocol protocol,
                                          IotFireTcpDownstreamHandler downstreamHandler,
                                          IotMessageBus messageBus) {
        super(protocol, messageBus);
        this.downstreamHandler = downstreamHandler;
    }

    @Override
    protected void handleMessage(IotDeviceMessage message) {
        downstreamHandler.handle(message);
    }

}
