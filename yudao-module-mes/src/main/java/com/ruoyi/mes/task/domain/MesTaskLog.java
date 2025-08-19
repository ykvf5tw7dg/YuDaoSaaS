package com.ruoyi.mes.task.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 任务日志对象 mes_task_log
 * 
 * @author robin
 * @date 2023-03-27
 */
public class MesTaskLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 加工任务ID */
    private String taskId;

    /** 加工人员名称 */
    private String workerName;

    /** 加工人员编码 */
    private String workerNameCode;

    /** 加工时间 */
    private Date overTime;

    /** 加工产量 */
    private BigDecimal realOutput;
    /** 加工产量 */
    private BigDecimal equOutput;

    /**  */
    private String status;

    private String auditor;

    private String auditorCode;

    private String orderCode;

    private String equName;

    private String equNameCode;

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setTaskId(String taskId) 
    {
        this.taskId = taskId;
    }

    public String getTaskId() 
    {
        return taskId;
    }
    public void setWorkerName(String workerName) 
    {
        this.workerName = workerName;
    }

    public String getWorkerName() 
    {
        return workerName;
    }
    public void setWorkerNameCode(String workerNameCode) 
    {
        this.workerNameCode = workerNameCode;
    }

    public String getWorkerNameCode() 
    {
        return workerNameCode;
    }
    public void setOverTime(Date overTime) 
    {
        this.overTime = overTime;
    }

    public Date getOverTime() 
    {
        return overTime;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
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

    public BigDecimal getRealOutput() {
        return realOutput;
    }

    public void setRealOutput(BigDecimal realOutput) {
        this.realOutput = realOutput;
    }

    public BigDecimal getEquOutput() {
        return equOutput;
    }

    public void setEquOutput(BigDecimal equOutput) {
        this.equOutput = equOutput;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("taskId", getTaskId())
            .append("workerName", getWorkerName())
            .append("workerNameCode", getWorkerNameCode())
            .append("overTime", getOverTime())
            .append("realOutput", getRealOutput())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
