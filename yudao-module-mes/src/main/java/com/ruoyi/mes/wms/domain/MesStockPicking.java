package com.ruoyi.mes.wms.domain;

import java.util.Date;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 设备台账表(MesStockPicking)实体类
 *
 * @author 薛光泽
 * @since 2022-09-27 10:47:45
 */
public class MesStockPicking extends BaseEntity {
    private static final long serialVersionUID = 610445036303268717L;
    /**
     * ID
     */
    private Long id;
    /**
     * 出库单id
     */
    private Long stockOutId;
    /**
     * 出库单编号
     */
    private String stockOutNo;
    /**
     * 拣货单编号
     */
    private String stockPickingNo;
    /**
     * 拣货单状态
     */
    private String stockPickingStatus;
    /**
     * 需求日期
     */
    private Date outDate;
    /**
     * 收货人
     */
    private String receiver;
    /**
     * 收货人电话
     */
    private String receiverPhone;
    /**
     * 执行人
     */
    private String userName;
    /**
     * 执行人id
     */
    private String userNameCode;
    /**
     * 完成日期
     */
    private Date finishDate;
    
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

    public Long getStockOutId() {
        return stockOutId;
    }

    public void setStockOutId(Long stockOutId) {
        this.stockOutId = stockOutId;
    }

    public String getStockOutNo() {
        return stockOutNo;
    }

    public void setStockOutNo(String stockOutNo) {
        this.stockOutNo = stockOutNo;
    }

    public String getStockPickingNo() {
        return stockPickingNo;
    }

    public void setStockPickingNo(String stockPickingNo) {
        this.stockPickingNo = stockPickingNo;
    }

    public String getStockPickingStatus() {
        return stockPickingStatus;
    }

    public void setStockPickingStatus(String stockPickingStatus) {
        this.stockPickingStatus = stockPickingStatus;
    }

    public Date getOutDate() {
        return outDate;
    }

    public void setOutDate(Date outDate) {
        this.outDate = outDate;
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

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserNameCode() {
        return userNameCode;
    }

    public void setUserNameCode(String userNameCode) {
        this.userNameCode = userNameCode;
    }

    public Date getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(Date finishDate) {
        this.finishDate = finishDate;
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

