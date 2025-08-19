package com.ruoyi.mes.quality.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 加工任务对象 mes_task
 *
 * @author robin
 * @date 2022-03-21
 */
public class MesQuality extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /**  */
    @Excel(name = "")
    private String equName;

    /**  */
    @Excel(name = "")
    private String equNameCode;

    /**  */
    @Excel(name = "")
    private String groupName;

    /**  */
    @Excel(name = "")
    private String groupNameCode;

    /**  */
    @Excel(name = "")
    private String workerName;

    /**  */
    @Excel(name = "")
    private String workerNameCode;

    /**  */
    @Excel(name = "")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String overTime;

    /**  */
    @Excel(name = "")
    private String orderCode;

    /**  */
    @Excel(name = "")
    private String jobCode;

    /**  */
    @Excel(name = "")
    private String customer;

    /**  */
    @Excel(name = "")
    private String material;

    /**  */
    @Excel(name = "")
    private String jobName;

    /**  */
    @Excel(name = "")
    private Long planOutput;

    /**  */
    @Excel(name = "")
    private Long realOutput;

    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName;
    }

    public String getEquNameCode() {
        return equNameCode;
    }

    public void setEquNameCode(String equNameCode) {
        this.equNameCode = equNameCode;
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

    public String getWorkerName() {
        return workerName;
    }

    public void setWorkerName(String workerName) {
        this.workerName = workerName;
    }

    public String getWorkerNameCode() {
        return workerNameCode;
    }

    public void setWorkerNameCode(String workerNameCode) {
        this.workerNameCode = workerNameCode;
    }

    public String getOverTime() {
        return overTime;
    }

    public void setOverTime(String overTime) {
        this.overTime = overTime;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public String getJobCode() {
        return jobCode;
    }

    public void setJobCode(String jobCode) {
        this.jobCode = jobCode;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("equName", getEquName())
            .append("equNameCode", getEquNameCode())
            .append("groupName", getGroupName())
            .append("groupNameCode", getGroupNameCode())
            .append("workerName", getWorkerName())
            .append("workerNameCode", getWorkerNameCode())
            .append("overTime", getOverTime())
            .append("orderCode", getOrderCode())
            .append("jobCode", getJobCode())
            .append("customer", getCustomer())
            .append("material", getMaterial())
            .append("jobName", getJobName())
            .append("planOutput", getPlanOutput())
            .append("realOutput", getRealOutput())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
