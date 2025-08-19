package com.ruoyi.mes.line.inventory.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class LineInventory extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    private String inventoryCode;

    /**  */
    private String materialCode;

    /**  */
    private String materialName;
    /**  */
    private String inventoryNum;

    private String inventoryNumtrue;

    /**  */
    private String inventoryValue;

    private String status;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getInventoryCode() {
        return inventoryCode;
    }

    public void setInventoryCode(String inventoryCode) {
        this.inventoryCode = inventoryCode;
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

    public String getInventoryNum() {
        return inventoryNum;
    }

    public void setInventoryNum(String inventoryNum) {
        this.inventoryNum = inventoryNum;
    }

    public String getInventoryNumtrue() {
        return inventoryNumtrue;
    }

    public void setInventoryNumtrue(String inventoryNumtrue) {
        this.inventoryNumtrue = inventoryNumtrue;
    }

    public String getInventoryValue() {
        return inventoryValue;
    }

    public void setInventoryValue(String inventoryValue) {
        this.inventoryValue = inventoryValue;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    @Override
    public String toString() {
        return "LineInventory{" +
                "id=" + id +
                ", inventoryCode='" + inventoryCode + '\'' +
                ", materialCode='" + materialCode + '\'' +
                ", materialName='" + materialName + '\'' +
                ", inventoryNum='" + inventoryNum + '\'' +
                ", inventoryNumtrue='" + inventoryNumtrue + '\'' +
                ", inventoryValue='" + inventoryValue + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
