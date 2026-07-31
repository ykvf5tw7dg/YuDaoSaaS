package cn.iocoder.yudao.module.fire.service.devicecontact;

import cn.iocoder.yudao.module.fire.dal.dataobject.companycontact.CompanyContactDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.devicecontact.DeviceContactDO;
import cn.iocoder.yudao.module.fire.dal.mysql.companycontact.CompanyContactMapper;
import cn.iocoder.yudao.module.system.api.sms.SmsSendApi;
import cn.iocoder.yudao.module.system.api.sms.dto.send.SmsSendSingleToUserReqDTO;
import cn.iocoder.yudao.module.system.api.voice.VoiceSendApi;
import cn.iocoder.yudao.module.system.api.voice.dto.send.VoiceSendSingleReqDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 设备联系人通知发送 Service
 * <p>
 * 根据设备编号查询联系人列表，按两级通知开关发送短信和语音通知。
 * <p>
 * 两级开关判定规则：
 * <ul>
 *   <li>有效短信 = 企业级.smsNotify AND 设备级.smsNotify</li>
 *   <li>有效电话 = 企业级.phoneNotify AND 设备级.phoneNotify</li>
 * </ul>
 * 企业级开关关闭则不通知；通知手机号/姓名取企业联系人实时值。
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
    private CompanyContactMapper companyContactMapper;

    @Resource
    private SmsSendApi smsSendApi;

    @Resource
    private VoiceSendApi voiceSendApi;

    /**
     * 根据设备编号通知所有联系人
     * <p>
     * 短信筛选条件：企业级.smsNotify=true 且 设备级.smsNotify=true
     * 电话筛选条件：企业级.phoneNotify=true 且 设备级.phoneNotify=true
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

        // 批量查企业联系人，构建 companyContactId -> CompanyContactDO 映射
        List<Long> companyContactIds = contacts.stream()
                .map(DeviceContactDO::getCompanyContactId)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
        Map<Long, CompanyContactDO> companyContactMap = new HashMap<>();
        if (!companyContactIds.isEmpty()) {
            List<CompanyContactDO> companyContacts = companyContactMapper.selectByIds(companyContactIds);
            for (CompanyContactDO cc : companyContacts) {
                companyContactMap.put(cc.getId(), cc);
            }
        }

        for (DeviceContactDO contact : contacts) {
            CompanyContactDO companyContact = companyContactMap.get(contact.getCompanyContactId());
            if (companyContact == null) {
                // 企业联系人已被删除，跳过通知
                log.warn("[notifyByDeviceId][设备联系人({}) 引用的企业联系人({}) 不存在，跳过]",
                        contact.getId(), contact.getCompanyContactId());
                continue;
            }
            // 实时取企业联系人的最新姓名/电话
            String notifyName = companyContact.getName();
            String notifyPhone = companyContact.getPhone();
            // 两级开关判定：企业级 AND 设备级
            boolean smsEnabled = Boolean.TRUE.equals(companyContact.getSmsNotify())
                    && Boolean.TRUE.equals(contact.getSmsNotify());
            boolean phoneEnabled = Boolean.TRUE.equals(companyContact.getPhoneNotify())
                    && Boolean.TRUE.equals(contact.getPhoneNotify());
            // 短信通知
            if (smsEnabled) {
                sendSmsNotify(notifyName, notifyPhone, deviceName, alarmTypeName);
            }
            // 语音通知
            if (phoneEnabled) {
                sendVoiceNotify(notifyName, notifyPhone, deviceName, alarmTypeName);
            }
        }
    }

    private void sendSmsNotify(String name, String phone, String deviceName, String alarmTypeName) {
        try {
            Map<String, Object> templateParams = new HashMap<>();
            templateParams.put("deviceName", deviceName != null ? deviceName : "未知设备");
            templateParams.put("alarmType", alarmTypeName != null ? alarmTypeName : "告警");
            templateParams.put("name", name);
            SmsSendSingleToUserReqDTO smsReq = new SmsSendSingleToUserReqDTO();
            // 设备联系人为外部手机号，非系统用户，直接设置 mobile
            smsReq.setMobile(phone);
            smsReq.setTemplateCode(FIRE_ALARM_SMS_TEMPLATE_CODE);
            smsReq.setTemplateParams(templateParams);
            smsSendApi.sendSingleSmsToAdmin(smsReq);
            log.info("[sendSmsNotify][短信发送成功 phone={}]", phone);
        } catch (Exception e) {
            log.error("[sendSmsNotify][短信发送失败 phone={}]", phone, e);
        }
    }

    private void sendVoiceNotify(String name, String phone, String deviceName, String alarmTypeName) {
        try {
            Map<String, Object> ttsParams = new HashMap<>();
            ttsParams.put("deviceName", deviceName != null ? deviceName : "未知设备");
            ttsParams.put("alarmType", alarmTypeName != null ? alarmTypeName : "告警");
            ttsParams.put("name", name);
            VoiceSendSingleReqDTO voiceReq = new VoiceSendSingleReqDTO();
            voiceReq.setPhone(phone);
            // 通过 templateCode 查找语音模板和渠道配置
            voiceReq.setTemplateCode(FIRE_ALARM_VOICE_TEMPLATE_CODE);
            voiceReq.setTtsParams(ttsParams);
            voiceSendApi.sendSingleVoiceCall(voiceReq);
            log.info("[sendVoiceNotify][语音呼叫成功 phone={}]", phone);
        } catch (Exception e) {
            log.error("[sendVoiceNotify][语音呼叫失败 phone={}]", phone, e);
        }
    }

}
