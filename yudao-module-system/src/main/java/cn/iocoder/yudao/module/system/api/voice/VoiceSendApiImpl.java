package cn.iocoder.yudao.module.system.api.voice;

import cn.iocoder.yudao.module.system.api.voice.dto.send.VoiceSendSingleReqDTO;
import cn.iocoder.yudao.module.system.dal.dataobject.voice.VoiceTemplateDO;
import cn.iocoder.yudao.module.system.framework.voice.client.AliyunVoiceClient;
import cn.iocoder.yudao.module.system.service.voice.VoiceTemplateService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 语音通知发送 API 实现类
 * <p>
 * 根据 templateCode 从数据库查找语音模板，获取 TTS 模板 Code 和渠道编号，
 * 再通过 AliyunVoiceClient 发起呼叫。
 */
@Slf4j
@Service
public class VoiceSendApiImpl implements VoiceSendApi {

    @Resource
    private AliyunVoiceClient aliyunVoiceClient;

    @Resource
    private VoiceTemplateService voiceTemplateService;

    @Override
    public String sendSingleVoiceCall(VoiceSendSingleReqDTO reqDTO) {
        // 直接传 ttsCode 的方式已废弃，改用 templateCode 查 DB
        if (reqDTO.getTtsCode() != null && !reqDTO.getTtsCode().isEmpty()) {
            log.warn("[VoiceSendApiImpl] 直接传 ttsCode 调用已废弃，请改用 templateCode");
            return null;
        }
        // 根据 templateCode 查模板
        VoiceTemplateDO template = voiceTemplateService.getVoiceTemplateByCode(reqDTO.getTemplateCode());
        if (template == null) {
            log.warn("[VoiceSendApiImpl] 语音模板不存在 templateCode={}", reqDTO.getTemplateCode());
            return null;
        }
        // 调用 AliyunVoiceClient，通过模板关联的 channelId 获取渠道配置
        return aliyunVoiceClient.singleCallByTts(
                template.getChannelId(),
                reqDTO.getPhone(),
                template.getTtsCode(),
                reqDTO.getTtsParams()
        );
    }

}
