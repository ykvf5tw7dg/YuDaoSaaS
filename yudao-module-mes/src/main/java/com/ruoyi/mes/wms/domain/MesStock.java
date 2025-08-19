package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 光泽
 * @date 2022-07-20
 * mes_wms_stock 库存
 */
public class MesStock extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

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
    /** 单位 */
    private String unitName;

    /** 库存状态 */
    private String stockStatus;

    /** 现有数量 */
    private BigDecimal stockCurrent;

    /** 分配量 */
    private BigDecimal stockAllotment;

    /** 拣货量 */
    private BigDecimal stockPicking;

    /** 冻结数 */
    private BigDecimal stockFrozen;

    /** 单价 */
    private BigDecimal price;

    /** 金额 */
    private BigDecimal amount;

    /** 箱id */
    private Long boxId;

    /** 箱编号 */
    private String boxNo;

    /** 仓库 */
    private Long whseId;

    private String whseName;

    /** 库区 */
    private Long areaId;

    /** 库位 */
    private Long posId;
    private String posNo;

    /** 供应商 */
    private Long supplierCode;
    private String supplier;

    /** 批次 */
    private Long batchId;
    private String batchNo;

    /** 托盘 */
    private Long palletId;

    /** 入库单 */
    private Long stockInId;
    private String stockInNo;
    private String needInspect;
    /** 质检结果 */
    private String inspectResult;
    /** 质检日期 */
    private Date inspectDate;
    /** 质检结果描述 */
    private String inspectRemark;

    private Long[] paramMaterialIds;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Long getAreaId() {
        return areaId;
    }

    public void setAreaId(Long areaId) {
        this.areaId = areaId;
    }

    public Long getPosId() {
        return posId;
    }

    public void setPosId(Long posId) {
        this.posId = posId;
    }

    public String getPosNo() {
        return posNo;
    }

    public void setPosNo(String posNo) {
        this.posNo = posNo;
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

    public Long getBatchId() {
        return batchId;
    }

    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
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

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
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

    public Long getBoxId() {
        return boxId;
    }

    public void setBoxId(Long boxId) {
        this.boxId = boxId;
    }

    public String getBoxNo() {
        return boxNo;
    }

    public void setBoxNo(String boxNo) {
        this.boxNo = boxNo;
    }

    public Long getPalletId() {
        return palletId;
    }

    public void setPalletId(Long palletId) {
        this.palletId = palletId;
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

    public String getNeedInspect() {
        return needInspect;
    }

    public void setNeedInspect(String needInspect) {
        this.needInspect = needInspect;
    }

    public String getInspectResult() {
        return inspectResult;
    }

    public void setInspectResult(String inspectResult) {
        this.inspectResult = inspectResult;
    }

    public Date getInspectDate() {
        return inspectDate;
    }

    public void setInspectDate(Date inspectDate) {
        this.inspectDate = inspectDate;
    }

    public String getInspectRemark() {
        return inspectRemark;
    }

    public void setInspectRemark(String inspectRemark) {
        this.inspectRemark = inspectRemark;
    }

    public Long[] getParamMaterialIds() {
        return paramMaterialIds;
    }

    public void setParamMaterialIds(Long[] paramMaterialIds) {
        this.paramMaterialIds = paramMaterialIds;
    }

    public BigDecimal getStockCurrent() {
        return stockCurrent;
    }

    public void setStockCurrent(BigDecimal stockCurrent) {
        this.stockCurrent = stockCurrent;
    }

    public BigDecimal getStockAllotment() {
        return stockAllotment;
    }

    public void setStockAllotment(BigDecimal stockAllotment) {
        this.stockAllotment = stockAllotment;
    }

    public BigDecimal getStockPicking() {
        return stockPicking;
    }

    public void setStockPicking(BigDecimal stockPicking) {
        this.stockPicking = stockPicking;
    }

    public BigDecimal getStockFrozen() {
        return stockFrozen;
    }

    public void setStockFrozen(BigDecimal stockFrozen) {
        this.stockFrozen = stockFrozen;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("whseId", whseId)
                .append("areaId", areaId)
                .append("posId", posId)
                .append("supplierCode", supplierCode)
                .append("supplier", supplier)
                .append("batchId", batchId)
                .append("batchNo", batchNo)
                .append("materialId", materialId)
                .append("materialName", materialName)
                .append("materialType", materialType)
                .append("materialTypeCode", materialTypeCode)
                .append("groupName", groupName)
                .append("groupNameCode", groupNameCode)
                .append("unitName", unitName)
                .append("stockStatus", stockStatus)
                .append("stockCurrent", stockCurrent)
                .append("stockAllotment", stockAllotment)
                .append("stockPicking", stockPicking)
                .append("stockFrozen", stockFrozen)
                .append("boxId", boxId)
                .append("boxNo", boxNo)
                .append("palletId", palletId)
                .append("stockInId", stockInId)
                .append("stockInNo", stockInNo)
                .toString();
    }
}
