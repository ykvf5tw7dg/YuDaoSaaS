package cn.iocoder.yudao.module.system.enums.webhook;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author jingliushuishen
 * {@code @datetime} 2025/7/30 14:03
 */
@Getter
@AllArgsConstructor
public enum WebhookBizPlatformEnum {
    DING_DING("DINGDING", "0"),
    QW("QW", "1"),
    FEI_SHU("FEI_SHU", "2");

    private final String platform;
    private final String type;
}
