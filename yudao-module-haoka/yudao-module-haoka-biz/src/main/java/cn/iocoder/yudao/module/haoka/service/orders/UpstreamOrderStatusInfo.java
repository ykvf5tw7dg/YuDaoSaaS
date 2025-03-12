package cn.iocoder.yudao.module.haoka.service.orders;

import lombok.Data;

@Data
public class UpstreamOrderStatusInfo {

    /**
     * 物流公司名称
     */
    private String trackingCompany;

    /**
     * 物流单号
     */
    private String trackingNumber;

    /**
     * 生产号码
     */
    private String planMobileProduced;
}
