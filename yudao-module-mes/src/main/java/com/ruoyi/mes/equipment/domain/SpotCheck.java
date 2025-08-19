package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
public class SpotCheck extends BaseEntity {
    private static final long serialVersionUID = 1L;
    /**
     * ID
     */
    private Long id;

    /**
     * 全称
     */
    private String equName;
    /**
     * 全称
     */
    private String equNameCode;

    /**
     * 简称
     */
    private String workDate;
    /**
     * 英文名
     */
    private String content;

    /**
     * 执行人
     */
    private String contact;
    /**
     * 执行人
     */
    private String operator;
    /**
     * 联系人
     */
    private String operatorCode;

    /**
     * 手机
     */
    private String phone;
    /**
     * 邮箱
     */
    private String status;
    private String troubleLocation;

    private String solveDate;

    private String spotParams;
    private List<SpotParam> spotParamList;
    private String spotSchemes;
    private List<SpotScheme> spotSchemeList;
    private Integer equId;
    private String maintainStatus;

    public Integer getEquId() {
        return equId;
    }

    public void setEquId(Integer equId) {
        this.equId = equId;
    }

    public String getMaintainStatus() {
        return maintainStatus;
    }

    public void setMaintainStatus(String maintainStatus) {
        this.maintainStatus = maintainStatus;
    }

    private String orderCode;

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public String getSpotParams() {
        return spotParams;
    }

    public void setSpotParams(String spotParams) {
        this.spotParams = spotParams;
    }

    public List<SpotParam> getSpotParamList() {
        return spotParamList;
    }

    public void setSpotParamList(List<SpotParam> spotParamList) {
        this.spotParamList = spotParamList;
    }

    public String getSpotSchemes() {
        return spotSchemes;
    }

    public void setSpotSchemes(String spotSchemes) {
        this.spotSchemes = spotSchemes;
    }

    public List<SpotScheme> getSpotSchemeList() {
        return spotSchemeList;
    }

    public void setSpotSchemeList(List<SpotScheme> spotSchemeList) {
        this.spotSchemeList = spotSchemeList;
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
}
