package cn.iocoder.yudao.module.iot.service.device.message.processor;

import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.service.ota.IotOtaTaskRecordService;
import com.google.common.base.Objects;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * OTA 升级进度上报消息处理器
 * 
 * 处理 thing.ota.progress 消息，更新 OTA 升级进度
 * 
 * @author 芋道源码
 */
@Component
@Order(500)
@Slf4j
public class OtaProgressMessageProcessor implements IotDeviceMessageProcessor {

    @Resource
    @Lazy // 延迟加载，避免循环依赖
    private IotOtaTaskRecordService otaTaskRecordService;

    @Override
    public boolean supports(IotDeviceMessageContext context) {
        return Objects.equal(context.getMessage().getMethod(), 
            IotDeviceMessageMethodEnum.OTA_PROGRESS.getMethod());
    }

    @Override
    public Object process(IotDeviceMessageContext context) {
        otaTaskRecordService.updateOtaRecordProgress(context.getDevice(), context.getMessage());
        
        log.debug("[OtaProgressMessageProcessor][OTA进度上报] deviceId={}, params={}", 
            context.getDevice().getId(), context.getMessage().getParams());
        
        return null;
    }

    @Override
    public int getOrder() {
        return 500;
    }

}
