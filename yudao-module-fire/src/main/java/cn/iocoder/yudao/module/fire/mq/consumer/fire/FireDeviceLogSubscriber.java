package cn.iocoder.yudao.module.fire.mq.consumer.fire;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireAlarmLogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFaultLogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFeedbackLogDO;
import cn.iocoder.yudao.module.fire.dal.mysql.device.DeviceMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireAlarmLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFaultLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFeedbackLogMapper;
import cn.iocoder.yudao.module.fire.service.devicecontact.DeviceContactNotifyService;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageBus;
import cn.iocoder.yudao.module.iot.core.messagebus.core.IotMessageSubscriber;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Map;

/**
 * 消防设备日志消息总线消费者（TDengine 存储）
 * <p>
 * 订阅 IoT 消息总线，监听消防网关上报的事件消息，
 * 按事件类型路由到报警日志、故障日志、反馈日志三个 TDengine 超级表。
 * <p>
 * 事件类型映射（基于 v1.07 协议附录3）：
 * <ul>
 *   <li>0x0000 -> 报警日志（fire_alarm_log）</li>
 *   <li>0x0002 -> 故障日志（fire_fault_log）</li>
 *   <li>0x0001/0x0009/0x000A/0x000B/0x000D/0x000E/0x000F/0x0010/0x0011 -> 反馈日志（fire_feedback_log）</li>
 * </ul>
 *
 * @author eli
 */
@Slf4j
@Component
public class FireDeviceLogSubscriber implements IotMessageSubscriber<IotDeviceMessage> {

    @Resource
    private IotMessageBus messageBus;

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private FireAlarmLogMapper alarmLogMapper;

    @Resource
    private FireFaultLogMapper faultLogMapper;

    @Resource
    private FireFeedbackLogMapper feedbackLogMapper;

    @Resource
    private DeviceContactNotifyService deviceContactNotifyService;

    @PostConstruct
    public void init() {
        messageBus.register(this);
    }

    @Override
    public String getTopic() {
        return IotDeviceMessage.MESSAGE_BUS_DEVICE_MESSAGE_TOPIC;
    }

    @Override
    public String getGroup() {
        // 使用独立分组，确保能收到全量事件消息（不与 iot 模块的消费者分担消费）
        return "fire_device_log_consumer";
    }

    @Override
    @SuppressWarnings("unchecked")
    public void onMessage(IotDeviceMessage message) {
        // 1. 只处理事件上报消息
        if (!IotDeviceMessageMethodEnum.EVENT_POST.getMethod().equals(message.getMethod())) {
            return;
        }
        // 2. 提取 params
        Object paramsObj = message.getParams();
        if (!(paramsObj instanceof Map)) {
            return;
        }
        Map<String, Object> params = (Map<String, Object>) paramsObj;

        // 3. 在租户上下文中执行
        TenantUtils.execute(message.getTenantId(), () -> {
            try {
                handleEvent(message, params);
            } catch (Exception ex) {
                log.error("[onMessage][处理设备事件消息失败 deviceId={}]", message.getDeviceId(), ex);
            }
        });
    }

    @SuppressWarnings("unchecked")
    private void handleEvent(IotDeviceMessage message, Map<String, Object> params) {
        // 4. 从 params 解析字段
        String eventType = (String) params.get("eventType");
        String eventLabel = (String) params.get("eventLabel");
        String deviceAddress = (String) params.get("deviceAddress");
        String rawHex = (String) params.get("rawHex");

        // 5. 计算时间戳（毫秒），reportTime 为空时使用当前时间
        long ts = toEpochMilli(message.getReportTime());

        // 6. 查询设备冗余字段
        Long deviceId = message.getDeviceId();
        if (deviceId == null) {
            log.warn("[handleEvent][消息中 deviceId 为空，跳过]");
            return;
        }
        DeviceDO device = deviceMapper.selectById(deviceId);
        if (device == null) {
            log.warn("[handleEvent][设备不存在 deviceId={}]", deviceId);
            return;
        }
        String deviceName = device.getDeviceName();
        String deviceSn = device.getDeviceSn();
        String deviceTypeName = device.getDeviceTypeName();
        String companyName = device.getEnterpriseName();
        String placeName = device.getPlace();

        // 7. 生成 eventId
        String eventId = StrUtil.isNotBlank(message.getId()) ? message.getId() : IdUtil.fastSimpleUUID();

        // 8. 按 eventType 路由（hex 字符串不区分大小写）
        String eventTypeLower = eventType != null ? eventType.toLowerCase() : "";
        switch (eventTypeLower) {
            case "0000": // 报警
                handleAlarmEvent(message, ts, eventId, eventType, eventLabel, deviceAddress,
                        rawHex, deviceName, deviceSn, deviceTypeName, companyName, placeName);
                break;
            case "0002": // 故障
                handleFaultEvent(message, ts, eventId, eventType, eventLabel, deviceAddress,
                        rawHex, deviceName, deviceSn, deviceTypeName, companyName, placeName);
                break;
            case "0001": // 故障恢复
            case "0009": // 消音
            case "000a": // 模块开启
            case "000b": // 模块关闭
            case "000d": // 自动允许
            case "000e": // 自动禁止
            case "000f": // 手动允许
            case "0010": // 手动禁止
            case "0011": // 复位
                handleFeedbackEvent(message, ts, eventId, eventType, deviceAddress,
                        rawHex, deviceName, deviceSn, deviceTypeName, companyName, placeName);
                break;
            default:
                log.warn("[handleEvent][未知的 eventType={} deviceId={}]", eventType, deviceId);
        }
    }

