package com.ruoyi.mes.plan.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 生产计划对象 mes_plan
 * 
 * @author robin
 * @date 2022-12-14
 */
public class MesPlan extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 计划编号 */
    @Excel(name = "计划编号")
    private String planCode;

    /** 计划标题 */
    @Excel(name = "计划标题")
    private String plan;

    /** 计划开始时间 */
    @Excel(name = "计划开始时间")
    private String startDate;

    /** 计划结束时间 */
    @Excel(name = "计划结束时间")
    private String endDate;

    /** 计划总计 */
    @Excel(name = "计划总计")
    private BigDecimal planSum;

    /** 计划年月 */
    @Excel(name = "计划年月")
    private String planDate;

    /**  */
    private String materialList;

    private String registrantCode;
    private String registrant;
    private String registerDate;

    private Long lineId;

    private String lineName;


    public Long getLineId() {
        return lineId;
    }

    public void setLineId(Long lineId) {
        this.lineId = lineId;
    }

    public String getLineName() {
        return lineName;
    }

    public void setLineName(String lineName) {
        this.lineName = lineName;
    }

    public String getRegistrantCode() {
        return registrantCode;
    }

    public void setRegistrantCode(String registrantCode) {
        this.registrantCode = registrantCode;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setPlanCode(String planCode)
    {
        this.planCode = planCode;
    }

    public String getPlanCode()
    {
        return planCode;
    }
    public void setPlan(String plan) 
    {
        this.plan = plan;
    }

    public String getPlan() 
    {
        return plan;
    }
    public void setStartDate(String startDate) 
    {
        this.startDate = startDate;
    }

    public String getStartDate() 
    {
        return startDate;
    }
    public void setEndDate(String endDate) 
    {
        this.endDate = endDate;
    }

    public String getEndDate() 
    {
        return endDate;
    }

    public BigDecimal getPlanSum() {
        return planSum;
    }

    public void setPlanSum(BigDecimal planSum) {
        this.planSum = planSum;
    }

    public void setPlanDate(String planDate)
    {
        this.planDate = planDate;
    }

    public String getPlanDate() 
    {
        return planDate;
    }

    public void setMaterialList(String materialList) 
    {
        this.materialList = materialList;
    }

    public String getMaterialList() 
    {
        return materialList;
    }

    public String getRegistrant() {
        return registrant;
    }

    public void setRegistrant(String registrant) {
        this.registrant = registrant;
    }

    public String getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(String registerDate) {
        this.registerDate = registerDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("planCode", getPlanCode())
            .append("plan", getPlan())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .append("planSum", getPlanSum())
            .append("planDate", getPlanDate())
            .append("materialList", getMaterialList())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
