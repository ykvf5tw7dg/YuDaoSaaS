package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.AnnotationAwareOrderComparator;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * IoT 设备消息处理器管理器
 * 
 * 负责管理所有消息处理器，实现责任链模式
 * 
 * @author 芋道源码
 */
@Component
@Slf4j
public class IotDeviceMessageProcessorManager {

    /**
     * 所有消息处理器列表（已按优先级排序）
     */
    private final List<IotDeviceMessageProcessor> processors;

    public IotDeviceMessageProcessorManager(List<IotDeviceMessageProcessor> processors) {
        // 按照 @Order 注解或 getOrder() 方法排序
        processors.sort(AnnotationAwareOrderComparator.INSTANCE);
        this.processors = processors;
        
        log.info("[IotDeviceMessageProcessorManager][初始化完成] 已加载 {} 个消息处理器", processors.size());
        processors.forEach(processor -> 
            log.info("[IotDeviceMessageProcessorManager][处理器] {} - 优先级: {}", 
                processor.getClass().getSimpleName(), processor.getOrder())
        );
    }

    /**
     * 处理设备消息
     * 
     * @param message 设备消息
     * @param device 设备信息
     * @return 处理结果
     */
    public Object processMessage(IotDeviceMessage message, IotDeviceDO device) {
        IotDeviceMessageContext context = new IotDeviceMessageContext(message, device);

        for (IotDeviceMessageProcessor processor : processors) {
            if (processor.supports(context)) {
                log.debug("[processMessage][处理器: {}] 开始处理消息: method={}, deviceId={}", 
                    processor.getClass().getSimpleName(), message.getMethod(), device.getId());
                
                try {
                    Object result = processor.process(context);
                    context.setResult(result);
                    
                    log.debug("[processMessage][处理器: {}] 处理完成", 
                        processor.getClass().getSimpleName());
                    
                    // 如果设置了停止传播，则中断责任链
                    if (context.isStopPropagation()) {
                        log.debug("[processMessage][处理器: {}] 设置了停止传播，中断责任链", 
                            processor.getClass().getSimpleName());
                        break;
                    }
                } catch (Exception e) {
                    log.error("[processMessage][处理器: {}] 处理消息异常: method={}, deviceId={}", 
                        processor.getClass().getSimpleName(), message.getMethod(), device.getId(), e);
                    throw e;
                }
            }
        }

        return context.getResult();
    }

}
