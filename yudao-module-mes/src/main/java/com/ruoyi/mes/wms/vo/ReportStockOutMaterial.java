package com.ruoyi.mes.wms.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

public class ReportStockOutMaterial implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 入库单ID */
    private Long stockOutId;

    /** 入库单编号 */
    private String stockOutNo;

    /** 入库单状态 */
    private String stockOutStatus;

    /** 入库单类型 */
    private String stockOutType;

    /** 目标库房id */
    private Long whseId;
    private String whseName;

    /** 收货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date outDate;

    /** 物料ID */
    private Long materialId;

    /** 物料名称 */
    private String materialName;

    /** 物料类型 */
    private String materialType;
    private String materialTypeCode;

    /** 物料分组 */
    private String groupName;
    private String groupNameCode;

    /** 单位 */
    private String unitName;

    /** 入库数量 */
    private Long num;


    /** 创建者 */
    private String createBy;

    private Date startDate;

    private Date endDate;

    public Long getStockOutId() {
        return stockOutId;
    }

    public void setStockOutId(Long stockOutId) {
        this.stockOutId = stockOutId;
    }

    public String getStockOutNo() {
        return stockOutNo;
    }

    public void setStockOutNo(String stockOutNo) {
        this.stockOutNo = stockOutNo;
    }

    public String getStockOutStatus() {
        return stockOutStatus;
    }

    public void setStockOutStatus(String stockOutStatus) {
        this.stockOutStatus = stockOutStatus;
    }

    public String getStockOutType() {
        return stockOutType;
    }

    public void setStockOutType(String stockOutType) {
        this.stockOutType = stockOutType;
    }

    public Long getWhseId() {
        return whseId;
    }

    public void setWhseId(Long whseId) {
        this.whseId = whseId;
    }

    public String getWhseName() {
        return whseName;
    }

    public void setWhseName(String whseName) {
        this.whseName = whseName;
    }

    public Date getOutDate() {
        return outDate;
    }

    public void setOutDate(Date outDate) {
        this.outDate = outDate;
    }

    public Long getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Long materialId) {
        this.materialId = materialId;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialType() {
        return materialType;
    }

    public void setMaterialType(String materialType) {
        this.materialType = materialType;
    }

    public String getMaterialTypeCode() {
        return materialTypeCode;
    }

    public void setMaterialTypeCode(String materialTypeCode) {
        this.materialTypeCode = materialTypeCode;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getGroupNameCode() {
        return groupNameCode;
    }

    public void setGroupNameCode(String groupNameCode) {
        this.groupNameCode = groupNameCode;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public Long getNum() {
        return num;
    }

    public void setNum(Long num) {
        this.num = num;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
}
