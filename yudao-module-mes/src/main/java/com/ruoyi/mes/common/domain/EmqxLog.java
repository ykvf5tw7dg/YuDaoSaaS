package com.ruoyi.mes.common.domain;


import com.ruoyi.common.annotation.Excel;

public class EmqxLog {
    /** 设备名称 */
    @Excel(name = "设备名称")
    private String equName;

    /** 设备类型 */
    @Excel(name = "设备类型")
    private String equCode;


    /** 设备类型 */
    @Excel(name = "设备类型")
    private String workStatus;

    /** 设备型号 */
    @Excel(name = "设备型号")
    private String equModel;
    /** 设备型号 */

    @Excel(name = "设备型号")
    private String updateTime;

    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName;
    }

    public String getEquCode() {
        return equCode;
    }

    public void setEquCode(String equCode) {
        this.equCode = equCode;
    }

    public String getWorkStatus() {
        return workStatus;
    }

    public void setWorkStatus(String workStatus) {
        this.workStatus = workStatus;
    }

    public String getEquModel() {
        return equModel;
    }

    public void setEquModel(String equModel) {
        this.equModel = equModel;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
}
