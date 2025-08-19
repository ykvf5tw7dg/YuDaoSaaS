package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
public class Repair extends BaseEntity
{
    private static final long serialVersionUID = 1L;
    /** ID */
    private Long id;
    private Long spotCheckId;
    /** 全称 */
    private String equName;
    /** 全称 */
    private String equNameCode;

    /** 简称 */
    private String workDate;
    /** 英文名 */
    private String content;

    /** 联系人 */
    private String contact;

    /** 保养人 */
    private String operator;
    /** 保养人 */
    private String operatorCode;

    /** 手机 */
    private String phone;

    /** 邮箱 */
    private String status;

    private String troubleLocation;

    private String solveDate;
    private String levelRepair;

    private String workStation;

    private String repairRemind;
    private String repairTimeNext;
    private String repairCode;
    private String planDate;

    public String getRepairCode() {
        return repairCode;
    }

    public void setRepairCode(String repairCode) {
        this.repairCode = repairCode;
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

    public String getLevelRepair() {
        return levelRepair;
    }

    public void setLevelRepair(String levelRepair) {
        this.levelRepair = levelRepair;
    }

    public String getWorkStation() {
        return workStation;
    }

    public void setWorkStation(String workStation) {
        this.workStation = workStation;
    }


    public String getSolveDate() {
        return solveDate;
    }

    public void setSolveDate(String solveDate) {
        this.solveDate = solveDate;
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

    public String getWorkDate() {
        return workDate;
    }

    public void setWorkDate(String workDate) {
        this.workDate = workDate;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTroubleLocation() {
        return troubleLocation;
    }

    public void setTroubleLocation(String troubleLocation) {
        this.troubleLocation = troubleLocation;
    }

    public Long getSpotCheckId() {
        return spotCheckId;
    }

    public void setSpotCheckId(Long spotCheckId) {
        this.spotCheckId = spotCheckId;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperatorCode() {
        return operatorCode;
    }

    public void setOperatorCode(String operatorCode) {
        this.operatorCode = operatorCode;
    }

    public String getPlanDate() {
        return planDate;
    }

    public void setPlanDate(String planDate) {
        this.planDate = planDate;
    }
}
