package com.ruoyi.mes.material.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.mes.supplier.domain.Supplier;
import com.ruoyi.mes.wms.domain.MesBatch;
import com.ruoyi.mes.wms.domain.MesStock;

import java.math.BigDecimal;
import java.util.List;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
public class Material extends BaseEntity
{
    private static final long serialVersionUID = 1L;
    /** ID */
    private Long id;

    /** 全称 */
    @Excel(name = "物资名称")
    private String materialName;

    /** 计量单位 */
    @Excel(name = "计量单位")
    private String unitName;
    private String unitNameCode;

    /** 分组 */
    @Excel(name = "分组")
    private String groupName;
    private String groupNameCode;
    /** 物料类型 */
    @Excel(name = "物料类型")
    private String materialType;
    private String materialTypeCode;
    //规格型号
    private String model;
    /** 是否质检 */
    private String needInspect;
    //价格
    private BigDecimal price;
    /** 批次 */
    private List<MesBatch> batchList;
    /** 供应商 */
    private List<Supplier> supplierList;

    private String materialCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public String getUnitNameCode() {
        return unitNameCode;
    }

    public void setUnitNameCode(String unitNameCode) {
        this.unitNameCode = unitNameCode;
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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getNeedInspect() {
        return needInspect;
    }

    public void setNeedInspect(String needInspect) {
        this.needInspect = needInspect;
    }

    public List<MesBatch> getBatchList() {
        return batchList;
    }

    public void setBatchList(List<MesBatch> batchList) {
        this.batchList = batchList;
    }

    public List<Supplier> getSupplierList() {
        return supplierList;
    }

    public void setSupplierList(List<Supplier> supplierList) {
        this.supplierList = supplierList;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }


    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }
}
