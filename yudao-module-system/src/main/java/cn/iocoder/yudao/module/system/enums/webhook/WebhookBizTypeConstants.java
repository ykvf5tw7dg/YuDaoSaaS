package cn.iocoder.yudao.module.system.enums.webhook;

import lombok.Getter;

/**
 * @author binny1024
 * {@code @datetime} 2025/6/30 08:55
 */
public interface WebhookBizTypeConstants {
    String DD_WEBHOOK_BIZ_NAME_DD = "dd_";
    String DD_WEBHOOK_BIZ_NAME_QW = "qw_";
    String DD_WEBHOOK_BIZ_NAME_FEI_SHU = "fs_";
    interface BizName{
        String ORDER_CREATED_DD = DD_WEBHOOK_BIZ_NAME_DD +"order_created";
        String ORDER_CREATED_QW = DD_WEBHOOK_BIZ_NAME_QW +"order_created";
        String ORDER_CREATED_SF = DD_WEBHOOK_BIZ_NAME_FEI_SHU +"order_created";
    }
}
