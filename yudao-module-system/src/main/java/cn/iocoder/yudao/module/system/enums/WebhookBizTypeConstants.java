package cn.iocoder.yudao.module.system.enums;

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
    enum Platform{
        DING_DING("DINGDING", "0"),
        QW("QW", "1"),
        FEI_SHU("FEI_SHU", "2");

        private final String platform;
        private final String type;
        Platform(String platform, String value) {
            this.platform = platform;
            this.type = value;
        }

        public String getPlatform() {
            return platform;
        }

        public String getType() {
            return type;
        }
    }
}
