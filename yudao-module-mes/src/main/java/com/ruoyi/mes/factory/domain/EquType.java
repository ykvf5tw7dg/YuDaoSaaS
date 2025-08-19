package com.ruoyi.mes.factory.domain;

import lombok.Data;

@Data
public class EquType {

    private Long id;

    private Long factoryId;
    /**
     * 车间名称
     */
    private String factoryName;
    /**
     * 车间简称
     */
    private String factoryNameAbb;
    /**
     * 设备类型名称
     */
    private String equTypeName;
    /**
     * 设备u类型简称
     */
    private String equTypeNameAbb;

}
