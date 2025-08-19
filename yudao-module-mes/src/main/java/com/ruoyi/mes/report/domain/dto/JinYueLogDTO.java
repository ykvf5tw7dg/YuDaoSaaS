package com.ruoyi.mes.report.domain.dto;

import com.ruoyi.common.annotation.Excel;
import lombok.Data;

/**
 * Created by FanXY on 2024/9/15
 */
@Data
public class JinYueLogDTO {

    private Long id;
    @Excel(name = "标题")
    private String title;
    private String oldData;
    @Excel(name = "原镂空码")
    private String oldEmptyCode;
    @Excel(name = "原一维码")
    private String oldBarCode;
    @Excel(name = "原二维码")
    private String oldQrCode;
    @Excel(name = "原瓶阀二维码")
    private String oldValveCode;
    @Excel(name = "原软件厂商")
    private String oldSendObject;
    private String newData;
    @Excel(name = "新镂空码")
    private String newEmptyCode;
    @Excel(name = "新一维码")
    private String newBarCode;
    @Excel(name = "新二维码")
    private String newQrCode;
    @Excel(name = "新瓶阀二维码")
    private String newValveCode;
    @Excel(name = "新软件厂商")
    private String newSendObject;
    @Excel(name = "修改时间")
    private String updateTime;
    @Excel(name = "修改人")
    private String updateBy;

    public JinYueLogDTO() {

    }

    public JinYueLogDTO(String[] args) {
        this.oldEmptyCode = args[0];
        this.oldBarCode = args[1];
        this.oldQrCode = args[2];
        this.oldValveCode = args[3];
        this.oldSendObject = args[4];
        this.newEmptyCode = args[5];
        this.newBarCode = args[6];
        this.newQrCode = args[7];
        this.newValveCode = args[8];
        this.newSendObject = args[9];
        this.title = args[10];
        this.updateTime = args[11];
        this.updateBy = args[12];
    }
}
