package cn.iocoder.yudao.module.fire.service.devicecontact;

import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;
import cn.iocoder.yudao.module.system.api.sms.SmsSendApi;
import cn.iocoder.yudao.module.system.api.sms.dto.send.SmsSendSingleToUserReqDTO;
import cn.iocoder.yudao.module.system.api.voice.VoiceSendApi;
import cn.iocoder.yudao.module.system.api.voice.dto.send.VoiceSendSingleReqDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 设备联系人通知发送 Service
 * <p>
 * 根据设备编号查询联系人列表，按通知开关发送短信和语音通知。
 *
 * @author eli
 */
@Slf4j
@Service
public class DeviceContactNotifyService {

    /**
     * 火警报警短信模板编号
     * TODO 后续需配置实际的短信模板编号
     */
    private static final String FIRE_ALARM_SMS_TEMPLATE_CODE = "fire_alarm_notify";

    /**
     * 火警报警语音模板编号
     * TODO 后续需配置实际的语音模板编号
     */
    private static final String FIRE_ALARM_VOICE_TEMPLATE_CODE = "fire_alarm_notify";

    @Resource
    private DeviceContactService deviceContactService;

    @Resource
    private SmsSendApi smsSendApi;

    @Resource
    private VoiceSendApi voiceSendApi;

    /**
     * 根据设备编号通知所有联系人
     * <p>
     * 筛选 sms_notify=true 的联系人发送短信，
     * 筛选 phone_notify=true 的联系人拨打语音电话。
     *
     * @param deviceId       设备编号
     * @param deviceName     设备名称
     * @param alarmTypeName  报警类型名称（如"报警"、"故障"）
     */
    public void notifyByDeviceId(Long deviceId, String deviceName, String alarmTypeName) {
        if (deviceId == null) {
            return;
        }
        List<DeviceContactDO> contacts = deviceContactService.getDeviceContactListByDeviceId(deviceId);
        if (contacts == null || contacts.isEmpty()) {
            log.info("[notifyByDeviceId][设备({}) 无联系人，跳过通知]", deviceId);
            return;
        }
        for (DeviceContactDO contact : contacts) {
            // 短信通知
            if (Boolean.TRUE.equals(contact.getSmsNotify())) {
                sendSmsNotify(contact, deviceName, alarmTypeName);
            }
            // 语音通知
            if (Boolean.TRUE.equals(contact.getPhoneNotify())) {
                sendVoiceNotify(contact, deviceName, alarmTypeName);
            }
        }
    }

    private void sendSmsNotify(DeviceContactDO contact, String deviceName, String alarmTypeName) {
        try {
            Map<String, Object> templateParams = new HashMap<>();
            templateParams.put("deviceName", deviceName != null ? deviceName : "未知设备");
            templateParams.put("alarmType", alarmTypeName != null ? alarmTypeName : "告警");
            templateParams.put("name", contact.getName());
            SmsSendSingleToUserReqDTO smsReq = new SmsSendSingleToUserReqDTO();
            // 设备联系人为外部手机号，非系统用户，直接设置 mobile
            smsReq.setMobile(contact.getPhone());
            smsReq.setTemplateCode(FIRE_ALARM_SMS_TEMPLATE_CODE);
            smsReq.setTemplateParams(templateParams);
            smsSendApi.sendSingleSmsToAdmin(smsReq);
            log.info("[sendSmsNotify][短信发送成功 phone={}]", contact.getPhone());
        } catch (Exception e) {
            log.error("[sendSmsNotify][短信发送失败 phone={}]", contact.getPhone(), e);
        }
    }

    private void sendVoiceNotify(DeviceContactDO contact, String deviceName, String alarmTypeName) {
        try {
            Map<String, Object> ttsParams = new HashMap<>();
            ttsParams.put("deviceName", deviceName != null ? deviceName : "未知设备");
            ttsParams.put("alarmType", alarmTypeName != null ? alarmTypeName : "告警");
            ttsParams.put("name", contact.getName());
            VoiceSendSingleReqDTO voiceReq = new VoiceSendSingleReqDTO();
            voiceReq.setPhone(contact.getPhone());
            // 通过 templateCode 查找语音模板和渠道配置
            voiceReq.setTemplateCode(FIRE_ALARM_VOICE_TEMPLATE_CODE);
            voiceReq.setTtsParams(ttsParams);
            voiceSendApi.sendSingleVoiceCall(voiceReq);
            log.info("[sendVoiceNotify][语音呼叫成功 phone={}]", contact.getPhone());
        } catch (Exception e) {
            log.error("[sendVoiceNotify][语音呼叫失败 phone={}]", contact.getPhone(), e);
        }
    }

}
