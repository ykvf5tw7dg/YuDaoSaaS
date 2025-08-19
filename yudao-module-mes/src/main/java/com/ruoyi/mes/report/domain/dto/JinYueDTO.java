package com.ruoyi.mes.report.domain.dto;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.mes.report.service.EquCodeAble;
import lombok.Data;

/**
 * Created by FanXY on 2024/9/12
 */
@Data
public class JinYueDTO implements EquCodeAble {

    private Long id;
    /*图片id*/
    private String imgId;
    /*设备编号*/
    @Excel(name = "编号")
    private String equCode;
    /*编号*/
    private String productNumber;
    /*溯源一维码*/
    @Excel(name = "气瓶一维码")
    private String barCode;
    /*气瓶溯源二维码*/
    @Excel(name = "气瓶二维码")
    private String qrCode;
    /*阀门溯源二维码*/
    @Excel(name = "瓶阀二维码")
    private String valveCode;
    /*厂家*/
    @Excel(name = "软件厂商")
    private String sendObject;
    /*镂空编码*/
    @Excel(name = "气瓶编号")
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
    @Excel(name = "录入时间")
    private String createTime;
    /*保存本地地址*/
    private String localPath;
    private String tableName;
    /*数据来源*/
    @Excel(name = "数据来源")
    private String dataFrom;

    private String createBy;
    private String startTime;
    private String endTime;
    @Excel(name = "客户名称")
    private String customerName;
    @Excel(name = "产权标识")
    private String propertySign;

}
