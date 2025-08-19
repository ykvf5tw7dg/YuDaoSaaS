package com.ruoyi.mes.check.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 任务日志对象 mes_task_log
 * 
 * @author robin
 * @date 2023-03-27
 */
public class MesCheckLog extends BaseEntity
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

    /** 加工人员名称 */
    private String equName;

    /** 加工人员编码 */
    private String equNameCode;

    /** 加工时间 */
    private String overTime;

    /** 加工产量 */
    private Long realOutput;
    /** 加工产量 */
    private String reason;

    /**  */
    private String status;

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
    public void setOverTime(String overTime)
    {
        this.overTime = overTime;
    }

    public String getOverTime()
    {
        return overTime;
    }
    public void setRealOutput(Long realOutput) 
    {
        this.realOutput = realOutput;
    }

    public Long getRealOutput() 
    {
        return realOutput;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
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
