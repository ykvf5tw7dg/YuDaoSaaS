package cn.iocoder.yudao.module.system.api.voice.dto.send;

import lombok.Data;
import java.util.Map;

/**
 * 语音通知发送 DTO
 */
@Data
public class VoiceSendSingleReqDTO {

    /**
     * 被叫手机号
     */
    private String phone;

    /**
     * 语音模板编码
     *
     * 通过该编码从数据库查找对应的 TTS 模板 Code 和语音渠道
     */
    private String templateCode;

    /**
     * TTS 模板 Code
     *
     * 直接传入阿里云 TTS 模板 Code（已废弃，建议使用 templateCode）
     */
    private String ttsCode;

    /**
     * TTS 模板参数
     */
    private Map<String, Object> ttsParams;

}
