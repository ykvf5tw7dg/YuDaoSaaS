package com.ruoyi.mes.equipment.domain;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 维修单故障
 */
public class Stoppage extends BaseEntity {
    private Long id;
    /**
     * 维修单id
     */
    private Long equipmentMaintainId;
    /**
     * 故障现象名称
     */
    private String name;
    /**
     * 故障现象编码
     */
    private String code;
    
    private int count;
    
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
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public int getCount() {
        return count;
    }
    
    public void setCount(int count) {
        this.count = count;
    }
}
