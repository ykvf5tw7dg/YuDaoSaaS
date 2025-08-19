package com.ruoyi.mes.check.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 抽样方案对象 mes_check_sample
 * 
 * @author robin
 * @date 2022-12-09
 */
public class MesCheckSample extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 抽样编号 */
    @Excel(name = "抽样编号")
    private String sampleCode;

    /** 抽样名称 */
    @Excel(name = "抽样名称")
    private String sample;

    /** 抽样类型编码 */
    private String groupNameCode;

    /** 抽样类型名称 */
    @Excel(name = "抽样类型名称")
    private String groupName;

    /** 抽样信息 */
    private String sampleList;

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
    public void setSampleCode(String sampleCode) 
    {
        this.sampleCode = sampleCode;
    }

    public String getSampleCode() 
    {
        return sampleCode;
    }
    public void setSample(String sample) 
    {
        this.sample = sample;
    }

    public String getSample() 
    {
        return sample;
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
    public void setSampleList(String sampleList) 
    {
        this.sampleList = sampleList;
    }

    public String getSampleList() 
    {
        return sampleList;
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
            .append("sampleCode", getSampleCode())
            .append("sample", getSample())
            .append("groupNameCode", getGroupNameCode())
            .append("groupName", getGroupName())
            .append("sampleList", getSampleList())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
