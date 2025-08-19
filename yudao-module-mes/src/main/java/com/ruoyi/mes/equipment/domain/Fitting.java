package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 维修单配件
 */
public class Fitting extends BaseEntity {
    private Long id;
    /**
     * 维修单id
     */
    private Long equipmentMaintainId;
    /**
     * 配件名称
     */
    private String name;
    /**
     * 配件数量
     */
    private Integer amount;
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getEquipmentMaintainId() {
        return equipmentMaintainId;
    }
    
    public void setEquipmentMaintainId(Long equipmentMaintainId) {
        this.equipmentMaintainId = equipmentMaintainId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public Integer getAmount() {
        return amount;
    }
    
    public void setAmount(Integer amount) {
        this.amount = amount;
    }
}
