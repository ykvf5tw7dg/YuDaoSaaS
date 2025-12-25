package cn.iocoder.yudao.module.iot.service.rule.scene.action;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.alert.IotAlertConfigDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.rule.IotSceneRuleDO;
import cn.iocoder.yudao.module.iot.enums.alert.IotAlertReceiveTypeEnum;
import cn.iocoder.yudao.module.iot.enums.rule.IotSceneRuleActionTypeEnum;
import cn.iocoder.yudao.module.iot.service.alert.IotAlertConfigService;
import cn.iocoder.yudao.module.iot.service.alert.IotAlertRecordService;
import cn.iocoder.yudao.module.system.api.mail.MailSendApi;
import cn.iocoder.yudao.module.system.api.mail.dto.MailSendSingleToUserReqDTO;
import cn.iocoder.yudao.module.system.api.notify.NotifyMessageSendApi;
import cn.iocoder.yudao.module.system.api.notify.dto.NotifySendSingleToUserReqDTO;
import cn.iocoder.yudao.module.system.api.sms.SmsSendApi;
import cn.iocoder.yudao.module.system.api.sms.dto.send.SmsSendSingleToUserReqDTO;
import cn.iocoder.yudao.module.system.api.user.AdminUserApi;
import cn.iocoder.yudao.module.system.api.user.dto.AdminUserRespDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Nullable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * IoT 告警触发的 {@link IotSceneRuleAction} 实现类
 *
 * @author 芋道源码
 */
@Component
@Slf4j
public class IotAlertTriggerSceneRuleAction implements IotSceneRuleAction {

    @Resource
    private IotAlertConfigService alertConfigService;
    @Resource
    private IotAlertRecordService alertRecordService;

    @Resource
    private SmsSendApi smsSendApi;
    @Resource
    private MailSendApi mailSendApi;
    @Resource
    private NotifyMessageSendApi notifyMessageSendApi;
    @Resource
    private AdminUserApi adminUserApi;

    @Override
    public void execute(@Nullable IotDeviceMessage message,
                        IotSceneRuleDO rule, IotSceneRuleDO.Action actionConfig) throws Exception {
        List<IotAlertConfigDO> alertConfigs = alertConfigService.getAlertConfigListBySceneRuleIdAndStatus(
                rule.getId(), CommonStatusEnum.ENABLE.getStatus());
        if (CollUtil.isEmpty(alertConfigs)) {
            return;
        }
        alertConfigs.forEach(alertConfig -> {
            // 记录告警记录,传递场景规则ID
            alertRecordService.createAlertRecord(alertConfig, rule.getId(), message);
            // 发送告警消息
            sendAlertMessage(alertConfig, rule, message);
        });
    }

    private void sendAlertMessage(IotAlertConfigDO config, IotSceneRuleDO rule, IotDeviceMessage deviceMessage) {
        // 1. 校验接收用户和接收类型
        if (CollUtil.isEmpty(config.getReceiveUserIds()) || CollUtil.isEmpty(config.getReceiveTypes())) {
            log.warn("[sendAlertMessage][告警配置({}) 未配置接收用户或接收类型]", config.getId());
            return;
        }

        // 2. 获取接收用户信息
        List<AdminUserRespDTO> users = adminUserApi.getUserList(config.getReceiveUserIds());
        if (CollUtil.isEmpty(users)) {
            log.warn("[sendAlertMessage][告警配置({}) 接收用户不存在]", config.getId());
            return;
        }

        // 3. 构建消息模板参数
        Map<String, Object> templateParams = buildTemplateParams(config, rule, deviceMessage);

        // 4. 根据接收类型发送消息
        for (Integer receiveType : config.getReceiveTypes()) {
            if (IotAlertReceiveTypeEnum.SMS.getType().equals(receiveType)) {
                sendSmsMessages(users, templateParams, config);
            } else if (IotAlertReceiveTypeEnum.MAIL.getType().equals(receiveType)) {
                sendMailMessages(users, templateParams, config);
            } else if (IotAlertReceiveTypeEnum.NOTIFY.getType().equals(receiveType)) {
                sendNotifyMessages(users, templateParams, config);
            }
        }
    }

