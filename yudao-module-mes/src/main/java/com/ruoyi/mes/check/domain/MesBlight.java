package com.ruoyi.mes.check.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 不良影响对象 mes_blight
 *
 * @author robin
 * @date 2022-12-08
 */
public class MesBlight extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 不良编号 */
    @Excel(name = "不良编号")
    private String blightCode;

    /** 不良名称 */
    @Excel(name = "不良名称")
    private String blight;

    /** 分组编码 */
    @Excel(name = "分组编码")
    private String groupNameCode;

    /** 分组名称 */
    @Excel(name = "分组名称")
    private String groupName;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setBlightCode(String blightCode)
    {
        this.blightCode = blightCode;
    }

    public String getBlightCode()
    {
        return blightCode;
    }
    public void setBlight(String blight)
    {
        this.blight = blight;
    }

    public String getBlight()
    {
        return blight;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("blightCode", getBlightCode())
                .append("blight", getBlight())
                .append("groupNameCode", getGroupNameCode())
                .append("groupName", getGroupName())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .append("remark", getRemark())
                .toString();
    }
}
