package com.ruoyi.mes.wms.vo;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serializable;
import java.util.Date;

public class ReportStockInMaterial implements Serializable {
    private static final long serialVersionUID = 1L;

    /** 入库单ID */
    private Long stockInId;

    /** 入库单编号 */
    private String stockInNo;

    /** 入库单状态 */
    private String stockInStatus;

    /** 入库单类型 */
    private String stockInType;

    /** 目标库房id */
    private Long whseId;
    private String whseName;

    /** 供应商id */
    private Long supplierCode;

    /** 供应商名称 */
    private String supplier;

    /** 收货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date receiveDate;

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
    private String model;

    /** 入库数量 */
    private Long num;
    private Long inspectNum;

    /** 单价 */
    private String price;

    /** 金额 */
    private String amount;

    /** 已装箱数量 */
    private Long boxNum;

    /** 是否质检 */
    private String needInspect;

    /** 单位 */
    private String unitName;

    /** 创建者 */
    private String createBy;

    private Date startDate;

    private Date endDate;

    public Long getStockInId() {
        return stockInId;
    }

    public void setStockInId(Long stockInId) {
        this.stockInId = stockInId;
    }

    public String getStockInNo() {
        return stockInNo;
    }

    public void setStockInNo(String stockInNo) {
        this.stockInNo = stockInNo;
    }

    public String getStockInStatus() {
        return stockInStatus;
    }

    public void setStockInStatus(String stockInStatus) {
        this.stockInStatus = stockInStatus;
    }

    public String getStockInType() {
        return stockInType;
    }

    public void setStockInType(String stockInType) {
        this.stockInType = stockInType;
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

    public Long getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(Long supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public Date getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(Date receiveDate) {
        this.receiveDate = receiveDate;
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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Long getInspectNum() {
        return inspectNum;
    }

    public void setInspectNum(Long inspectNum) {
        this.inspectNum = inspectNum;
    }

    public Long getNum() {
        return num;
    }

    public void setNum(Long num) {
        this.num = num;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public Long getBoxNum() {
        return boxNum;
    }

    public void setBoxNum(Long boxNum) {
        this.boxNum = boxNum;
    }

    public String getNeedInspect() {
        return needInspect;
    }

    public void setNeedInspect(String needInspect) {
        this.needInspect = needInspect;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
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
