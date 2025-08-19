package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

/**
 * @author 薛光泽
 * @date 2022-07-20
 * mes_wms_area 库区
 */
public class MesArea extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属库房 */
    private MesWarehouse warehouse;

    /** 库区名称 */
    @Excel(name = "库区名称")
    private String areaName;

    /** 库区编码 */
    @Excel(name = "库区编码")
    private String areaNo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MesWarehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(MesWarehouse warehouse) {
        this.warehouse = warehouse;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaNo() {
        return areaNo;
    }

    public void setAreaNo(String areaNo) {
        this.areaNo = areaNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("areaName", areaName)
                .append("areaNo", areaNo)
                .toString();
    }
}
