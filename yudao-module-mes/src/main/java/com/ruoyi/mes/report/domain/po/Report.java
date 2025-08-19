package com.ruoyi.mes.report.domain.po;

import lombok.Data;

/**
 * Created by FanXY on 2024/8/26
 */
@Data
public class Report {

    private String id;
    /*扫码机编号*/
    private String equCode;
    /*镂空编码*/
    private String emptyCode;
    /*溯源一维码*/
    private String barCode;
    /*mes溯源一维码*/
    private String mesBarCode;
    /*二维码*/
    private String qrCode;
    /*mes二维码*/
    private String mesQrCode;
    /*阀门二维码*/
    private String valveCode;
    /*图片*/
    private String image;
    /*气瓶二维码厂家名称*/
    private String sendObject;
    /*mes加工设备编号*/
    private String mesCode;
    /*加工设备名称*/
    private String mesName;
    /*加工时间*/
    private String createTime;

}
