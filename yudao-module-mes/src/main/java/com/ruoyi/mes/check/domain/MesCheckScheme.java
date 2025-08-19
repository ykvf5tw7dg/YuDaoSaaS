package com.ruoyi.mes.check.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 校验方案对象 mes_check_scheme
 * 
 * @author robin
 * @date 2022-12-09
 */
public class MesCheckScheme extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 校验方案编号 */
    @Excel(name = "校验方案编号")
    private String schemeCode;

    /** 校验方案名称 */
    @Excel(name = "校验方案名称")
    private String scheme;

    /** 检验类型编码 */
    private String groupNameCode;

    /** 检验类型名称 */
    @Excel(name = "检验类型名称")
    private String groupName;

    /** 方案开始时间 */
    @Excel(name = "方案开始时间")
    private String startDate;

    /** 方案结束时间 */
    @Excel(name = "方案结束时间")
    private String endDate;

    /** 检验项目清单 */
    private String itemList;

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
    public void setSchemeCode(String schemeCode) 
    {
        this.schemeCode = schemeCode;
    }

    public String getSchemeCode() 
    {
        return schemeCode;
    }
    public void setScheme(String scheme) 
    {
        this.scheme = scheme;
    }

    public String getScheme() 
    {
        return scheme;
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
    public void setItemList(String itemList) 
    {
        this.itemList = itemList;
    }

    public String getItemList() 
    {
        return itemList;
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
            .append("schemeCode", getSchemeCode())
            .append("scheme", getScheme())
            .append("groupNameCode", getGroupNameCode())
            .append("groupName", getGroupName())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .append("itemList", getItemList())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
