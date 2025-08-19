package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

/**
 * @author 光泽
 * @date 2022-07-20
 * mes_wms_position 库位
 */
public class MesPosition extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 所属库房 */
    private MesWarehouse warehouse;

    /** 库区 */
    private MesArea area;

    /** 库位名称 */
    @Excel(name = "库位名称")
    private String posName;

    /** 库位编码 */
    @Excel(name = "库位编码")
    private String posNo;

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

    public MesArea getArea() {
        return area;
    }

    public void setArea(MesArea area) {
        this.area = area;
    }

    public String getPosName() {
        return posName;
    }

    public void setPosName(String posName) {
        this.posName = posName;
    }

    public String getPosNo() {
        return posNo;
    }

    public void setPosNo(String posNo) {
        this.posNo = posNo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("posName", posName)
                .append("posNo", posNo)
                .toString();
    }
}
