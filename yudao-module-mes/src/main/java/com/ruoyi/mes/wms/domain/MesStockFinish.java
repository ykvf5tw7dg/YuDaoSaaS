package com.ruoyi.mes.wms.domain;

import java.util.Date;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出库交接(MesStockFinish)实体类
 *
 * @author 薛光泽
 * @since 2022-10-16 00:29:08
 */
public class MesStockFinish extends BaseEntity {
    private static final long serialVersionUID = 437429507956493821L;
    /**
     * ID
     */
    private Integer id;
    /**
     * 交接单编号
     */
    private String stockFinishNo;
    /**
     * 出库单id
     */
    private Integer stockOutId;
    /**
     * 出库单编号
     */
    private String stockOutNo;
    /**
     * 接收人
     */
    private String receiver;
    /**
     * 接收时间
     */
    private Date receiveDate;
    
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
     * 状态0初始1完成
     */
    private String status;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getStockFinishNo() {
        return stockFinishNo;
    }

    public void setStockFinishNo(String stockFinishNo) {
        this.stockFinishNo = stockFinishNo;
    }

    public Integer getStockOutId() {
        return stockOutId;
    }

    public void setStockOutId(Integer stockOutId) {
        this.stockOutId = stockOutId;
    }

    public String getStockOutNo() {
        return stockOutNo;
    }

    public void setStockOutNo(String stockOutNo) {
        this.stockOutNo = stockOutNo;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public Date getReceiveDate() {
        return receiveDate;
    }

    public void setReceiveDate(Date receiveDate) {
        this.receiveDate = receiveDate;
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

}

