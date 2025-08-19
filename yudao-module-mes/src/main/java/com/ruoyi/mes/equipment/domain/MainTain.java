package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
public class MainTain extends BaseEntity
{
    private static final long serialVersionUID = 1L;
    /** ID */
    private Long id;
    private Long spotCheckId;
    /** 全称 */
    private String equName;
    /** 全称 */
    private String equNameCode;
    /**
     * 配件
     */
    private String fittings;

    /**
     * 配件List
     */
    private List<Fitting> fittingsList;

    /**
     * 故障现象List
     */
    private List<Stoppage> stoppagesList;

    /**
     * 故障现象
     */
    private String stoppagePhenomena;

    /** 简称 */
    private String workDate;
    /** 英文名 */
    private String content;

    /** 申请人 */
    private String contact;
    /** 维修人 */
    private String operator;
    /** 维修人 */
    private String operatorCode;

    /** 手机 */
    private String phone;
    /** 邮箱 */
    private String status;
    private String troubleLocation;
    private String solveDate;
    /**
     * 维修上报标识码
     * @return
     */
    private String identCode;
    private String approval;
    private String approvalStatus;
    private String maintainCode;

    private String planDate;

    public String getMaintainCode() {
        return maintainCode;
    }

    public void setMaintainCode(String maintainCode) {
        this.maintainCode = maintainCode;
    }

    public String getApproval() {
        return approval;
    }

    public void setApproval(String approval) {
        this.approval = approval;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public String getIdentCode() {
        return identCode;
    }

    public void setIdentCode(String identCode) {
        this.identCode = identCode;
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

    public String getFittings() {
        return fittings;
    }

    public void setFittings(String fittings) {
        this.fittings = fittings;
    }

    public List<Fitting> getFittingsList() {
        return fittingsList;
    }

    public void setFittingsList(List<Fitting> fittingsList) {
        this.fittingsList = fittingsList;
    }

    public List<Stoppage> getStoppagesList() {
        return stoppagesList;
    }

    public void setStoppagesList(List<Stoppage> stoppagesList) {
        this.stoppagesList = stoppagesList;
    }

    public String getStoppagePhenomena() {
        return stoppagePhenomena;
    }

    public void setStoppagePhenomena(String stoppagePhenomena) {
        this.stoppagePhenomena = stoppagePhenomena;
    }

    public String getPlanDate() {
        return planDate;
    }

    public void setPlanDate(String planDate) {
        this.planDate = planDate;
    }
}
