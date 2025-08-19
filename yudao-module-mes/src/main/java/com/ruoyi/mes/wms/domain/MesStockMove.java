package com.ruoyi.mes.wms.domain;

import java.util.Date;
import java.util.List;

import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备台账表(MesStockMove)实体类
 *
 * @author 薛光泽
 * @since 2022-10-18 00:41:19
 */
public class MesStockMove extends BaseEntity {
    private static final long serialVersionUID = -69159616637421525L;
    /**
     * ID
     */
    private Long id;
    /**
     * 调拨单编号
     */
    private String stockMoveNo;
    /**
     * 调拨单状态
     */
    private String stockMoveStatus;
    /**
     * 业务类型
     */
    private String stockMoveType;
    /**
     * 调出库房
     */
    private Long outWhseId;
    private String outWhseName;
    /**
     * 调入库房
     */
    private Long inWhseId;
    private String inWhseName;
    
    private String createBy;
    /**
     * 创建时间
     */
    private Date createTime;
    
    private String updateBy;
    /**
     * 更新时间
     */
    private Date updateTime;
    
    private String remark;

    private String materialList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStockMoveNo() {
        return stockMoveNo;
    }

    public void setStockMoveNo(String stockMoveNo) {
        this.stockMoveNo = stockMoveNo;
    }

    public String getStockMoveStatus() {
        return stockMoveStatus;
    }

    public void setStockMoveStatus(String stockMoveStatus) {
        this.stockMoveStatus = stockMoveStatus;
    }

    public String getStockMoveType() {
        return stockMoveType;
    }

    public void setStockMoveType(String stockMoveType) {
        this.stockMoveType = stockMoveType;
    }

    public Long getOutWhseId() {
        return outWhseId;
    }

    public void setOutWhseId(Long outWhseId) {
        this.outWhseId = outWhseId;
    }

    public Long getInWhseId() {
        return inWhseId;
    }

    public void setInWhseId(Long inWhseId) {
        this.inWhseId = inWhseId;
    }

    public String getOutWhseName() {
        return outWhseName;
    }

    public void setOutWhseName(String outWhseName) {
        this.outWhseName = outWhseName;
    }

    public String getInWhseName() {
        return inWhseName;
    }

    public void setInWhseName(String inWhseName) {
        this.inWhseName = inWhseName;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(String updateBy) {
        this.updateBy = updateBy;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getMaterialList() {
        return materialList;
    }

    public void setMaterialList(String materialList) {
        this.materialList = materialList;
    }
}