    private void handleAlarmEvent(IotDeviceMessage message, long ts, String eventId, String eventType,
                                  String eventLabel, String deviceAddress, String rawHex,
                                  String deviceName, String deviceSn, String deviceTypeName,
                                  String companyName, String placeName) {
        String label = StrUtil.isNotBlank(eventLabel) ? eventLabel : "报警";
        FireAlarmLogDO alarmLog = FireAlarmLogDO.builder()
                .ts(ts)
                .eventId(eventId)
                .eventType(eventType)
                .eventLabel(label)
                .deviceAddress(deviceAddress)
                // deviceAddr/loopAddr/pointAddr 从 deviceAddress 解析，暂存 null
                .deviceAddr(null)
                .loopAddr(null)
                .pointAddr(null)
                .deviceCode(null)
                .alarmContent(label)
                .deviceName(deviceName)
                .deviceSn(deviceSn)
                .deviceTypeName(deviceTypeName)
                .companyName(companyName)
                .placeName(placeName)
                .rawHex(rawHex)
                .deviceId(message.getDeviceId())
                .tenantId(message.getTenantId())
                .build();
        alarmLogMapper.insert(alarmLog);
        // 触发设备联系人通知（火警自动通知）
        try {
            deviceContactNotifyService.notifyByDeviceId(message.getDeviceId(), deviceName, label);
        } catch (Exception e) {
            log.error("[handleAlarmEvent][触发联系人通知失败 deviceId={}]", message.getDeviceId(), e);
        }
    }

    private void handleFaultEvent(IotDeviceMessage message, long ts, String eventId, String eventType,
                                  String eventLabel, String deviceAddress, String rawHex,
                                  String deviceName, String deviceSn, String deviceTypeName,
                                  String companyName, String placeName) {
        String label = StrUtil.isNotBlank(eventLabel) ? eventLabel : "故障";
        FireFaultLogDO faultLog = FireFaultLogDO.builder()
                .ts(ts)
                .eventId(eventId)
                .eventType(eventType)
                .eventLabel(label)
                .deviceAddress(deviceAddress)
                .deviceAddr(null)
                .loopAddr(null)
                .pointAddr(null)
                .ctrlNo(null)
                .deviceCode(null)
                .faultContent(label)
                .deviceName(deviceName)
                .deviceSn(deviceSn)
                .deviceTypeName(deviceTypeName)
                .companyName(companyName)
                .placeName(placeName)
                .rawHex(rawHex)
                .deviceId(message.getDeviceId())
                .tenantId(message.getTenantId())
                .build();
        faultLogMapper.insert(faultLog);
        // 触发设备联系人通知（故障通知）
        try {
            deviceContactNotifyService.notifyByDeviceId(message.getDeviceId(), deviceName, label);
        } catch (Exception e) {
            log.error("[handleFaultEvent][触发联系人通知失败 deviceId={}]", message.getDeviceId(), e);
        }
    }

    private void handleFeedbackEvent(IotDeviceMessage message, long ts, String eventId, String eventType,
                                     String deviceAddress, String rawHex,
                                     String deviceName, String deviceSn, String deviceTypeName,
                                     String companyName, String placeName) {
        String label = mapEventLabel(eventType);
        FireFeedbackLogDO feedbackLog = FireFeedbackLogDO.builder()
                .ts(ts)
                .eventId(eventId)
                .eventType(eventType)
                .eventLabel(label)
                .eventSource("device")
                .operator("主机")
                .handleResult(null)
                .deviceAddress(deviceAddress)
                .deviceAddr(null)
                .loopAddr(null)
                .pointAddr(null)
                .deviceCode(null)
                .feedbackContent(label)
                .deviceName(deviceName)
                .deviceSn(deviceSn)
                .deviceTypeName(deviceTypeName)
                .companyName(companyName)
                .placeName(placeName)
                .rawHex(rawHex)
                .deviceId(message.getDeviceId())
                .tenantId(message.getTenantId())
                .build();
        feedbackLogMapper.insert(feedbackLog);
    }

    /**
     * 反馈事件类型 -> 事件名称映射（基于 v1.07 协议附录3）
     */
    private String mapEventLabel(String eventType) {
        if (eventType == null) {
            return "未知事件";
        }
        switch (eventType.toLowerCase()) {
            case "0001": return "故障恢复";
            case "0009": return "消音";
            case "000a": return "模块开启";
            case "000b": return "模块关闭";
            case "000d": return "自动允许";
            case "000e": return "自动禁止";
            case "000f": return "手动允许";
            case "0010": return "手动禁止";
            case "0011": return "复位";
            default: return "未知事件";
        }
    }

    /**
     * LocalDateTime 转毫秒时间戳，null 时返回当前时间
     */
    private long toEpochMilli(LocalDateTime reportTime) {
        if (reportTime == null) {
            return System.currentTimeMillis();
        }
        return reportTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

}
