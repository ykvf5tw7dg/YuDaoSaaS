package com.ruoyi.mes.task.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.mes.check.domain.MesCheck;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 加工任务对象 mes_task
 *
 * @author robin
 * @date 2022-03-21
 */
public class MesTask extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /**  */
    private String equName;

    /**  */
    private String equNameCode;

    /**  */
    private String banzuName;

    /**  */
    private String banzuNameCode;
    /**  */
    private String groupName;

    /**  */
    private String groupNameCode;

    /**  */
    private String workerName;

    /**  */
    private String workerNameCode;

    /**  */
    private String overTime;

    /**  */
    private String orderCode;

    /**  */
    private String craftCode;

    /**  */
    private String customer;

    /**  */
    private String material;

    /**  */
    private String craft;

    /**  */
    private BigDecimal planOutput;

    /**  */
    private BigDecimal realOutput;

    private String status;

    private MesCheck check;

    private String post;

    private String postCode;

    private String planStartdate;

    private String planEnddate;

    private int workTime;

    private String auditor;

    private String auditorCode;

    private String batchNumbers;

    private String station;

    private String loss;

    private String saleOrderCode;

    private String saleOrderStatus;

    private String cancleStatus;

    private Long lineId;

    private String lineName;


    private BigDecimal addOrderNum;

    private BigDecimal totalNum;


    private String ids;


    private String month;


    public String getCancleStatus() {
        return cancleStatus;
    }

    public void setCancleStatus(String cancleStatus) {
        this.cancleStatus = cancleStatus;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public String getSaleOrderStatus() {
        return saleOrderStatus;
    }

    public void setSaleOrderStatus(String saleOrderStatus) {
        this.saleOrderStatus = saleOrderStatus;
    }

    public BigDecimal getAddOrderNum() {
        return addOrderNum;
    }

    public void setAddOrderNum(BigDecimal addOrderNum) {
        this.addOrderNum = addOrderNum;
    }

    public BigDecimal getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(BigDecimal totalNum) {
        this.totalNum = totalNum;
    }

    public Long getLineId() {
        return lineId;
    }

    public void setLineId(Long lineId) {
        this.lineId = lineId;
    }

    public String getLineName() {
        return lineName;
    }

    public void setLineName(String lineName) {
        this.lineName = lineName;
    }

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

    public String getCraftCode() {
        return craftCode;
    }

    public void setCraftCode(String craftCode) {
        this.craftCode = craftCode;
    }

    public String getCraft() {
        return craft;
    }

    public void setCraft(String craft) {
        this.craft = craft;
    }

    public BigDecimal getPlanOutput() {
        return planOutput;
    }

    public void setPlanOutput(BigDecimal planOutput) {
        this.planOutput = planOutput;
    }

    public BigDecimal getRealOutput() {
        return realOutput;
    }

    public void setRealOutput(BigDecimal realOutput) {
        this.realOutput = realOutput;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public MesCheck getCheck() {
        return check;
    }

    public void setCheck(MesCheck check) {
        this.check = check;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getPostCode() {
        return postCode;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }

    public String getBanzuName() {
        return banzuName;
    }

    public void setBanzuName(String banzuName) {
        this.banzuName = banzuName;
    }

    public String getBanzuNameCode() {
        return banzuNameCode;
    }

    public void setBanzuNameCode(String banzuNameCode) {
        this.banzuNameCode = banzuNameCode;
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

    public int getWorkTime() {
        return workTime;
    }

    public void setWorkTime(int workTime) {
        this.workTime = workTime;
    }

    public String getAuditor() {
        return auditor;
    }

    public void setAuditor(String auditor) {
        this.auditor = auditor;
    }

    public String getAuditorCode() {
        return auditorCode;
    }

    public void setAuditorCode(String auditorCode) {
        this.auditorCode = auditorCode;
    }

    public String getBatchNumbers() {
        return batchNumbers;
    }

    public void setBatchNumbers(String batchNumbers) {
        this.batchNumbers = batchNumbers;
    }


    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }


    public String getLoss() {
        return loss;
    }

    public String getSaleOrderCode() {
        return saleOrderCode;
    }

    public void setSaleOrderCode(String saleOrderCode) {
        this.saleOrderCode = saleOrderCode;
    }

    public void setLoss(String loss) {
        this.loss = loss;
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
            .append("customer", getCustomer())
            .append("material", getMaterial())
            .append("planOutput", getPlanOutput())
            .append("realOutput", getRealOutput())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
                .append("batchNumbers",getBatchNumbers())
            .toString();
    }
}
