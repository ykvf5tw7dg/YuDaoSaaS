package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.math.BigDecimal;
import java.util.Date;

/**
 * (MesStockInMaterialBox)实体类
 *
 * @author 薛光泽
 * @since 2022-08-21 21:37:45
 */
public class MesStockInMaterialBox extends BaseEntity {
    private static final long serialVersionUID = -91390641981136389L;
    /**
     * 入库单id
     */
    private Long stockInId;
    private String stockInNo;
    /** 目标库房id */
    private Long whseId;
    private String whseName;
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
    /**
     * 物料分组
     */
    private String groupName;
    private String model;
    /**
     * 已装箱数量
     */
    private BigDecimal boxNum;
    private BigDecimal price;
    private BigDecimal amount;
    /**
     * 箱id
     */
    private Long id;
    /**
     * 入库物料清单id
     */
    private Long stockInMaterialId;
    
    private String materialTypeCode;
    
    private String groupNameCode;
    /**
     * 箱号
     */
    private String boxNo;

    private String status;

    /** 单位 */
    private String unitName;

    /** 是否质检 */
    private String needInspect;
    private String inspector;
    private String inspectorCode;
    /** 质检状态 */
    private String inspectStatus;
    /** 质检结果 */
    private String inspectResult;
    /** 质检日期 */
    private Date inspectDate;
    /** 质检结果描述 */
    private String inspectRemark;
    /** 不合格数量 */
    private BigDecimal  inspectNum;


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

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getBoxNum() {
        return boxNum;
    }

    public void setBoxNum(BigDecimal boxNum) {
        this.boxNum = boxNum;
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

    public void setInspectNum(BigDecimal inspectNum) {
        this.inspectNum = inspectNum;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStockInMaterialId() {
        return stockInMaterialId;
    }

    public void setStockInMaterialId(Long stockInMaterialId) {
        this.stockInMaterialId = stockInMaterialId;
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

    public String getBoxNo() {
        return boxNo;
    }

    public void setBoxNo(String boxNo) {
        this.boxNo = boxNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public String getNeedInspect() {
        return needInspect;
    }

    public void setNeedInspect(String needInspect) {
        this.needInspect = needInspect;
    }

    public String getInspector() {
        return inspector;
    }

    public void setInspector(String inspector) {
        this.inspector = inspector;
    }

    public String getInspectorCode() {
        return inspectorCode;
    }

    public void setInspectorCode(String inspectorCode) {
        this.inspectorCode = inspectorCode;
    }

    public String getInspectStatus() {
        return inspectStatus;
    }

    public void setInspectStatus(String inspectStatus) {
        this.inspectStatus = inspectStatus;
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

    public BigDecimal getInspectNum() {
        return inspectNum;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("stockInId", stockInId)
                .append("materialId", materialId)
                .append("materialName", materialName)
                .append("materialType", materialType)
                .append("groupName", groupName)
                .append("boxNum", boxNum)
                .append("id", id)
                .append("stockInMaterialId", stockInMaterialId)
                .append("materialTypeCode", materialTypeCode)
                .append("groupNameCode", groupNameCode)
                .append("boxNo", boxNo)
                .append("status", status)
                .append("unitName", unitName)
                .toString();
    }
}

