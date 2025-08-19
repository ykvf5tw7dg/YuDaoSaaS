package com.ruoyi.mes.wms.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.util.Date;

/**
 * @author 光泽
 * @date 2022-07-20
 * mes_wms_batch 批次
 */
public class MesBatch extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 入库单id */
    private Long stockInId;

    /** 批号 */
    private String batchNo;

    /** 供应商名称 */
    private String supplier;

    /** 收货日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date receiveDate;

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

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public Date getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(Date receiveDate) {
        this.receiveDate = receiveDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("id", id)
                .append("stockInId", stockInId)
                .append("batchNo", batchNo)
                .append("supplier", supplier)
                .append("receiveDate", receiveDate)
                .toString();
    }
}
