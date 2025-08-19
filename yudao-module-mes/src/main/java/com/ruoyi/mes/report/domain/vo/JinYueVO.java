package com.ruoyi.mes.report.domain.vo;

import lombok.Data;

/**
 * Created by FanXY on 2024/9/12
 */
@Data
public class JinYueVO {

    private Long id;
    /*图片id*/
    private String imgId;
    /*设备编号*/
    private String equCode;
    /*编号*/
    private String productNumber;
    /*溯源一维码*/
    private String barCode;
    /*气瓶溯源二维码*/
    private String qrCode;
    /*阀门溯源二维码*/
    private String valveCode;
    /*厂家*/
    private String sendObject;
    /*镂空编码*/
    private String emptyCode;
    /*镂空码是否重复*/
    private String isRepeat;
    /*镂空码是否缺失 12位数字*/
    private String isDeletion;
    /*镂空码图*/
    private String imagePath1;
    /*阀门码图*/
    private String imagePath2;
    /*瓶身二维码图*/
    private String imagePath3;
    /*其他一*/
    private String imagePath4;
    /*其他二*/
    private String imagePath5;
    /*图片路径*/
    private String imagePath;
    /*创建时间*/
    private String createTime;
    /*保存本地地址*/
    private String localPath;

    private String startTime;

    private String endTime;
    /*客户名称*/
    private String customerName;
    /*产权标识*/
    private String propertySign;

}
