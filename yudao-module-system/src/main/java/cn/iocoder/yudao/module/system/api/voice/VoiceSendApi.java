package cn.iocoder.yudao.module.system.api.voice;

import cn.iocoder.yudao.module.system.api.voice.dto.send.VoiceSendSingleReqDTO;

/**
 * 语音通知发送 API
 */
public interface VoiceSendApi {

    /**
     * 发送单条语音呼叫
     *
     * @param reqDTO 发送请求
     * @return 呼叫记录 ID（阿里云返回的 CallId），失败返回 null
     */
    String sendSingleVoiceCall(VoiceSendSingleReqDTO reqDTO);

}
