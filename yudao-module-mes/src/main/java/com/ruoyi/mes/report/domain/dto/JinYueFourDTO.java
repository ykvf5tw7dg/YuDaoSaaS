package com.ruoyi.mes.report.domain.dto;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * Created by FanXY on 2024/9/12
 */
@Data
public class JinYueFourDTO {

    private Long id;
    /*设备编号*/
    private String equCode;
    /*镂空编码*/
    @Excel(name = "镂空编码")
    private String emptyCode;
    /*004表阀门溯源二维码*/
    @Excel(name = "镂空编码")
    private String valveCode1;
    // 004表角阀唯一编号
    @Excel(name = "004读取唯一编号")
    private String valveNumber1;
    /*创建时间*/
    @Excel(name = "采集时间")
    private String createTime;
    // 角阀表角阀唯一编号
    private String valveNumber2;
    // 角阀表角阀二维码
    private String valveCode2;

    private String startTime;

    private String endTime;

    private String tableName;

    private String dataFrom;




}
