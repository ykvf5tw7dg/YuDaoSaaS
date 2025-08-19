package com.ruoyi.mes.wms.vo;

import java.io.Serializable;
import java.util.Date;

public class ReportStockInInspect implements Serializable {
    private static final long serialVersionUID = 1L;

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
    private Long boxNum;

    /** 不合格数量 */
    private Long  inspectNum;


    /** ======查询条件字段===== */
    private Date startDate;

    private Date endDate;

    /** 供应商id */
    private Long supplierCode;

    /** 入库单编号 */
    private String stockInNo;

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

    public Long getBoxNum() {
        return boxNum;
    }

    public void setBoxNum(Long boxNum) {
        this.boxNum = boxNum;
    }

    public Long getInspectNum() {
        return inspectNum;
    }

    public void setInspectNum(Long inspectNum) {
        this.inspectNum = inspectNum;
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

    public Long getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(Long supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getStockInNo() {
        return stockInNo;
    }

    public void setStockInNo(String stockInNo) {
        this.stockInNo = stockInNo;
    }
}
