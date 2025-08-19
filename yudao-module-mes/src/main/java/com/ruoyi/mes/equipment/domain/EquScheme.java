package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 通知公告表 sys_notice
 *
 * @author ruoyi
 */
public class EquScheme extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;
    /** 方案名称 */
    private String schemeName;
    /** 设备名称 */
    private String equName;
    /** 设备编码 */
    private String equNameCode;

    private String remarkRepair;
    private String remarkMaintain;
    private String remarkSpot;


    private String spotCycle;
    private String spotTimeLast;
    private String spotRemind;
    private String spotTimeNext;


    private String repairCycle;
    private String repairTimeLast;
    private String repairRemind;
    private String repairTimeNext;


    public String getSchemeName() {
        return schemeName;
    }

    public void setSchemeName(String schemeName) {
        this.schemeName = schemeName;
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


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRemarkRepair() {
        return remarkRepair;
    }

    public void setRemarkRepair(String remarkRepair) {
        this.remarkRepair = remarkRepair;
    }

    public String getRemarkMaintain() {
        return remarkMaintain;
    }

    public void setRemarkMaintain(String remarkMaintain) {
        this.remarkMaintain = remarkMaintain;
    }

    public String getRemarkSpot() {
        return remarkSpot;
    }

    public void setRemarkSpot(String remarkSpot) {
        this.remarkSpot = remarkSpot;
    }


    public String getSpotCycle() {
        return spotCycle;
    }

    public void setSpotCycle(String spotCycle) {
        this.spotCycle = spotCycle;
    }

    public String getSpotTimeLast() {
        return spotTimeLast;
    }

    public void setSpotTimeLast(String spotTimeLast) {
        this.spotTimeLast = spotTimeLast;
    }

    public String getSpotRemind() {
        return spotRemind;
    }

    public void setSpotRemind(String spotRemind) {
        this.spotRemind = spotRemind;
    }

    public String getSpotTimeNext() {
        return spotTimeNext;
    }

    public void setSpotTimeNext(String spotTimeNext) {
        this.spotTimeNext = spotTimeNext;
    }

    public String getRepairCycle() {
        return repairCycle;
    }

    public void setRepairCycle(String repairCycle) {
        this.repairCycle = repairCycle;
    }

    public String getRepairTimeLast() {
        return repairTimeLast;
    }

    public void setRepairTimeLast(String repairTimeLast) {
        this.repairTimeLast = repairTimeLast;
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
}
