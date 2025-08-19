package com.ruoyi.mes.check.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 检验仪器对象 mes_check_instrument
 * 
 * @author robin
 * @date 2022-12-09
 */
public class MesCheckInstrument extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 检验仪器编号 */
    @Excel(name = "检验仪器编号")
    private String instrumentCode;

    /** 检验仪器名称 */
    @Excel(name = "检验仪器名称")
    private String instrument;

    /** 分组编码 */
    private String groupNameCode;

    /** 分组名称 */
    @Excel(name = "分组名称")
    private String groupName;

    /** 购入日期 */
    @Excel(name = "购入日期")
    private String buyDate;

    /** 使用日期 */
    @Excel(name = "使用日期")
    private String useDate;

    /** 检准日期 */
    @Excel(name = "检准日期")
    private String checkDate;

    /** 状态 */
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setInstrumentCode(String instrumentCode) 
    {
        this.instrumentCode = instrumentCode;
    }

    public String getInstrumentCode() 
    {
        return instrumentCode;
    }
    public void setInstrument(String instrument) 
    {
        this.instrument = instrument;
    }

    public String getInstrument() 
    {
        return instrument;
    }
    public void setGroupNameCode(String groupNameCode) 
    {
        this.groupNameCode = groupNameCode;
    }

    public String getGroupNameCode() 
    {
        return groupNameCode;
    }
    public void setGroupName(String groupName) 
    {
        this.groupName = groupName;
    }

    public String getGroupName() 
    {
        return groupName;
    }
    public void setBuyDate(String buyDate) 
    {
        this.buyDate = buyDate;
    }

    public String getBuyDate() 
    {
        return buyDate;
    }
    public void setUseDate(String useDate) 
    {
        this.useDate = useDate;
    }

    public String getUseDate() 
    {
        return useDate;
    }
    public void setCheckDate(String checkDate) 
    {
        this.checkDate = checkDate;
    }

    public String getCheckDate() 
    {
        return checkDate;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("instrumentCode", getInstrumentCode())
            .append("instrument", getInstrument())
            .append("groupNameCode", getGroupNameCode())
            .append("groupName", getGroupName())
            .append("buyDate", getBuyDate())
            .append("useDate", getUseDate())
            .append("checkDate", getCheckDate())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
