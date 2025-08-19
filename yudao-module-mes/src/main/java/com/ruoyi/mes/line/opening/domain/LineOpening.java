package com.ruoyi.mes.line.opening.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;


public class LineOpening extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    /**  */
    @Excel(name = "物料编码")
    private String materialCode;

    /**  */
    @Excel(name = "物料名称")
    private String materialName;

    @Excel(name = "数量")
    private String openingNum;

    /**  */
    @Excel(name = "批次号")
    private String batchNumber;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(String batchNumber) {
        this.batchNumber = batchNumber;
    }

    public String getOpeningNum() {
        return openingNum;
    }

    public void setOpeningNum(String openingNum) {
        this.openingNum = openingNum;
    }


    @Override
    public String toString() {
        return "LineOpening{" +
                "id=" + id +
                ", materialCode='" + materialCode + '\'' +
                ", materialName='" + materialName + '\'' +
                ", batchNumber='" + batchNumber + '\'' +
                ", openingNum='" + openingNum + '\'' +
                '}';
    }
}
