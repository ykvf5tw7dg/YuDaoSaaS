package com.ruoyi.mes.sales.domain;

import lombok.Getter;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 销售产品清单对象 mes_sales_material
 * 
 * @author robin
 * @date 2022-12-13
 */
public class MesSalesMaterial extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    private String mid;

    private String pid;

    /** 销售订单ID */
    @Excel(name = "销售订单ID")
    private String salesId;

    /**  */
    
    private String materialCode;

    /**  */
    
    private String materialName;

    /**  */
    
    private String materialType;

    /**  */
    
    private String materialTypeCode;

    /**  */
    
    private String specification;

    /**  */
    
    private String unitName;

    /**  */
    
    private String unitNameCode;

    /**  */
    
    private String groupName;

    /**  */
    
    private String groupNameCode;

    /** 规格型号 */
    @Excel(name = "规格型号")
    private String model;

    /** 销售数量 */
    @Excel(name = "销售数量")
    private BigDecimal salesNum;

    /** 已完成数量 */
    @Excel(name = "已完成数量")
    private BigDecimal finishNum;

    /** 未完成数量 */
    @Excel(name = "未完成数量")
    private BigDecimal unfinishNum;

    /** 权重,值越大等级越高 */
    @Excel(name = "权重,值越大等级越高")
    private Long weight;

    /** 是否质检 */
    @Excel(name = "是否质检")
    private String needInspect;

    private String status;

    private String invaddCode;

    private String chanpingCode;

    private String productCode;

    private String productName;

    private String productModel;

    private String moOrderCode;

    private String materialId;

    private String saleOrderCode;

    public String getSaleOrderCode() {
        return saleOrderCode;
    }

    public void setSaleOrderCode(String saleOrderCode) {
        this.saleOrderCode = saleOrderCode;
    }

    public String getMaterialId() {
        return materialId;
    }

    public void setMaterialId(String materialId) {
        this.materialId = materialId;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductModel() {
        return productModel;
    }

    public void setProductModel(String productModel) {
        this.productModel = productModel;
    }

    public String getMoOrderCode() {
        return moOrderCode;
    }

    public void setMoOrderCode(String moOrderCode) {
        this.moOrderCode = moOrderCode;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public String getMid() {
        return mid;
    }

    public void setMid(String mid) {
        this.mid = mid;
    }

    public void setSalesId(String salesId)
    {
        this.salesId = salesId;
    }

    public String getSalesId() 
    {
        return salesId;
    }
    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }
    public void setMaterialName(String materialName) 
    {
        this.materialName = materialName;
    }

    public String getMaterialName() 
    {
        return materialName;
    }
    public void setMaterialType(String materialType) 
    {
        this.materialType = materialType;
    }

    public String getMaterialType() 
    {
        return materialType;
    }
    public void setMaterialTypeCode(String materialTypeCode) 
    {
        this.materialTypeCode = materialTypeCode;
    }

    public String getMaterialTypeCode() 
    {
        return materialTypeCode;
    }
    public void setSpecification(String specification) 
    {
        this.specification = specification;
    }

    public String getSpecification() 
    {
        return specification;
    }
    public void setUnitName(String unitName) 
    {
        this.unitName = unitName;
    }

    public String getUnitName() 
    {
        return unitName;
    }
    public void setUnitNameCode(String unitNameCode) 
    {
        this.unitNameCode = unitNameCode;
    }

    public String getUnitNameCode() 
    {
        return unitNameCode;
    }
    public void setGroupName(String groupName) 
    {
        this.groupName = groupName;
    }

    public String getGroupName() 
    {
        return groupName;
    }
    public void setGroupNameCode(String groupNameCode) 
    {
        this.groupNameCode = groupNameCode;
    }

    public String getGroupNameCode() 
    {
        return groupNameCode;
    }
    public void setModel(String model) 
    {
        this.model = model;
    }

    public String getModel() 
    {
        return model;
    }

    public void setWeight(Long weight) 
    {
        this.weight = weight;
    }

    public Long getWeight() 
    {
        return weight;
    }
    public void setNeedInspect(String needInspect) 
    {
        this.needInspect = needInspect;
    }

    public String getNeedInspect() 
    {
        return needInspect;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public BigDecimal getSalesNum() {
        return salesNum;
    }

    public void setSalesNum(BigDecimal salesNum) {
        this.salesNum = salesNum;
    }

    public BigDecimal getFinishNum() {
        return finishNum;
    }

    public void setFinishNum(BigDecimal finishNum) {
        this.finishNum = finishNum;
    }

    public BigDecimal getUnfinishNum() {
        return unfinishNum;
    }

    public void setUnfinishNum(BigDecimal unfinishNum) {
        this.unfinishNum = unfinishNum;
    }


    public String getInvaddCode() {
        return invaddCode;
    }

    public void setInvaddCode(String invaddCode) {
        this.invaddCode = invaddCode;
    }

    public String getChanpingCode() {
        return chanpingCode;
    }

    public void setChanpingCode(String chanpingCode) {
        this.chanpingCode = chanpingCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("salesId", getSalesId())
            .append("materialCode", getMaterialCode())
            .append("materialName", getMaterialName())
            .append("materialType", getMaterialType())
            .append("materialTypeCode", getMaterialTypeCode())
            .append("specification", getSpecification())
            .append("unitName", getUnitName())
            .append("unitNameCode", getUnitNameCode())
            .append("groupName", getGroupName())
            .append("groupNameCode", getGroupNameCode())
            .append("model", getModel())
            .append("weight", getWeight())
            .append("needInspect", getNeedInspect())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
