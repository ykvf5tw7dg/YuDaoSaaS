package com.ruoyi.mes.order.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 工单管理对象 mes_order
 *
 * @author robin
 * @date 2022-03-20
 */
public class MesOrder extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customer;

    /**  */
    private String customerCode;

    /** 订单号 */
    @Excel(name = "订单号")
    private String orderCode;

    /** 订单号 */
    private String orderType;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String material;

    /**  */
    private String materialCode;

    /** 计划产量 */
    @Excel(name = "计划产量")
    private BigDecimal planOutput;
    /** 计划产量 */
    @Excel(name = "计划产量")
    private BigDecimal salesOutput;

    /** 计划日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "计划开始日期")
    private String planStartdate;

    /**  */
    @Excel(name = "计划结束时间")
    private String planEnddate;

    /** 实际开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际开始时间")
    private String realStartdate;

    /** 时间完成时间 */
    @Excel(name = "时间完成时间")
    private String realEnddate;

    /**  */
    private String status;

    /** 审核人 */
    @Excel(name = "审核人")
    private String auditor;

    /**  */
    private String auditorCode;

    /** 工序列表 */
    private String jobList;

    /** 设备列表 */
    private String equList;

    private String process;
    private String processCode;
    private String craftType;

    private String planCode;
    private String salesCodes;
    private BigDecimal stockNum;


    private String saleOrderCode;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setCustomer(String customer)
    {
        this.customer = customer;
    }

    public String getCustomer()
    {
        return customer;
    }
    public void setCustomerCode(String customerCode)
    {
        this.customerCode = customerCode;
    }

    public String getCustomerCode()
    {
        return customerCode;
    }
    public void setOrderCode(String orderCode)
    {
        this.orderCode = orderCode;
    }

    public String getOrderCode()
    {
        return orderCode;
    }
    public void setMaterial(String material)
    {
        this.material = material;
    }

    public String getMaterial()
    {
        return material;
    }
    public void setMaterialCode(String materialCode)
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode()
    {
        return materialCode;
    }

    public void setPlanStartdate(String planStartdate)
    {
        this.planStartdate = planStartdate;
    }

    public String getPlanStartdate()
    {
        return planStartdate;
    }
    public void setPlanEnddate(String planEnddate)
    {
        this.planEnddate = planEnddate;
    }

    public String getPlanEnddate()
    {
        return planEnddate;
    }
    public void setRealStartdate(String realStartdate)
    {
        this.realStartdate = realStartdate;
    }

    public String getRealStartdate()
    {
        return realStartdate;
    }
    public void setRealEnddate(String realEnddate)
    {
        this.realEnddate = realEnddate;
    }

    public String getRealEnddate()
    {
        return realEnddate;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }
    public void setAuditor(String auditor)
    {
        this.auditor = auditor;
    }

    public String getAuditor()
    {
        return auditor;
    }
    public void setAuditorCode(String auditorCode)
    {
        this.auditorCode = auditorCode;
    }

    public String getAuditorCode()
    {
        return auditorCode;
    }
    public void setJobList(String jobList)
    {
        this.jobList = jobList;
    }

    public String getJobList()
    {
        return jobList;
    }
    public void setEquList(String equList)
    {
        this.equList = equList;
    }

    public String getEquList()
    {
        return equList;
    }

    public String getProcess() {
        return process;
    }

    public void setProcess(String process) {
        this.process = process;
    }

    public String getProcessCode() {
        return processCode;
    }

    public void setProcessCode(String processCode) {
        this.processCode = processCode;
    }

    public String getCraftType() {
        return craftType;
    }

    public void setCraftType(String craftType) {
        this.craftType = craftType;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getSalesCodes() {
        return salesCodes;
    }

    public void setSalesCodes(String salesCodes) {
        this.salesCodes = salesCodes;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public BigDecimal getPlanOutput() {
        return planOutput;
    }

    public void setPlanOutput(BigDecimal planOutput) {
        this.planOutput = planOutput;
    }

    public BigDecimal getSalesOutput() {
        return salesOutput;
    }

    public void setSalesOutput(BigDecimal salesOutput) {
        this.salesOutput = salesOutput;
    }

    public BigDecimal getStockNum() {
        return stockNum;
    }

    public void setStockNum(BigDecimal stockNum) {
        this.stockNum = stockNum;
    }

    public String getSaleOrderCode() {
        return saleOrderCode;
    }

    public void setSaleOrderCode(String saleOrderCode) {
        this.saleOrderCode = saleOrderCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("customer", getCustomer())
            .append("customerCode", getCustomerCode())
            .append("orderCode", getOrderCode())
            .append("material", getMaterial())
            .append("materialCode", getMaterialCode())
            .append("planOutput", getPlanOutput())
            .append("planStartdate", getPlanStartdate())
            .append("planEnddate", getPlanEnddate())
            .append("realStartdate", getRealStartdate())
            .append("realEnddate", getRealEnddate())
            .append("status", getStatus())
            .append("auditor", getAuditor())
            .append("auditorCode", getAuditorCode())
            .append("jobList", getJobList())
            .append("equList", getEquList())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
