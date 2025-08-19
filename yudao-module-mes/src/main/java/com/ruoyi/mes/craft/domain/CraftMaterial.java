package com.ruoyi.mes.craft.domain;

import com.ruoyi.common.core.domain.BaseEntity;


public class CraftMaterial extends BaseEntity {
    private Long id;

    private Long craftId;

    private String materialName;

    private String materialCode;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCraftId() {
        return craftId;
    }

    public void setCraftId(Long craftId) {
        this.craftId = craftId;
    }

    public String getMaterialName() {
        return materialName;
    }

    public void setMaterialName(String materialName) {
        this.materialName = materialName;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }
}
