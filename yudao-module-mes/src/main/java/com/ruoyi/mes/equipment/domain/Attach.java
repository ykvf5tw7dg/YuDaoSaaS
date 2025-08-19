package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

public class Attach extends BaseEntity {
    private Integer id;

    @Excel(name = "备件名称")
    private String attachName;
    @Excel(name = "所属设备")
    private String equName;
    @Excel(name = "备件数量")
    private Integer attachNumber;
    @Excel(name = "备件仓库")
    private String attchWms;

    private String attachCode;
    private String status;
    private Integer numberWarn;

    public String getAttachCode() {
        return attachCode;
    }

    public void setAttachCode(String attachCode) {
        this.attachCode = attachCode;
    }

    public Integer getNumberWarn() {
        return numberWarn;
    }

    public void setNumberWarn(Integer numberWarn) {
        this.numberWarn = numberWarn;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getAttachName() {
        return attachName;
    }

    public void setAttachName(String attachName) {
        this.attachName = attachName == null ? null : attachName.trim();
    }

    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName == null ? null : equName.trim();
    }

    public Integer getAttachNumber() {
        return attachNumber;
    }

    public void setAttachNumber(Integer attachNumber) {
        this.attachNumber = attachNumber;
    }

    public String getAttchWms() {
        return attchWms;
    }

    public void setAttchWms(String attchWms) {
        this.attchWms = attchWms == null ? null : attchWms.trim();
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }
}
