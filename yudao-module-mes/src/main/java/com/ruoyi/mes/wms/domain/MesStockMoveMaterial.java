package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * (MesStockMoveMaterial)实体类
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:44
 */
public class MesStockMoveMaterial extends BaseEntity {
    private static final long serialVersionUID = -39092806463580532L;
    
    private Long id;
    /**
     * 调拨单id
     */
    private Long stockMoveId;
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


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStockMoveId() {
        return stockMoveId;
    }

    public void setStockMoveId(Long stockMoveId) {
        this.stockMoveId = stockMoveId;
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

}

