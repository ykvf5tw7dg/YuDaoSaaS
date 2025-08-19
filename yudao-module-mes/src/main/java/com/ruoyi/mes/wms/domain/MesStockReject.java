package com.ruoyi.mes.wms.domain;

import java.util.Date;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 退货表(MesStockReject)实体类
 *
 * @author 薛光泽
 * @since 2022-12-14 06:09:39
 */
public class MesStockReject extends BaseEntity {
    private static final long serialVersionUID = 902886357665005387L;
    /**
     * ID
     */
    private Long id;
    /**
     * 入库单id
     */
    private Long stockInId;
    /**
     * 入库单编号
     */
    private String stockInNo;
    /**
     * 供应商id
     */
    private String supplierCode;
    /**
     * 供应商
     */
    private String supplier;
    /**
     * 退货日期
     */
    private Date rejectDate;
    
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
    /**
     * 状态
     */
    private String status;

    private String materialList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStockInId() {
        return stockInId;
    }

    public void setStockInId(Long stockInId) {
        this.stockInId = stockInId;
    }

    public String getStockInNo() {
        return stockInNo;
    }

    public void setStockInNo(String stockInNo) {
        this.stockInNo = stockInNo;
    }

    public String getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public Date getRejectDate() {
        return rejectDate;
    }

    public void setRejectDate(Date rejectDate) {
        this.rejectDate = rejectDate;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMaterialList() {
        return materialList;
    }

    public void setMaterialList(String materialList) {
        this.materialList = materialList;
    }
}

