package cn.iocoder.yudao.module.system.listener;

import cn.iocoder.yudao.module.system.service.device.SystemDeviceService;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.listener.KeyExpirationEventMessageListener;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.stereotype.Component;

public class RedisListener extends KeyExpirationEventMessageListener {

    private SystemDeviceService deviceService;

    public RedisListener(RedisMessageListenerContainer listenerContainer) {

        super(listenerContainer);
    }

    @Override
    public void onMessage(Message message, byte[] pattern) {
        // 监听到key过期事件
        String key = message.toString();
        // 监听到IOT:sn过期事件
        if(key.startsWith("IOT:")) {
            // 处理过期事件
            String sn = key.split(":")[1];
            // 通过sn查询设备信息
            deviceService.downDevice(sn);

        }
    }

}
