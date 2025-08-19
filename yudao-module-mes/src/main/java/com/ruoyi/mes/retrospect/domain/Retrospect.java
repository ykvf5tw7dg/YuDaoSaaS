package com.ruoyi.mes.retrospect.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.mes.check.domain.MesCheck;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 加工任务对象 mes_task
 *
 * @author robin
 * @date 2022-03-21
 */
public class Retrospect extends BaseEntity
{
    private static final long serialVersionUID = 1L;
    /**  */
    private String equName;

    /**  */
    private String banzuName;

    /**  */
    private String groupName;

    /**  */
    private String workerName;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private String overTime;

    /**  */
    private String material;

    /**  */
    private String jobName;

    /**  */
    private Long planOutput;

    /**  */
    private Long realOutput;

    private String status;

    private String post;

    private String batchNumbers;
    private String station;

    //销售
    private String salesCode;
    private String customer;
    /*销售方式*/
    private String salesType;
    /*结算方式*/
    private String payType;
    private String payDate;
    /*交货方式*/
    private String deliveryType;

    private String salesman;
    private String salesDate;

    private String erpOrder;

    private String sortSeq;

    private String materialName;

    private String qty;

    private String chanpingCode;




    //生产计划
    /** 计划编号 */
    private String planCode;

    /** 计划标题 */
    private String plan;

    /** 计划开始时间 */
    private String startDate;

    /** 计划结束时间 */
    private String endDate;

    /** 计划总计 */
    private String planSum;

    /** 计划年月 */
    private String planDate;

    //生产订单
    private String orderCode;

    private String customerOrder;

    /** 计划日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String planStartdate;

    /**  */
    private String planEnddate;

    /** 审核人 */
    private String auditor;

    private String craft;


    private String haoyueId;//产品编码



    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName;
    }

    public String getBanzuName() {
        return banzuName;
    }

    public void setBanzuName(String banzuName) {
        this.banzuName = banzuName;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public String getOverTime() {
        return overTime;
    }

    public void setOverTime(String overTime) {
        this.overTime = overTime;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public Long getPlanOutput() {
        return planOutput;
    }

    public void setPlanOutput(Long planOutput) {
        this.planOutput = planOutput;
    }

    public Long getRealOutput() {
        return realOutput;
    }

    public void setRealOutput(Long realOutput) {
        this.realOutput = realOutput;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getSalesCode() {
        return salesCode;
    }

    public void setSalesCode(String salesCode) {
        this.salesCode = salesCode;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getSalesType() {
        return salesType;
    }

    public void setSalesType(String salesType) {
        this.salesType = salesType;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getPayDate() {
        return payDate;
    }

    public void setPayDate(String payDate) {
        this.payDate = payDate;
    }

    public String getDeliveryType() {
        return deliveryType;
    }

    public void setDeliveryType(String deliveryType) {
        this.deliveryType = deliveryType;
    }

    public String getSalesman() {
        return salesman;
    }

    public void setSalesman(String salesman) {
        this.salesman = salesman;
    }

    public String getSalesDate() {
        return salesDate;
    }

    public void setSalesDate(String salesDate) {
        this.salesDate = salesDate;
    }

    public String getPlanCode() {
        return planCode;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getPlanSum() {
        return planSum;
    }

    public void setPlanSum(String planSum) {
        this.planSum = planSum;
    }

    public String getPlanDate() {
        return planDate;
    }

    public void setPlanDate(String planDate) {
        this.planDate = planDate;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public String getCustomerOrder() {
        return customerOrder;
    }

    public void setCustomerOrder(String customerOrder) {
        this.customerOrder = customerOrder;
    }

    public String getPlanStartdate() {
        return planStartdate;
    }

    public void setPlanStartdate(String planStartdate) {
        this.planStartdate = planStartdate;
    }

    public String getPlanEnddate() {
        return planEnddate;
    }

    public void setPlanEnddate(String planEnddate) {
        this.planEnddate = planEnddate;
    }

    public String getAuditor() {
        return auditor;
    }

    public void setAuditor(String auditor) {
        this.auditor = auditor;
    }


    public String getBatchNumbers() {
        return batchNumbers;
    }

    public void setBatchNumbers(String batchNumbers) {
        this.batchNumbers = batchNumbers;
    }

    public String getCraft() {
        return craft;
    }

    public void setCraft(String craft) {
        this.craft = craft;
    }


    public String getHaoyueId() {
        return haoyueId;
    }

    public void setHaoyueId(String haoyueId) {
        this.haoyueId = haoyueId;
    }


    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    public String getErpOrder() {
        return erpOrder;
    }

    public void setErpOrder(String erpOrder) {
        this.erpOrder = erpOrder;
    }

    public String getSortSeq() {
        return sortSeq;
    }

    public void setSortSeq(String sortSeq) {
        this.sortSeq = sortSeq;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String getChanpingCode() {
        return chanpingCode;
    }

    public void setChanpingCode(String chanpingCode) {
        this.chanpingCode = chanpingCode;
    }
}
