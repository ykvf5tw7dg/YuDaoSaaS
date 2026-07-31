package cn.iocoder.yudao.module.fire.mq.consumer.fire;

import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.tenant.core.util.TenantUtils;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.device.DeviceDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.feedbacklog.FeedbacklogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.hitchlog.HitchlogDO;
import cn.iocoder.yudao.module.fire.dal.mysql.alarmlog.AlarmlogMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.device.DeviceMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.feedbacklog.FeedbacklogMapper;
import cn.iocoder.yudao.module.fire.dal.mysql.hitchlog.HitchlogMapper;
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
import java.util.Map;

/**
 * 消防设备日志消息总线消费者（MySQL 存储）
 * <p>
 * 订阅 IoT 消息总线，监听消防网关上报的事件消息，
 * 解析 deviceAddress + content 后按事件类型路由到报警日志、故障日志、反馈日志三张 MySQL 表。
 * <p>
 * 事件类型映射（基于 v1.07 协议附录3）：
 * <ul>
 *   <li>0x0000 -> 报警日志（fire_alarmlog）</li>
 *   <li>0x0002 -> 故障日志（fire_hitchlog）</li>
 *   <li>0x0001/0x0009/0x000A/0x000B/0x000D/0x000E/0x000F/0x0010/0x0011 -> 反馈日志（fire_feedbacklog）</li>
 * </ul>
 * <p>
 * 协议解析规则（基于 v1.07 协议附录4）：
 * <ul>
 *   <li>deviceAddress: 2B hex -> int（控制器/主机号）</li>
 *   <li>content: 网关侧已按品牌解码为 Map，字段因品牌而异
 *     <ul>
 *       <li>海湾 H: loop + point</li>
 *       <li>山鹰: boardNo + loop + point（loopAddr = boardNo * 100 + loop）</li>
 *       <li>通用(青鸟/三江/利达等): loop + point（字符串需转 int）</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * @author eli
 */
@Slf4j
@Component
public class FireDeviceLogSubscriber implements IotMessageSubscriber<IotDeviceMessage> {

    private static final String BRAND_HAIWAN_H = "HAIWAN_H";
    private static final String BRAND_SHANYING = "SHANYING";
    private static final String BRAND_OTHER = "OTHER";

    @Resource
    private IotMessageBus messageBus;

    @Resource
    private DeviceMapper deviceMapper;

    @Resource
    private AlarmlogMapper alarmlogMapper;

    @Resource
    private HitchlogMapper hitchlogMapper;

    @Resource
    private FeedbacklogMapper feedbacklogMapper;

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
        Object contentObj = params.get("content");
        Map<String, Object> content = contentObj instanceof Map ? (Map<String, Object>) contentObj : null;

        // 5. 计算上报时间（MySQL 用 LocalDateTime，不再用毫秒时间戳）
        LocalDateTime reportTime = message.getReportTime() != null
                ? message.getReportTime()
                : LocalDateTime.now();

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
        // DeviceDO 无 placeId 字段（只有 place 字符串），故 placeId 设为 null
        Long placeId = null;
        // 设备品牌：从 deviceTypeName 判断（海湾/山鹰/通用）
        String brand = resolveBrand(deviceTypeName);

        // 7. 解析 deviceAddress（2B hex -> int）
        Integer deviceAddr = parseDeviceAddress(deviceAddress);

        // 8. 解析 content（按品牌）
        PointInfo pointInfo = parsePointInfo(content, brand);

