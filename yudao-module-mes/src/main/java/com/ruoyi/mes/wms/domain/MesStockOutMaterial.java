package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.mes.supplier.domain.Supplier;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 光泽
 * @date 2022-08-06
 * mes_wms_stock_out_material 出库单明细
 */
public class MesStockOutMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 出库单ID */
    private Long stockOutId;
    private String stockOutNo;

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

    /** 需求数量 */
    private BigDecimal num;

    /** 单位 */
    private String unitName;

    private Long boxId;
    private BigDecimal boxNum;
    private Long boxNo;
    /** 指定批次 */
    private String batchId;

    /** 指定供应商 */
    private String supplierCode;
    /** 指定库房 */
    private Long whseId;
    /** 批次 */
    private List<MesBatch> batchList;
    /** 供应商 */
    private List<Supplier> supplierList;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public BigDecimal getNum() {
        return num;
    }

    public void setNum(BigDecimal num) {
        this.num = num;
    }

    public String getMaterialTypeCode() {
        return materialTypeCode;
    }

    public void setMaterialTypeCode(String materialTypeCode) {
        this.materialTypeCode = materialTypeCode;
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

    public Long getBoxId() {
        return boxId;
    }

    public void setBoxId(Long boxId) {
        this.boxId = boxId;
    }

    public BigDecimal getBoxNum() {
        return boxNum;
    }

    public void setBoxNum(BigDecimal boxNum) {
        this.boxNum = boxNum;
    }

    public Long getBoxNo() {
        return boxNo;
    }

    public void setBoxNo(Long boxNo) {
        this.boxNo = boxNo;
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

    public Long getWhseId() {
        return whseId;
    }

    public void setWhseId(Long whseId) {
        this.whseId = whseId;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("stockOutId", stockOutId)
                .append("materialId", materialId)
                .append("materialName", materialName)
                .append("materialType", materialType)
                .append("groupName", groupName)
                .append("num", num)
                .toString();
    }
}
