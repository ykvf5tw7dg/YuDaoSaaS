package com.ruoyi.mes.common.domain;

import lombok.Data;

/**
 * 采码
 * Created by FanXY on 2024/9/6
 */
@Data
public class Upload {



    private Long imgID;
    private String equCode;
    private String productNumber;
    private String barCode;
    private String qrCode;
    private String valveCode;
    private String sendObject;
    private String emptyCode;
    private String imagePath;
    // 角阀唯一编号
    private String valveNumber;

}
