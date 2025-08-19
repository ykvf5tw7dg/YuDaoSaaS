package com.ruoyi.mes.line.receive.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class LineReceive extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private String receiveCode;

    /**  */
    private String materialCode;

    /**  */
    private String materialName;
    /**  */
    private String receiveNum;//原来的数量

    /**  */
    private String receiveType;

    /**  */
    private String batchNumber;

    /**  */
    private String warehouseTime;

    private String returnNum;//退回数量

    private String leaveNum;//剩余数量


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReceiveCode() {
        return receiveCode;
    }

    public void setReceiveCode(String receiveCode) {
        this.receiveCode = receiveCode;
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

    public String getReceiveNum() {
        return receiveNum;
    }

    public void setReceiveNum(String receiveNum) {
        this.receiveNum = receiveNum;
    }

    public String getReceiveType() {
        return receiveType;
    }

    public void setReceiveType(String receiveType) {
        this.receiveType = receiveType;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getWarehouseTime() {
        return warehouseTime;
    }

    public void setWarehouseTime(String warehouseTime) {
        this.warehouseTime = warehouseTime;
    }

    public String getReturnNum() {
        return returnNum;
    }

    public void setReturnNum(String returnNum) {
        this.returnNum = returnNum;
    }

    public String getLeaveNum() {
        return leaveNum;
    }

    public void setLeaveNum(String leaveNum) {
        this.leaveNum = leaveNum;
    }

    @Override
    public String toString() {
        return "LineReceive{" +
                "id=" + id +
                ", receiveCode='" + receiveCode + '\'' +
                ", materialCode=" + materialCode +
                ", materialName='" + materialName + '\'' +
                ", receiveNum='" + receiveNum + '\'' +
                ", receiveType='" + receiveType + '\'' +
                ", batchNumber='" + batchNumber + '\'' +
                ", warehouseTime='" + warehouseTime + '\'' +
                '}';
    }
}
