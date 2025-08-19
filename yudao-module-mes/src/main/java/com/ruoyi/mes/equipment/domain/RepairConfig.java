package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

public class RepairConfig extends BaseEntity {
    private Integer id;

    private String levelRepair;

    private String repairCyl;

    private String repairIssue;

    private String approver;

    private Date createTime;

    private Date updateTime;

    private String status;

    private String remark;
    private String days;
    private String equCode;
    private String equName;
    private String repairRemind;
    private String repairTimeNext;
    private String repairTimeLast;
    private String approvalStatus;

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getEquCode() {
        return equCode;
    }

    public void setEquCode(String equCode) {
        this.equCode = equCode;
    }

    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName;
    }

    public String getRepairRemind() {
        return repairRemind;
    }

    public void setRepairRemind(String repairRemind) {
        this.repairRemind = repairRemind;
    }

    public String getRepairTimeNext() {
        return repairTimeNext;
    }

    public void setRepairTimeNext(String repairTimeNext) {
        this.repairTimeNext = repairTimeNext;
    }

    public String getRepairTimeLast() {
        return repairTimeLast;
    }

    public void setRepairTimeLast(String repairTimeLast) {
        this.repairTimeLast = repairTimeLast;
    }

    public String getDays() {
        return days;
    }

    public void setDays(String days) {
        this.days = days;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getLevelRepair() {
        return levelRepair;
    }

    public void setLevelRepair(String levelRepair) {
        this.levelRepair = levelRepair == null ? null : levelRepair.trim();
    }

    public String getRepairCyl() {
        return repairCyl;
    }

    public void setRepairCyl(String repairCyl) {
        this.repairCyl = repairCyl == null ? null : repairCyl.trim();
    }

    public String getRepairIssue() {
        return repairIssue;
    }

    public void setRepairIssue(String repairIssue) {
        this.repairIssue = repairIssue == null ? null : repairIssue.trim();
    }

    public String getApprover() {
        return approver;
    }

    public void setApprover(String approver) {
        this.approver = approver == null ? null : approver.trim();
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status == null ? null : status.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }
}
