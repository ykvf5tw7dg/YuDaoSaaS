package com.ruoyi.mes.report.domain.dto;

import lombok.Data;

/**
 * Created by FanXY on 2024/9/12
 */
@Data
public class CollectDTO {

    /*设备编号*/
    private String macNo;
    /*设备名称*/
    private String macName;
    /*设备状态*/
    private String workStatus;
    /*通电*/
    private String workMode;
    /*产量*/
    private String produceNum;
    /*通电时间*/
    private String macPowerOnCountTime;
    /*运行时间*/
    private String macRunCountTime;
    /*一维码*/
    private String A1;
    /*二维码*/
    private String A2;
    /*创建时间*/
    private String updateTime;
    private Long id;
}
