package cn.iocoder.yudao.module.system.framework.voice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * 阿里云语音通知配置
 */
@Validated
@ConfigurationProperties(prefix = "yudao.voice")
@Data
public class VoiceProperties {

    /**
     * 是否启用
     */
    private boolean enabled = false;

    /**
     * 阿里云 AccessKeyId
     */
    private String accessKeyId;

    /**
     * 阿里云 AccessKeySecret
     */
    private String accessKeySecret;

    /**
     * 默认 TTS 模板 Code（文本转语音模板）
     */
    private String defaultTtsCode;

    /**
     * 被叫显号（阿里云语音号码）
     */
    private String calledShowNumber;

}
