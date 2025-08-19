package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 设备台账表(MesStockInInspect)实体类
 *
 * @author 薛光泽
 * @since 2022-12-14 04:04:21
 */
public class MesStockInInspect extends BaseEntity {
    private static final long serialVersionUID = -19283180341805924L;
    /**
     * ID
     */
    private Long id;
    
    private Long stockInId;
    
    private String stockInNo;
    
    private Long stockInMaterialId;
    /**
     * 货品id
     */
    private Long materialId;
    /**
     * 货品名称
     */
    private String materialName;
    /**
     * 货品类型
     */
    private String materialType;
    
    private String materialTypeCode;
    /**
     * 货品分组
     */
    private String groupName;
    
    private String groupNameCode;
    /**
     * 规格型号
     */
    private String model;
    /**
     * 单位
     */
    private String unitName;
    /**
     * 不合格数量
     */
    private BigDecimal inspectNum;

    private String status;

    private Long stockRejectId;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public Long getStockInMaterialId() {
        return stockInMaterialId;
    }

    public void setStockInMaterialId(Long stockInMaterialId) {
        this.stockInMaterialId = stockInMaterialId;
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

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public BigDecimal getInspectNum() {
        return inspectNum;
    }

    public void setInspectNum(BigDecimal inspectNum) {
        this.inspectNum = inspectNum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getStockRejectId() {
        return stockRejectId;
    }

    public void setStockRejectId(Long stockRejectId) {
        this.stockRejectId = stockRejectId;
    }
}