        // 9. 按 eventType 路由（hex 字符串不区分大小写）
        String eventTypeLower = eventType != null ? eventType.toLowerCase() : "";
        switch (eventTypeLower) {
            case "0000": // 报警
                handleAlarmEvent(message, reportTime, eventType, eventLabel, deviceAddr, pointInfo,
                        deviceName, deviceSn, deviceTypeName, companyName, placeId, placeName);
                break;
            case "0002": // 故障
                handleFaultEvent(message, reportTime, eventType, eventLabel, deviceAddr, pointInfo,
                        deviceName, deviceSn, deviceTypeName, companyName, placeId, placeName);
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
                handleFeedbackEvent(message, reportTime, eventType, deviceAddr, pointInfo,
                        deviceName, deviceSn, deviceTypeName, companyName, placeId, placeName);
                break;
            default:
                log.warn("[handleEvent][未知的 eventType={} deviceId={}]", eventType, deviceId);
        }
    }

    private void handleAlarmEvent(IotDeviceMessage message, LocalDateTime reportTime, String eventType,
                                  String eventLabel, Integer deviceAddr, PointInfo pointInfo,
                                  String deviceName, String deviceSn, String deviceTypeName,
                                  String companyName, Long placeId, String placeName) {
        String label = StrUtil.isNotBlank(eventLabel) ? eventLabel : "报警";
        // 解析失败兜底：log.warn 输出原始信息，事件仍写入（不丢数据）
        if (deviceAddr == null || pointInfo == null || pointInfo.loopAddr == null) {
            log.warn("[handleAlarmEvent][协议解析失败 deviceId={} deviceAddr={} pointInfo={} eventLabel={}]",
                    message.getDeviceId(), deviceAddr, pointInfo, eventLabel);
        }
        AlarmlogDO alarmLog = AlarmlogDO.builder()
                .deviceId(message.getDeviceId())
                .deviceName(deviceName)
                .deviceSn(deviceSn)
                .deviceTypeName(deviceTypeName)
                .companyName(companyName)
                .placeId(placeId)
                .placeName(placeName)
                .alarmTypeCode(eventType)
                .alarmTypeName(label)
                .alarmBigType(1) // 1=火警
                .deviceAddr(deviceAddr)
                .loopAddr(pointInfo != null ? pointInfo.loopAddr : null)
                .pointAddr(pointInfo != null ? pointInfo.pointAddr : null)
                .deviceCode(null) // 二次码暂未解析（海湾/泰和安品牌才有，设备上报事件不含）
                .alarmContent(label)
                .alarmTime(reportTime)
                .alarmStatus(0) // 0=未消警
                .confirmStatus(0) // 0=未确认
                .build();
        alarmlogMapper.insert(alarmLog);
        // 触发设备联系人通知（火警自动通知）
        try {
            deviceContactNotifyService.notifyByDeviceId(message.getDeviceId(), deviceName, label);
        } catch (Exception e) {
            log.error("[handleAlarmEvent][触发联系人通知失败 deviceId={}]", message.getDeviceId(), e);
        }
    }

    private void handleFaultEvent(IotDeviceMessage message, LocalDateTime reportTime, String eventType,
                                  String eventLabel, Integer deviceAddr, PointInfo pointInfo,
                                  String deviceName, String deviceSn, String deviceTypeName,
                                  String companyName, Long placeId, String placeName) {
        String label = StrUtil.isNotBlank(eventLabel) ? eventLabel : "故障";
        // 解析失败兜底
        if (deviceAddr == null || pointInfo == null || pointInfo.loopAddr == null) {
            log.warn("[handleFaultEvent][协议解析失败 deviceId={} deviceAddr={} pointInfo={} eventLabel={}]",
                    message.getDeviceId(), deviceAddr, pointInfo, eventLabel);
        }
        HitchlogDO faultLog = HitchlogDO.builder()
                .deviceId(message.getDeviceId())
                .deviceName(deviceName)
                .deviceSn(deviceSn)
                .deviceTypeName(deviceTypeName)
                .companyName(companyName)
                .placeId(placeId)
                .placeName(placeName)
                .deviceAddr(deviceAddr)
                .loopAddr(pointInfo != null ? pointInfo.loopAddr : null)
                .pointAddr(pointInfo != null ? pointInfo.pointAddr : null)
                .ctrlNo(pointInfo != null ? pointInfo.ctrlNo : null)
                .deviceCode(null)
                .hitchContent(label)
                .hitchStatus(0) // 0=未处理
                .build();
        hitchlogMapper.insert(faultLog);
        // 触发设备联系人通知（故障通知）
        try {
            deviceContactNotifyService.notifyByDeviceId(message.getDeviceId(), deviceName, label);
        } catch (Exception e) {
            log.error("[handleFaultEvent][触发联系人通知失败 deviceId={}]", message.getDeviceId(), e);
        }
    }

    private void handleFeedbackEvent(IotDeviceMessage message, LocalDateTime reportTime, String eventType,
                                     Integer deviceAddr, PointInfo pointInfo,
                                     String deviceName, String deviceSn, String deviceTypeName,
                                     String companyName, Long placeId, String placeName) {
        String label = mapEventLabel(eventType);
        // 解析失败兜底
        if (deviceAddr == null || pointInfo == null || pointInfo.loopAddr == null) {
            log.warn("[handleFeedbackEvent][协议解析失败 deviceId={} deviceAddr={} pointInfo={} eventType={}]",
                    message.getDeviceId(), deviceAddr, pointInfo, eventType);
        }
        FeedbacklogDO feedbackLog = FeedbacklogDO.builder()
                .deviceId(message.getDeviceId())
                .deviceName(deviceName)
                .deviceSn(deviceSn)
                .deviceTypeName(deviceTypeName)
                .companyName(companyName)
                .placeId(placeId)
                .placeName(placeName)
                .deviceAddr(deviceAddr)
                .loopAddr(pointInfo != null ? pointInfo.loopAddr : null)
                .pointAddr(pointInfo != null ? pointInfo.pointAddr : null)
                .ctrlNo(pointInfo != null ? pointInfo.ctrlNo : null)
                .deviceCode(null)
                .feedbackType(eventType)
                .feedbackContent(label)
                .feedbackTime(reportTime)
                .source(0) // 0=设备上报
                .build();
        feedbacklogMapper.insert(feedbackLog);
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
     * 解析 deviceAddress（2B hex -> int 控制器号）
     * <p>
     * 例如 "0001" -> 1，"00FF" -> 255
     *
     * @param addrHex 2B hex 字符串（如 "0001"）
     * @return 控制器号；null/长度不足/解析异常时返回 null
     */
    private Integer parseDeviceAddress(String addrHex) {
        if (StrUtil.isBlank(addrHex)) {
            return null;
        }
        try {
            // 兼容带空格的 hex（如 "00 01"）
            String normalized = addrHex.replace(" ", "").toUpperCase();
            if (normalized.length() < 4) {
                log.warn("[parseDeviceAddress][hex 长度不足 addrHex={}]", addrHex);
                return null;
            }
            return Integer.parseInt(normalized.substring(0, 4), 16);
        } catch (NumberFormatException e) {
            log.warn("[parseDeviceAddress][hex 解析失败 addrHex={}]", addrHex);
            return null;
        }
    }

    /**
     * 根据设备型号名称推断主机品牌
     * <p>
     * 规则：
     * <ul>
     *   <li>包含「海湾」-> 海湾 H（HAIWAN_H）</li>
     *   <li>包含「山鹰」-> 山鹰（SHANYING）</li>
     *   <li>其余 -> 通用（OTHER，青鸟/三江/利达等）</li>
     * </ul>
     *
     * @param deviceTypeName 设备型号名称（DeviceDO.deviceTypeName）
     * @return 品牌标识字符串
     */
    private String resolveBrand(String deviceTypeName) {
        if (StrUtil.isBlank(deviceTypeName)) {
            return BRAND_OTHER;
        }
        // 注意：海湾 H 优先匹配，避免「海湾」二字被通用分支捕获
        if (deviceTypeName.contains("海湾")) {
            return BRAND_HAIWAN_H;
        }
        if (deviceTypeName.contains("山鹰")) {
            return BRAND_SHANYING;
        }
        return BRAND_OTHER;
    }

    /**
     * 解析 content Map（网关侧已按品牌解码），返回 loopAddr/pointAddr/ctrlNo
     * <p>
     * 网关侧 IotFireContentCodecFactory 已根据 hostType 解码为 Map，字段因品牌而异：
     * <ul>
     *   <li>海湾 H: {loop, point}（Number 类型，2B 大端）</li>
     *   <li>山鹰: {boardNo, loop, point}（Number 类型），loopAddr = boardNo * 100 + loop</li>
     *   <li>通用: {loop, point}（String 类型，按 'P' 分割的 ASCII 文本），需尝试转 int</li>
     * </ul>
     *
     * @param content 网关侧解码后的 Map（可能为 null）
     * @param brand   品牌标识（HAIWAN_H / SHANYING / OTHER）
     * @return PointInfo 对象，解析失败时所有字段为 null
     */
    private PointInfo parsePointInfo(Map<String, Object> content, String brand) {
        PointInfo info = new PointInfo();
        if (content == null) {
            return info;
        }
        try {
            switch (brand) {
                case BRAND_HAIWAN_H:
                    // 海湾 H: loop + point（Number）
                    info.loopAddr = toIntOrNull(content.get("loop"));
                    info.pointAddr = toIntOrNull(content.get("point"));
                    break;
                case BRAND_SHANYING:
                    // 山鹰: boardNo + loop + point，loopAddr = boardNo * 100 + loop
                    Integer boardNo = toIntOrNull(content.get("boardNo"));
                    Integer loop = toIntOrNull(content.get("loop"));
                    info.pointAddr = toIntOrNull(content.get("point"));
                    if (boardNo != null && loop != null) {
                        info.loopAddr = boardNo * 100 + loop;
                    } else if (loop != null) {
                        // boardNo 缺失时退化处理
                        info.loopAddr = loop;
                    }
                    break;
                default:
                    // 通用: loop + point（可能是 String）
                    info.loopAddr = toIntOrNull(content.get("loop"));
                    info.pointAddr = toIntOrNull(content.get("point"));
                    break;
            }
        } catch (Exception e) {
            log.warn("[parsePointInfo][解析异常 content={} brand={}]", content, brand, e);
        }
        return info;
    }

    /**
     * Object -> Integer 转换（兼容 Number / String / null）
     */
    private Integer toIntOrNull(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        try {
            return Integer.parseInt(obj.toString().trim());
        } catch (NumberFormatException e) {
            log.warn("[toIntOrNull][无法转换为 int: {}]", obj);
            return null;
        }
    }

    /**
     * 点位解析结果封装
     */
    private static class PointInfo {
        Integer loopAddr;
        Integer pointAddr;
        Integer ctrlNo;

        @Override
        public String toString() {
            return "PointInfo{loopAddr=" + loopAddr + ", pointAddr=" + pointAddr + ", ctrlNo=" + ctrlNo + '}';
        }
    }

}
