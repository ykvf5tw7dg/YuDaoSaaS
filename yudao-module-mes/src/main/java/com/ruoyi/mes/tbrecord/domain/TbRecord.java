package com.ruoyi.mes.tbrecord.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

public class TbRecord extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String haoyueId;

    private String recordTime;

    private String recordDate;

    private String productName;

    private String productNum;

    private String checkResult;

    private String faultDescription;

    private String cInvCode;//产品编码

    private String cInvAddCode;//存货编码

    private String cInvName;//产品名称

    private String remark;


    private String DBD_bh;

    private String fieldValue;

    private String ctvBatch;

    private String[] arr;

    public String getCtvBatch() {
        return ctvBatch;
    }

    public void setCtvBatch(String ctvBatch) {
        this.ctvBatch = ctvBatch;
    }

    public String getFieldValue() {
        return fieldValue;
    }

    public void setFieldValue(String fieldValue) {
        this.fieldValue = fieldValue;
    }

    public String getDBD_bh() {
        return DBD_bh;
    }

    public void setDBD_bh(String DBD_bh) {
        this.DBD_bh = DBD_bh;
    }

    public String[] getArr() {
        return arr;
    }

    public void setArr(String[] arr) {
        this.arr = arr;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getHaoyueId() {
        return haoyueId;
    }

    public void setHaoyueId(String haoyueId) {
        this.haoyueId = haoyueId;
    }

    public String getRecordTime() {
        return recordTime;
    }

    public void setRecordTime(String recordTime) {
        this.recordTime = recordTime;
    }

    public String getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(String recordDate) {
        this.recordDate = recordDate;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductNum() {
        return productNum;
    }

    public void setProductNum(String productNum) {
        this.productNum = productNum;
    }

    public String getCheckResult() {
        return checkResult;
    }

    public void setCheckResult(String checkResult) {
        this.checkResult = checkResult;
    }

    public String getFaultDescription() {
        return faultDescription;
    }

    public void setFaultDescription(String faultDescription) {
        this.faultDescription = faultDescription;
    }

    public String getcInvCode() {
        return cInvCode;
    }

    public void setcInvCode(String cInvCode) {
        this.cInvCode = cInvCode;
    }

    public String getcInvAddCode() {
        return cInvAddCode;
    }

    public void setcInvAddCode(String cInvAddCode) {
        this.cInvAddCode = cInvAddCode;
    }

    public String getcInvName() {
        return cInvName;
    }

    public void setcInvName(String cInvName) {
        this.cInvName = cInvName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }



}