    /**
     * 发送短信消息
     */
    private void sendSmsMessages(List<AdminUserRespDTO> users, Map<String, Object> templateParams, IotAlertConfigDO config) {
        // 只发送给有手机号的用户
        users.stream()
                .filter(user -> StrUtil.isNotEmpty(user.getMobile()))
                .forEach(user -> {
                    try {
                        SmsSendSingleToUserReqDTO reqDTO = new SmsSendSingleToUserReqDTO();
                        reqDTO.setUserId(user.getId());
                        reqDTO.setMobile(user.getMobile());
                        reqDTO.setTemplateCode("iot_alert");
                        reqDTO.setTemplateParams(templateParams);
                        
                        Long logId = smsSendApi.sendSingleSmsToAdmin(reqDTO);
                        log.info("[sendSmsMessages][告警配置({}) 发送短信成功] userId: {}, logId: {}", 
                                config.getId(), user.getId(), logId);
                    } catch (Exception e) {
                        log.error("[sendSmsMessages][告警配置({}) 发送短信失败] userId: {}", 
                                config.getId(), user.getId(), e);
                    }
                });
    }

    /**
     * 发送邮件消息
     */
    private void sendMailMessages(List<AdminUserRespDTO> users, Map<String, Object> templateParams, IotAlertConfigDO config) {
        // 邮件发送使用 userId,由 API 内部加载用户邮箱
        // 注意:如果用户没有配置邮箱,API 内部会处理
        users.forEach(user -> {
            try {
                MailSendSingleToUserReqDTO reqDTO = new MailSendSingleToUserReqDTO();
                reqDTO.setUserId(user.getId());
                reqDTO.setTemplateCode("iot_alert");
                reqDTO.setTemplateParams(templateParams);
                
                Long logId = mailSendApi.sendSingleMailToAdmin(reqDTO);
                log.info("[sendMailMessages][告警配置({}) 发送邮件成功] userId: {}, logId: {}", 
                        config.getId(), user.getId(), logId);
            } catch (Exception e) {
                log.error("[sendMailMessages][告警配置({}) 发送邮件失败] userId: {}", 
                        config.getId(), user.getId(), e);
            }
        });
    }

    /**
     * 发送站内信消息
     */
    private void sendNotifyMessages(List<AdminUserRespDTO> users, Map<String, Object> templateParams, IotAlertConfigDO config) {
        // 站内信发送给所有配置的用户
        users.forEach(user -> {
            try {
                NotifySendSingleToUserReqDTO reqDTO = new NotifySendSingleToUserReqDTO();
                reqDTO.setUserId(user.getId());
                reqDTO.setTemplateCode("iot_alert");
                reqDTO.setTemplateParams(templateParams);
                
                Long messageId = notifyMessageSendApi.sendSingleMessageToAdmin(reqDTO);
                log.info("[sendNotifyMessages][告警配置({}) 发送站内信成功] userId: {}, messageId: {}", 
                        config.getId(), user.getId(), messageId);
            } catch (Exception e) {
                log.error("[sendNotifyMessages][告警配置({}) 发送站内信失败] userId: {}", 
                        config.getId(), user.getId(), e);
            }
        });
    }

    /**
     * 构建消息模板参数
     */
    private Map<String, Object> buildTemplateParams(IotAlertConfigDO config, IotSceneRuleDO rule, 
                                                      IotDeviceMessage deviceMessage) {
        Map<String, Object> params = new HashMap<>();
        params.put("alertName", config.getName());
        params.put("alertLevel", config.getLevel());
        params.put("sceneRuleName", rule.getName());
        params.put("triggerTime", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        
        if (deviceMessage != null) {
            params.put("deviceId", deviceMessage.getDeviceId());
        }
        
        return params;
    }

    @Override
    public IotSceneRuleActionTypeEnum getType() {
        return IotSceneRuleActionTypeEnum.ALERT_TRIGGER;
    }

}
