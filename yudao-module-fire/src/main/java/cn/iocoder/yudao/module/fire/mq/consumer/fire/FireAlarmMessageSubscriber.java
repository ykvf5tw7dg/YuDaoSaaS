package cn.iocoder.yudao.module.fire.mq.consumer.fire;

import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.AlarmlogSaveReqVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.module.fire.dal.mysql.device.DeviceMapper;
import cn.iocoder.yudao.module.fire.service.alarmlog.AlarmlogService;
import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageBus;
import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageSubscriber;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 消防报警消息总线消费者
 * <p>
 * 订阅 IoT 消息总线，监听消防网关上报的事件消息，
 * 当收到火警报警事件时自动创建 fire 模块的报警日志。
 *
 * @deprecated 已废弃，改用 {@link FireDeviceLogSubscriber} 将设备日志写入 TDengine。
 *             该订阅者不再注册到消息总线，避免与新订阅者重复消费。
 */
@Deprecated
@Slf4j
@Component
public class FireAlarmMessageSubscriber implements IotMessageSubscriber<IotDeviceMessage> {

    @Resource
    private IotMessageBus messageBus;

    @Resource
    private AlarmlogService alarmlogService;

    @Resource
    private DeviceMapper deviceMapper;

    @PostConstruct
    public void init() {
        // 已废弃：不再注册到消息总线，改由 FireDeviceLogSubscriber 消费并写入 TDengine
        // messageBus.register(this);
    }

    @Override
    public String getTopic() {
        return IotDeviceMessage.MESSAGE_BUS_DEVICE_MESSAGE_TOPIC;
    }

    @Override
    public String getGroup() {
        // 使用独立分组，确保能收到全量事件消息（不与 iot 模块的消费者分担消费）
        return "fire_alarm_consumer";
    }

    @Override
    @SuppressWarnings("unchecked")
    public void onMessage(IotDeviceMessage message) {
        // 只处理事件上报消息
        if (!IotDeviceMessageMethodEnum.EVENT_POST.getMethod().equals(message.getMethod())) {
            return;
        }
        // 提取 params
        Object paramsObj = message.getParams();
        if (!(paramsObj instanceof Map)) {
            return;
        }
        Map<String, Object> params = (Map<String, Object>) paramsObj;

        // 提取事件类型
        String eventTypeHex = (String) params.get("eventType");
        String eventLabel = (String) params.get("eventLabel");

        // 映射事件类型到报警大类：1火警 2故障报警 3预警
        Integer alarmBigType = mapEventTypeToBigType(eventTypeHex);
        if (alarmBigType == null) {
            // 不是需要处理的事件类型（如消音、复位等），跳过
            return;
        }

        // 在租户上下文中执行
        TenantUtils.execute(message.getTenantId(), () -> {
            try {
                createAlarmlogFromEvent(message, params, eventTypeHex, eventLabel, alarmBigType);
            } catch (Exception e) {
                log.error("[FireAlarmMessageSubscriber][onMessage] 创建报警日志失败 deviceId={}, eventType={}",
                        message.getDeviceId(), eventTypeHex, e);
            }
        });
    }

    /**
     * 事件类型 hex → 报警大类映射
     * 0x0000 → 1 火警
     * 0x0002 → 2 故障报警
     * 其他 → 不处理（消音、复位、模块开关等）
     */
    private Integer mapEventTypeToBigType(String eventTypeHex) {
        if (eventTypeHex == null) {
            return null;
        }
        switch (eventTypeHex) {
            case "0000":
                return 1; // 火警
            case "0002":
                return 2; // 故障报警
            case "0001":
                // 故障恢复，不创建报警
                return null;
            default:
                // 其他事件（消音、复位、模块开关、手动/自动模式等）暂不创建报警
                return null;
        }
    }

    /**
     * 从事件消息创建报警日志
     */
    private void createAlarmlogFromEvent(IotDeviceMessage message, Map<String, Object> params,
                                          String eventTypeHex, String eventLabel, Integer alarmBigType) {
        Long deviceId = message.getDeviceId();
        if (deviceId == null) {
            log.warn("[FireAlarmMessageSubscriber] 消息中 deviceId 为空，跳过");
            return;
        }

        // 查询设备信息，补充冗余字段
        DeviceDO device = deviceMapper.selectById(deviceId);
        if (device == null) {
            log.warn("[FireAlarmMessageSubscriber] 设备不存在 deviceId={}", deviceId);
            return;
        }

        // 构造报警日志
        AlarmlogSaveReqVO alarmlogVO = new AlarmlogSaveReqVO();
        alarmlogVO.setDeviceId(deviceId);
        alarmlogVO.setDeviceName(device.getDeviceName());
        alarmlogVO.setDeviceSn(device.getDeviceSn());
        alarmlogVO.setDeviceTypeName(device.getDeviceTypeName());
        alarmlogVO.setCompanyName(device.getEnterpriseName());
        alarmlogVO.setAlarmTypeCode(eventTypeHex);
        alarmlogVO.setAlarmTypeName(eventLabel);
        alarmlogVO.setAlarmBigType(alarmBigType);
        alarmlogVO.setAlarmContent(buildAlarmContent(params, eventLabel));
        alarmlogVO.setAlarmTime(message.getReportTime() != null ? message.getReportTime() : LocalDateTime.now());
        alarmlogVO.setAlarmStatus(0); // 未消警
        alarmlogVO.setConfirmStatus(0); // 未确认

        // 调用 Service 创建报警日志（内部会触发联系人通知）
        Long alarmlogId = alarmlogService.createAlarmlog(alarmlogVO);
        log.info("[FireAlarmMessageSubscriber] 报警日志创建成功 alarmlogId={}, deviceId={}, eventType={}",
                alarmlogId, deviceId, eventTypeHex);
    }

    /**
     * 构造报警详细内容
     */
    private String buildAlarmContent(Map<String, Object> params, String eventLabel) {
        StringBuilder sb = new StringBuilder();
        sb.append(eventLabel != null ? eventLabel : "未知事件");
        // 设备地址
        Object deviceAddress = params.get("deviceAddress");
        if (deviceAddress != null) {
            sb.append("，设备地址：").append(deviceAddress);
        }
        // 原始报文
        Object rawHex = params.get("rawHex");
        if (rawHex != null) {
            sb.append("，原始报文：").append(rawHex);
        }
        return sb.toString();
    }

}
