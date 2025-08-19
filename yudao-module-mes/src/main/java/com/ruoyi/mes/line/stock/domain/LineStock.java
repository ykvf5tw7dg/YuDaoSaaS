package com.ruoyi.mes.line.stock.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class LineStock extends BaseEntity
{
    private static final long serialVersionUID = 1L;


    /**  */
    private String materialCode;

    /**  */
    private String materialName;


    private String stockNum;

    /**  */
    private String useNum;


    private String useableNum;




    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getStockNum() {
        return stockNum;
    }

    public void setStockNum(String stockNum) {
        this.stockNum = stockNum;
    }

    public String getUseNum() {
        return useNum;
    }

    public void setUseNum(String useNum) {
        this.useNum = useNum;
    }

    public String getUseableNum() {
        return useableNum;
    }

    public void setUseableNum(String useableNum) {
        this.useableNum = useableNum;
    }



}
