package com.ruoyi.mes.wms.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.Date;

/**
 * @author 光泽
 * @date 2022-07-30
 * mes_wms_stock_in 入库单
 */
public class MesStockIn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;
    private String delIds;

    /** 入库单编号 */
    private String stockInNo;

    /** 入库单状态 */
    private String stockInStatus;

    /** 入库单类型 */
    private String stockInType;

    /** 仓库id */
    private Long whseId;
    private String whseName;

    /** 供应商id */
    private Long supplierCode;

    /** 供应商名称 */
    private String supplier;

    /** 到货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date arrivalDate;

    /** 收货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date receiveDate;

    private String materialList;

    private Long stockMoveId;

    private String item1;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDelIds() {
        return delIds;
    }

    public void setDelIds(String delIds) {
        this.delIds = delIds;
    }

    public String getStockInNo() {
        return stockInNo;
    }

    public void setStockInNo(String stockInNo) {
        this.stockInNo = stockInNo;
    }

    public String getStockInStatus() {
        return stockInStatus;
    }

    public void setStockInStatus(String stockInStatus) {
        this.stockInStatus = stockInStatus;
    }

    public String getStockInType() {
        return stockInType;
    }

    public void setStockInType(String stockInType) {
        this.stockInType = stockInType;
    }

    public Long getWhseId() {
        return whseId;
    }

    public void setWhseId(Long whseId) {
        this.whseId = whseId;
    }

    public String getWhseName() {
        return whseName;
    }

    public void setWhseName(String whseName) {
        this.whseName = whseName;
    }

    public Long getSupplierCode() {
        return supplierCode;
    }

    public void setSupplierCode(Long supplierCode) {
        this.supplierCode = supplierCode;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public Date getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(Date arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public Date getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(Date receiveDate) {
        this.receiveDate = receiveDate;
    }

    public String getMaterialList() {
        return materialList;
    }

    public void setMaterialList(String materialList) {
        this.materialList = materialList;
    }

    public Long getStockMoveId() {
        return stockMoveId;
    }

    public void setStockMoveId(Long stockMoveId) {
        this.stockMoveId = stockMoveId;
    }

    public String getItem1() {
        return item1;
    }

    public void setItem1(String item1) {
        this.item1 = item1;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("stockInNo", stockInNo)
                .append("stockInStatus", stockInStatus)
                .append("stockInType", stockInType)
                .append("supplierCode", supplierCode)
                .append("supplier", supplier)
                .append("arrivalDate", arrivalDate)
                .append("receiveDate", receiveDate)
                .append("materialList", materialList)
                .toString();
    }
}
