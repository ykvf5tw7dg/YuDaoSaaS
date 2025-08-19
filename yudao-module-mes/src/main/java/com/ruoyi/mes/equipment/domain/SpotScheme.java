package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class SpotScheme extends BaseEntity {
    private Integer id;

    private Integer equId;

    private String equName;

    private String equCode;

    private String spotName;

    private String spotRemark;

    private String spotResult;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getEquId() {
        return equId;
    }

    public void setEquId(Integer equId) {
        this.equId = equId;
    }

    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName == null ? null : equName.trim();
    }

    public String getEquCode() {
        return equCode;
    }

    public void setEquCode(String equCode) {
        this.equCode = equCode == null ? null : equCode.trim();
    }

    public String getSpotName() {
        return spotName;
    }

    public void setSpotName(String spotName) {
        this.spotName = spotName == null ? null : spotName.trim();
    }

    public String getSpotRemark() {
        return spotRemark;
    }

    public void setSpotRemark(String spotRemark) {
        this.spotRemark = spotRemark == null ? null : spotRemark.trim();
    }

    public String getSpotResult() {
        return spotResult;
    }

    public void setSpotResult(String spotResult) {
        this.spotResult = spotResult == null ? null : spotResult.trim();
    }
}
