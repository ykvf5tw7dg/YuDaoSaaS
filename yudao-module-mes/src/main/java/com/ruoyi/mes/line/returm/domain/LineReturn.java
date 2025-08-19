package com.ruoyi.mes.line.returm.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class LineReturn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private String returnCode;

    private String issueCode;

    private String returnType;

    /**  */
    private String materialCode;

    /**  */
    private String materialName;
    /**  */
    private String issueNum;


    private String returnNum;


    /**  */
    private String batchNumber;


    private String craftId;

    private String craftName;

    private String applyId;

    private String applyName;

    private String status;

    private String result;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(String returnCode) {
        this.returnCode = returnCode;
    }

    public String getIssueCode() {
        return issueCode;
    }

    public void setIssueCode(String issueCode) {
        this.issueCode = issueCode;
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

    public String getIssueNum() {
        return issueNum;
    }

    public void setIssueNum(String issueNum) {
        this.issueNum = issueNum;
    }

    public String getReturnNum() {
        return returnNum;
    }

    public void setReturnNum(String returnNum) {
        this.returnNum = returnNum;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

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

    public String getApplyId() {
        return applyId;
    }

    public void setApplyId(String applyId) {
        this.applyId = applyId;
    }

    public String getApplyName() {
        return applyName;
    }

    public void setApplyName(String applyName) {
        this.applyName = applyName;
    }

    public String getReturnType() {
        return returnType;
    }

    public void setReturnType(String returnType) {
        this.returnType = returnType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "LineReturn{" +
                "id=" + id +
                ", returnCode='" + returnCode + '\'' +
                ", issueCode='" + issueCode + '\'' +
                ", returnType='" + returnType + '\'' +
                ", materialCode='" + materialCode + '\'' +
                ", materialName='" + materialName + '\'' +
                ", issueNum='" + issueNum + '\'' +
                ", returnNum='" + returnNum + '\'' +
                ", batchNumber='" + batchNumber + '\'' +
                ", craftId='" + craftId + '\'' +
                ", craftName='" + craftName + '\'' +
                ", applyId='" + applyId + '\'' +
                ", applyName='" + applyName + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
