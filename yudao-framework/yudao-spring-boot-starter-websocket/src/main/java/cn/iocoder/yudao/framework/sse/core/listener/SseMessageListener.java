package cn.iocoder.yudao.framework.sse.core.listener;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.sse.config.SseProperties;
import cn.iocoder.yudao.framework.sse.core.RedisHelper;
import cn.iocoder.yudao.framework.sse.core.SseEmitterManager;
import cn.iocoder.yudao.framework.sse.core.dto.SseMessageDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.Ordered;

import java.util.List;
import java.util.Objects;

/**
 * @author xiaoxin
 */
@Slf4j
public class SseMessageListener implements ApplicationRunner, Ordered {

    private final SseProperties sseProperties;
    private final SseEmitterManager sseEmitterManager;

    public SseMessageListener(SseEmitterManager sseEmitterManager, SseProperties sseProperties) {
        this.sseProperties = sseProperties;
        this.sseEmitterManager = sseEmitterManager;
    }

    @Override
    public void run(ApplicationArguments args) {
        RedisHelper.subscribe(sseProperties.getTopicName(), SseMessageDTO.class, (messageDTO) -> {
            Integer userType = messageDTO.getUserType();
            List<Long> userIds = messageDTO.getUserIds();
            String message = messageDTO.getMessage();
            log.info("[SSE 主题订阅收到消息][userType:{}][userId:{}][message:{}]", userType, userIds,
                    message);

            if (Objects.isNull(userType)) {
                log.info("用户类型为空，不进行消息发送");
                return;
            }

            if (CollUtil.isEmpty(userIds)) {
                // 按用户类型发送
                sseEmitterManager.send(userType, message);
            } else {
                // 指定用户发送
                userIds.forEach(userId -> {
                    sseEmitterManager.send(userType, userId, message);
                });
            }
        });


        log.info("初始化SSE主题订阅监听器成功");
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
