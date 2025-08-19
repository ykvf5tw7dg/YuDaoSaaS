package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 光泽
 * @date 2022-07-30
 * mes_wms_stock_in_material 入库单明细
 */
public class MesStockInMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 入库单ID */
    private Long stockInId;

    /** 目标库房id */
    private Long whseId;
    private String whseName;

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
    private BigDecimal num;
    private BigDecimal inspectNum; //不合格数量

    /** 单价 */
    private BigDecimal price;

    /** 金额 */
    private BigDecimal amount;

    /** 已装箱数量 */
    private BigDecimal boxNum;

    /** 是否质检 */
    private String needInspect;

    /** 单位 */
    private String unitName;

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

    public BigDecimal getNum() {
        return num;
    }

    public void setNum(BigDecimal num) {
        this.num = num;
    }

    public BigDecimal getInspectNum() {
        return inspectNum;
    }

    public void setInspectNum(BigDecimal inspectNum) {
        this.inspectNum = inspectNum;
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

    public BigDecimal getBoxNum() {
        return boxNum;
    }

    public void setBoxNum(BigDecimal boxNum) {
        this.boxNum = boxNum;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("stockInId", stockInId)
                .append("materialId", materialId)
                .append("materialName", materialName)
                .append("materialType", materialType)
                .append("materialTypeCode", materialTypeCode)
                .append("groupName", groupName)
                .append("groupNameCode", groupNameCode)
                .append("num", num)
                .append("boxNum", boxNum)
                .append("unitName", unitName)
                .append("needInspect", needInspect)
                .toString();
    }
}
