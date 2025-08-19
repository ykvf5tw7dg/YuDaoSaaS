package com.ruoyi.mes.check.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 检验项目对象 mes_check_item
 * 
 * @author robin
 * @date 2022-12-09
 */
public class MesCheckItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 检验项目编号 */
    @Excel(name = "检验项目编号")
    private String itemCode;

    /** 检验项目名称 */
    @Excel(name = "检验项目名称")
    private String item;

    /** 项目类别编号 */
    private String groupNameCode;

    /** 项目类别名称 */
    @Excel(name = "项目类别名称")
    private String groupName;

    /** 检验方式编号 */
    private String checkTypeCode;

    /** 检验方式名称 */
    @Excel(name = "检验方式名称")
    private String checkType;

    /** 状态 */
    private String status;

    /** 抽样编号 */
    private String sampleCode;

    /** 检验方式名称 */
    @Excel(name = "检验方式名称")
    private String method;

    /** 抽样名称 */
    @Excel(name = "抽样名称")
    private String sample;

    /** 检验标准编号 */
    private String standardCode;

    /** 检验标准名称 */
    @Excel(name = "检验标准名称")
    private String standard;

    /** 检验仪器编号 */
    private String instrumentCode;

    /** 检验仪器名称 */
    @Excel(name = "检验仪器名称")
    private String instrument;

    /** 检验方式编号 */
    private String methodCode;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setItemCode(String itemCode) 
    {
        this.itemCode = itemCode;
    }

    public String getItemCode() 
    {
        return itemCode;
    }
    public void setItem(String item) 
    {
        this.item = item;
    }

    public String getItem() 
    {
        return item;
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
    public void setCheckTypeCode(String checkTypeCode) 
    {
        this.checkTypeCode = checkTypeCode;
    }

    public String getCheckTypeCode() 
    {
        return checkTypeCode;
    }
    public void setCheckType(String checkType)
    {
        this.checkType = checkType;
    }

    public String getCheckType()
    {
        return checkType;
    }
    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }
    public void setSampleCode(String sampleCode) 
    {
        this.sampleCode = sampleCode;
    }

    public String getSampleCode() 
    {
        return sampleCode;
    }
    public void setMethod(String method) 
    {
        this.method = method;
    }

    public String getMethod() 
    {
        return method;
    }
    public void setSample(String sample) 
    {
        this.sample = sample;
    }

    public String getSample() 
    {
        return sample;
    }
    public void setStandardCode(String standardCode) 
    {
        this.standardCode = standardCode;
    }

    public String getStandardCode() 
    {
        return standardCode;
    }
    public void setStandard(String standard) 
    {
        this.standard = standard;
    }

    public String getStandard() 
    {
        return standard;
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
    public void setMethodCode(String methodCode) 
    {
        this.methodCode = methodCode;
    }

    public String getMethodCode() 
    {
        return methodCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("itemCode", getItemCode())
            .append("item", getItem())
            .append("groupNameCode", getGroupNameCode())
            .append("groupName", getGroupName())
            .append("checkTypeCode", getCheckTypeCode())
            .append("checkType", getCheckType())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .append("sampleCode", getSampleCode())
            .append("method", getMethod())
            .append("sample", getSample())
            .append("standardCode", getStandardCode())
            .append("standard", getStandard())
            .append("instrumentCode", getInstrumentCode())
            .append("instrument", getInstrument())
            .append("methodCode", getMethodCode())
            .toString();
    }
}
