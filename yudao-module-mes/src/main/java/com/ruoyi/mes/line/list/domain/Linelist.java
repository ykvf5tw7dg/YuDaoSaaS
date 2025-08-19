package com.ruoyi.mes.line.list.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class Linelist extends BaseEntity
{
    private static final long serialVersionUID = 1L;


    private Long id;

    private String listCode;

    /**  */
    private String materialCode;

    /**  */
    private String materialName;
    /**  */
    private String needNum;

    /**  */
    private String applyId;

    /**  */
    private String applyName;

    /**  */
    private String craftId;

    private String craftName;

    private String needTime;

    private String status;

    private String result;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getListCode() {
        return listCode;
    }

    public void setListCode(String listCode) {
        this.listCode = listCode;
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

    public String getNeedNum() {
        return needNum;
    }

    public void setNeedNum(String needNum) {
        this.needNum = needNum;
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

    public String getNeedTime() {
        return needTime;
    }

    public void setNeedTime(String needTime) {
        this.needTime = needTime;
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
        return "Linelist{" +
                "id=" + id +
                ", listCode='" + listCode + '\'' +
                ", materialCode=" + materialCode +
                ", materialName='" + materialName + '\'' +
                ", needNum='" + needNum + '\'' +
                ", applyId='" + applyId + '\'' +
                ", applyName='" + applyName + '\'' +
                ", craftId='" + craftId + '\'' +
                ", craftName='" + craftName + '\'' +
                ", needTime='" + needTime + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
