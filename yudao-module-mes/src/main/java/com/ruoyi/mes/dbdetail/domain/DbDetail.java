package com.ruoyi.mes.dbdetail.domain;

import com.ruoyi.common.core.domain.BaseEntity;

public class DbDetail extends BaseEntity{
    private static final long serialVersionUID = 1L;
    /**  */
    private Long id;
    private String cInvCode;
    private String qty;
    private String materialCode;
    private String cTVBatch;
    private String InvCode;
    private String MoCode;
    private String SortSeq;
    private String salesId;

    private String dbdbh;

    private String materialName;


    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getDbdbh() {
        return dbdbh;
    }

    public void setDbdbh(String dbdbh) {
        this.dbdbh = dbdbh;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getcInvCode() {
        return cInvCode;
    }

    public void setcInvCode(String cInvCode) {
        this.cInvCode = cInvCode;
    }

    public String getQty() {
        return qty;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getcTVBatch() {
        return cTVBatch;
    }

    public void setcTVBatch(String cTVBatch) {
        this.cTVBatch = cTVBatch;
    }

    public String getInvCode() {
        return InvCode;
    }

    public void setInvCode(String invCode) {
        InvCode = invCode;
    }

    public String getMoCode() {
        return MoCode;
    }

    public void setMoCode(String moCode) {
        MoCode = moCode;
    }

    public String getSortSeq() {
        return SortSeq;
    }

    public void setSortSeq(String sortSeq) {
        SortSeq = sortSeq;
    }

    public String getSalesId() {
        return salesId;
    }

    public void setSalesId(String salesId) {
        this.salesId = salesId;
    }


}
