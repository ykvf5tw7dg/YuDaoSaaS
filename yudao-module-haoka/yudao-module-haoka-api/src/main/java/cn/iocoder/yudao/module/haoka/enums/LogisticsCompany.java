package cn.iocoder.yudao.module.haoka.enums;

public enum LogisticsCompany {
    SHUNFENG(44L, "顺丰快递", "shunfeng"),
    YUANTONG(85L, "圆通快递", "yuantong"),
    ZHONGTONG(115L, "中通快递", "zhongtong"),
    YOUSU(117L, "优速快递", "youshuwuliu"),
    EMS(118L, "邮政EMS", "ems"),
    JD(120L, "京东配送", "jd"),
    YUNDA(121L, "韵达快递", "yunda"),
    ZHAIJISONG(129L, "宅急送快递", "zhaijisong"),
    DEBANG(131L, "德邦快递", "debangwuliu"),
    POST(132L, "邮政快递包裹", "youzhengguonei"),
    SUER(155L, "速尔快递", "suer"),
    CAINIAO(191L, "菜鸟物流", "danniao"),
    BAISHI(204L, "百世快递", "baishiwuliu"),
    JINGGUANG(281L, "京广速递", "jinguangsudikuaijian"),
    SHENTONG(1001L, "申通快递", "shentong"),
    DANNIAO(500L, "丹鸟快递", "danniao"),
    // 其他未匹配的物流公司
    QUANFENG(116L, "全峰快递", "xiaoshidayun"),
    TIANTIAN(119L, "天天快递", "xiaoshidayun"),
    KUAIJIE(122L, "快捷快递", "xiaoshidayun"),
    GUOTONG(124L, "国通快递", "xiaoshidayun"),
    NO_LOGISTICS(1000L, "无需物流", "xiaoshidayun"),
    XIANXIA(1004L, "线下派送", "xiaoshidayun"),
    PROVINCE_SELF(1002L, "省公司自建物流", "xiaoshidayun"),
    PROVINCE_SELF2(10002L, "省公司自建物流", "xiaoshidayun");

    private final Long ourCode;
    private final String ourName;
    private final String otherCode;

    LogisticsCompany(Long ourCode, String ourName, String otherCode) {
        this.ourCode = ourCode;
        this.ourName = ourName;
        this.otherCode = otherCode;
    }

    public static String getOtherSystemCode(Long ourCode) {
        for (LogisticsCompany company : values()) {
            if (company.ourCode == ourCode) {
                return company.otherCode;
            }
        }
        return null;
    }
    public static String getOtherSystemName(Long ourCode) {
        for (LogisticsCompany company : values()) {
            if (company.ourCode == ourCode) {
                return company.name();
            }
        }
        return null;
    }


    // Getter方法
    public Long getOurCode() { return ourCode; }
    public String getOurName() { return ourName; }
    public String getOtherCode() { return otherCode; }
}