package com.ruoyi.mes.common.domain;

import lombok.Data;

/**
 * 新标准角阀
 * Created by FanXY on 2024/10/31
 */
@Data
public class ValveNew {

    private Long id;

    /* 电子合格证编号  */
    private String certCode;
    /* 制造唯一编码 */
    private String valveNum;

    // batchCertUrl 批量质量证明书

    /* 检验人  */
    private String checkBy;
    /* 检验日期  */
    private String checkDate;
    /* 生产时间，yyyy-MM-dd HH:mm:ss  */
    private String productionDate;
    /* 产品代码 */
    private String productCode;
    /* 产品名称  */
    private String productName;
    /* 产品型号  */
    private String model;
    /* 公称压力  */
    private String nominalPressure;
    /* 部件材料  */
    private String material;
    /* 设计年限  */
    private String durableYears;

    // minDurableYears 最小设计年限

    /* 制造标准  */
    private String standard;
    /* 产品描述  */
    private String certExplain;
    /* 适用温度  */
    private String temperature;
    /* 适用介质  */
    private String medium;
    /* 制造厂商  */
    private String factoryName;
    /* 制造许可证编号  */
    private String licenseKey;
    /* 制造许可证文件  */
    private String licenseUrl;
    /* 手轮二维码  */
    private String shortCode;
    /* 特种设备试验证书  */
    private String certUrl;
    /* 公称通径  */
    private String diameter;
    /* 设计重量  */
    private String weight;
    /* 检验印章  */
    private String sealUrl;
    /* 开始时间  */
    private String startDate;
    /* 结束时间  */
    private String endDate;

    private String qrcodeType;

    private String updateTime;

    private String batchCertUrl;

}
