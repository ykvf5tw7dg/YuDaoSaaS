package com.ruoyi.mes.sensor.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 传感器对象 mes_sensor
 * 
 * @author robin
 * @date 2022-04-07
 */
public class MesSensor extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /**  */
    @Excel(name = "")
    private String groupNameCode;

    /**  */
    @Excel(name = "")
    private String groupName;

    /**  */
    @Excel(name = "")
    private String typeName;

    /**  */
    @Excel(name = "")
    private String typeNameCode;

    /** 传管器名称 */
    @Excel(name = "传管器名称")
    private String sensorName;

    /** 传管器名称 */
    private String sensorCode;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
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
    public void setTypeName(String typeName) 
    {
        this.typeName = typeName;
    }

    public String getTypeName() 
    {
        return typeName;
    }
    public void setTypeNameCode(String typeNameCode) 
    {
        this.typeNameCode = typeNameCode;
    }

    public String getTypeNameCode() 
    {
        return typeNameCode;
    }
    public void setSensorName(String sensorName) 
    {
        this.sensorName = sensorName;
    }

    public String getSensorName() 
    {
        return sensorName;
    }

    public String getSensorCode() {
        return sensorCode;
    }

    public void setSensorCode(String sensorCode) {
        this.sensorCode = sensorCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("groupNameCode", getGroupNameCode())
            .append("groupName", getGroupName())
            .append("typeName", getTypeName())
            .append("typeNameCode", getTypeNameCode())
            .append("sensorName", getSensorName())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
