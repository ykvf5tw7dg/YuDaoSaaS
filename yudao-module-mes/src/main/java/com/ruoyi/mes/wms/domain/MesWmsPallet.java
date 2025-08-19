package com.ruoyi.mes.wms.domain;

import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

/**
 * (MesWmsPallet)实体类
 *
 * @author 薛光泽
 * @since 2022-09-02 11:25:36
 */
public class MesWmsPallet extends BaseEntity {
    private static final long serialVersionUID = -45567505712325955L;
    
    private Integer id;
    /**
     * 托盘类型：in入库、out出库
     */
    private Integer palletType;
    /**
     * 盘号
     */
    private String palletNo;
    /**
     * 所属仓库id
     */
    private Integer whseId;
    private String whseName;
    /**
     * 描述
     */
    private String remark;

    private Integer num;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPalletType() {
        return palletType;
    }

    public void setPalletType(Integer palletType) {
        this.palletType = palletType;
    }

    public String getPalletNo() {
        return palletNo;
    }

    public void setPalletNo(String palletNo) {
        this.palletNo = palletNo;
    }

    public Integer getWhseId() {
        return whseId;
    }

    public void setWhseId(Integer whseId) {
        this.whseId = whseId;
    }

    public String getWhseName() {
        return whseName;
    }

    public void setWhseName(String whseName) {
        this.whseName = whseName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("palletType", palletType)
                .append("palletNo", palletNo)
                .append("whseId", whseId)
                .append("remark", remark)
                .append("num", num)
                .toString();
    }
}

