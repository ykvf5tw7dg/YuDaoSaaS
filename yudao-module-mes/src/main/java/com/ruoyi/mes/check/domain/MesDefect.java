package com.ruoyi.mes.check.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 缺陷类型对象 mes_defect
 * 
 * @author robin
 * @date 2022-12-08
 */
public class MesDefect extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 缺陷编号 */
    @Excel(name = "缺陷编号")
    private String defectCode;

    /** 缺陷名称 */
    @Excel(name = "缺陷名称")
    private String defect;

    /** 分组编码 */
    @Excel(name = "分组编码")
    private String groupNameCode;

    /** 分组名称 */
    @Excel(name = "分组名称")
    private String groupName;

    /** 状态 */
    @Excel(name = "状态")
    private String status;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setDefectCode(String defectCode) 
    {
        this.defectCode = defectCode;
    }

    public String getDefectCode() 
    {
        return defectCode;
    }
    public void setDefect(String defect) 
    {
        this.defect = defect;
    }

    public String getDefect() 
    {
        return defect;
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
            .append("defectCode", getDefectCode())
            .append("defect", getDefect())
            .append("groupNameCode", getGroupNameCode())
            .append("groupName", getGroupName())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
