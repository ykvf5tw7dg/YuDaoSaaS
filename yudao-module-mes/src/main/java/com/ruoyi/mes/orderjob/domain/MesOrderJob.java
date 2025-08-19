package com.ruoyi.mes.orderjob.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 工艺管理对象 mes_order_job
 *
 * @author robin
 * @date 2022-03-21
 */
public class MesOrderJob extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    private String orderCode;

    private String craft;

    private String craftCode;
    /** 计划产量 */
    @Excel(name = "计划产量")
    private String planOutput;

    /** 计划日期 */
    @Excel(name = "计划日期")
    private String planStartdate;

    /**  */
    @Excel(name = "", width = 30, dateFormat = "yyyy-MM-dd")
    private String planEnddate;

    private int workTime;

    private String post;
    private String postCode;
    /**  */
    @Excel(name = "")
    private String status;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setPlanOutput(String planOutput)
    {
        this.planOutput = planOutput;
    }

    public String getPlanOutput()
    {
        return planOutput;
    }
    public void setPlanStartdate(String planStartdate)
    {
        this.planStartdate = planStartdate;
    }

    public String getPlanStartdate()
    {
        return planStartdate;
    }
    public void setPlanEnddate(String planEnddate)
    {
        this.planEnddate = planEnddate;
    }

    public String getPlanEnddate()
    {
        return planEnddate;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    public int getWorkTime() {
        return workTime;
    }

    public void setWorkTime(int workTime) {
        this.workTime = workTime;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public String getCraft() {
        return craft;
    }

    public void setCraft(String craft) {
        this.craft = craft;
    }

    public String getCraftCode() {
        return craftCode;
    }

    public void setCraftCode(String craftCode) {
        this.craftCode = craftCode;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getPostCode() {
        return postCode;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("planOutput", getPlanOutput())
            .append("planStartdate", getPlanStartdate())
            .append("planEnddate", getPlanEnddate())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
