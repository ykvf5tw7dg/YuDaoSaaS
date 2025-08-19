package com.ruoyi.mes.wms.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.Date;

/**
 * @author 光泽
 * @date 2022-08-06
 * mes_wms_stock_out 出库单
 */
public class MesStockOut extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 出库单编号 */
    private String stockOutNo;

    /** 出库单状态 */
    private String stockOutStatus;

    /** 出库单类型 */
    private String stockOutType;

    /** 出库日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date outDate;

    /** 目的地 */
    private String destination;

    /** 收货人 */
    private String receiver;

    /** 收货人电话 */
    private String receiverPhone;

    /** 目的仓库 */
    private MesWarehouse warehouse;

    private String materialList;

    private Long stockMoveId;

    private String item1;
    private String item2;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStockOutNo() {
        return stockOutNo;
    }

    public void setStockOutNo(String stockOutNo) {
        this.stockOutNo = stockOutNo;
    }

    public String getStockOutStatus() {
        return stockOutStatus;
    }

    public void setStockOutStatus(String stockOutStatus) {
        this.stockOutStatus = stockOutStatus;
    }

    public String getStockOutType() {
        return stockOutType;
    }

    public void setStockOutType(String stockOutType) {
        this.stockOutType = stockOutType;
    }

    public Date getOutDate() {
        return outDate;
    }

    public void setOutDate(Date outDate) {
        this.outDate = outDate;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public MesWarehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(MesWarehouse warehouse) {
        this.warehouse = warehouse;
    }

    public String getMaterialList() {
        return materialList;
    }

    public void setMaterialList(String materialList) {
        this.materialList = materialList;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getReceiverPhone() {
        return receiverPhone;
    }

    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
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

    public String getItem2() {
        return item2;
    }

    public void setItem2(String item2) {
        this.item2 = item2;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("stockOutNo", stockOutNo)
                .append("stockOutStatus", stockOutStatus)
                .append("stockOutType", stockOutType)
                .append("outDate", outDate)
                .append("destination", destination)
                .append("warehouse", warehouse)
                .append("materialList", materialList)
                .toString();
    }
}
