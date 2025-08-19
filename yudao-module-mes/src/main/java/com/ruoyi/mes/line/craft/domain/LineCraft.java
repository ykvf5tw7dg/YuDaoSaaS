package com.ruoyi.mes.line.craft.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class LineCraft extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private String craftId;

    private String craftName;

    /**  */
    private String materialCode;

    /**  */
    private String materialName;

    private String stockNum;

    /**  */
    private String useNum;

    private String useableNum;

    private String batchNumber;

    private String taskTime;


    public String getCraftId() {
        return craftId;
    }

    public void setCraftId(String craftId) {
        this.craftId = craftId;
    }

    public String getCraftName() {
        return craftName;
    }

    public void setCraftName(String craftName) {
        this.craftName = craftName;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getStockNum() {
        return stockNum;
    }

    public void setStockNum(String stockNum) {
        this.stockNum = stockNum;
    }

    public String getUseNum() {
        return useNum;
    }

    public void setUseNum(String useNum) {
        this.useNum = useNum;
    }

    public String getUseableNum() {
        return useableNum;
    }

    public void setUseableNum(String useableNum) {
        this.useableNum = useableNum;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getTaskTime() {
        return taskTime;
    }

    public void setTaskTime(String taskTime) {
        this.taskTime = taskTime;
    }
}
