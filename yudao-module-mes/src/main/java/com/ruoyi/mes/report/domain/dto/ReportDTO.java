package com.ruoyi.mes.report.domain.dto;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import javax.xml.ws.WebEndpoint;

/**
 * Created by FanXY on 2024/8/26
 */
@Data
public class ReportDTO {

    private String id;
    /*扫码机编号*/
    @Excel(name = "扫码机编号")
    private String equCode;
    /*镂空编码*/
    @Excel(name = "镂空编码")
    private String emptyCode;
    /*溯源一维码*/
    @Excel(name = "上传设备发送一维码")
    private String barCode;
    /*mes溯源一维码*/
    @Excel(name = "MES识别一维码")
    private String mesBarCode;
    /*二维码*/
    @Excel(name = "上传设备发送二维码")
    private String qrCode;
    /*mes二维码*/
    private String mesQrCode;
    /*阀门二维码*/
    @Excel(name = "瓶阀二维码")
    private String valveCode;
    /*图片*/
    private String image;
    /*气瓶二维码厂家名称*/
    @Excel(name = "上传设备发送软件厂商名称")
    private String sendObject;
    @Excel(name = "mes解析软件厂商名称")
    private String mesSendObject;
    /*mes加工设备编号*/
    @Excel(name = "mes加工设备编号")
    private String mesCode;
    /*加工设备名称*/
    private String mesName;
    /*加工时间*/
    private String createTime;
    /*民生表*/
    private String tableName;
    /*mes数采base表*/
    private String mesTableName;
    /*mes数采other表*/
    private String mesOtherTableName;
    /*mes创建时间*/
    @Excel(name = "加工时间")
    private String mesUpdateTime;
    /*镂空码图*/
    @Excel(name = "镂空码图")
    private String imagePath1;
    /*阀门码图*/
    @Excel(name = "阀门码图")
    private String imagePath2;
    /*瓶身二维码图*/
    @Excel(name = "瓶身二维码图")
    private String imagePath3;
    /*其他一*/
    @Excel(name = "其他一")
    private String imagePath4;
    /*其他二*/
    @Excel(name = "其他二")
    private String imagePath5;
    private String mesId;
    private String difference;

    private String valveNum;

    private String codeStart;

    private String codeEnd;

    private String startTime;

    private String endTime;

    private String tableName1;

    private String mesTableName1;

    private String mesOtherTableName1;
}
