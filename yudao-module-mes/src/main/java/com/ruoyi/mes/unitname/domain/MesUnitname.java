package com.ruoyi.mes.unitname.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 计量单位对象 mes_unitname
 *
 * @author ruoyi
 * @date 2022-03-15
 */
public class MesUnitname extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /**  */
    @Excel(name = "计量单位名称")
    private String unitName;

    /** 转换率 */
    @Excel(name = "转换率")
    private Integer convertion;

    /** 基本计量单位 */
    private String baseUnit;

    /**  */
    @Excel(name = "分组")
    private String groupName;

    /**  */
    private String groupNameCode;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setUnitName(String unitName)
    {
        this.unitName = unitName;
    }

    public String getUnitName()
    {
        return unitName;
    }
    public void setConvertion(Integer convertion)
    {
        this.convertion = convertion;
    }

    public Integer getConvertion()
    {
        return convertion;
    }
    public void setBaseUnit(String baseUnit)
    {
        this.baseUnit = baseUnit;
    }

    public String getBaseUnit()
    {
        return baseUnit;
    }
    public void setGroupName(String groupName)
    {
        this.groupName = groupName;
    }

    public String getGroupName()
    {
        return groupName;
    }
    public void setGroupNameCode(String groupNameCode)
    {
        this.groupNameCode = groupNameCode;
    }

    public String getGroupNameCode()
    {
        return groupNameCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("unitName", getUnitName())
            .append("convertion", getConvertion())
            .append("baseUnit", getBaseUnit())
            .append("groupName", getGroupName())
            .append("groupNameCode", getGroupNameCode())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
