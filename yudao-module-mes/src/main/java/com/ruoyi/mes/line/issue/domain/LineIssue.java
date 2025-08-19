package com.ruoyi.mes.line.issue.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class LineIssue extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private String issueCode;

    /**  */
    private String materialCode;

    /**  */
    private String materialName;
    /**  */
    private String issueNum;

    /**  */
    private String issueType;

    /**  */
    private String batchNumber;

    /**  */
    private String listCode;

    private String craftId;

    private String craftName;

    private String applyId;

    private String applyName;

    private String status;

    private String issueTime;


    private String result;

    private String qrCode;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getIssueType() {
        return issueType;
    }

    public void setIssueType(String issueType) {
        this.issueType = issueType;
    }

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getListCode() {
        return listCode;
    }

    public void setListCode(String listCode) {
        this.listCode = listCode;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getIssueTime() {
        return issueTime;
    }

    public void setIssueTime(String issueTime) {
        this.issueTime = issueTime;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }


    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    @Override
    public String toString() {
        return "LineIssue{" +
                "id=" + id +
                ", issueCode='" + issueCode + '\'' +
                ", materialCode='" + materialCode + '\'' +
                ", materialName='" + materialName + '\'' +
                ", issueNum='" + issueNum + '\'' +
                ", issueType='" + issueType + '\'' +
                ", batchNumber='" + batchNumber + '\'' +
                ", listCode='" + listCode + '\'' +
                ", craftId='" + craftId + '\'' +
                ", craftName='" + craftName + '\'' +
                ", applyId='" + applyId + '\'' +
                ", applyName='" + applyName + '\'' +
                ", status='" + status + '\'' +
                ", issueTime='" + issueTime + '\'' +
                '}';
    }
}
