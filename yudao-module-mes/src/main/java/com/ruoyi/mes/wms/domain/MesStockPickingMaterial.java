package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * (MesStockPickingMaterial)实体类
 *
 * @author 薛光泽
 * @since 2022-09-27 10:48:12
 */
public class MesStockPickingMaterial extends BaseEntity {
    private static final long serialVersionUID = -19833612110338476L;
    
    private Long id;
    /**
     * 拣货单id
     */
    private Long stockPickingId;
    /**
     * 物料id
     */
    private Long materialId;
    /**
     * 物料名称
     */
    private String materialName;
    /**
     * 物料类型
     */
    private String materialType;
    
    private String materialTypeCode;
    /**
     * 物料分组
     */
    private String groupName;
    
    private String groupNameCode;
    /**
     * 需求数量
     */
    private BigDecimal num;
    /**
     * 单位
     */
    private String unitName;
    /**
     * 指定批次
     */
    private String batchId;
    /**
     * 指定供应商
     */
    private String supplierCode;
    /**
     * 预分配箱Id
     */
    private String allStockId;
    /**
     * 预分配箱货位
     */
    private String allPosNo;
    /**
     * 预分配数量
     */
    private String allNum;
    private String userName;
    private String userNameCode;
    /**
     * 拣货数量
     */
    private BigDecimal pickNum;

    private String stockPickingTaskNo;
    private String status;
    private Date outDate;
    private Date finishDate;

    private String materialPickingList;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStockPickingId() {
        return stockPickingId;
    }

    public void setStockPickingId(Long stockPickingId) {
        this.stockPickingId = stockPickingId;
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

    public BigDecimal getNum() {
        return num;
    }

    public void setNum(BigDecimal num) {
        this.num = num;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getAllStockId() {
        return allStockId;
    }

    public void setAllStockId(String allStockId) {
        this.allStockId = allStockId;
    }

    public String getAllPosNo() {
        return allPosNo;
    }

    public void setAllPosNo(String allPosNo) {
        this.allPosNo = allPosNo;
    }

    public String getAllNum() {
        return allNum;
    }

    public void setAllNum(String allNum) {
        this.allNum = allNum;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserNameCode() {
        return userNameCode;
    }

    public void setUserNameCode(String userNameCode) {
        this.userNameCode = userNameCode;
    }

    public BigDecimal getPickNum() {
        return pickNum;
    }

    public void setPickNum(BigDecimal pickNum) {
        this.pickNum = pickNum;
    }

    public String getStockPickingTaskNo() {
        return stockPickingTaskNo;
    }

    public void setStockPickingTaskNo(String stockPickingTaskNo) {
        this.stockPickingTaskNo = stockPickingTaskNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getOutDate() {
        return outDate;
    }

    public void setOutDate(Date outDate) {
        this.outDate = outDate;
    }

    public Date getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(Date finishDate) {
        this.finishDate = finishDate;
    }

    public String getMaterialPickingList() {
        return materialPickingList;
    }

    public void setMaterialPickingList(String materialPickingList) {
        this.materialPickingList = materialPickingList;
    }
}

