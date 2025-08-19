package com.ruoyi.mes.check.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 检验方法对象 mes_check_method
 * 
 * @author robin
 * @date 2022-12-09
 */
public class MesCheckMethod extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 检验方法编号 */
    @Excel(name = "检验方法编号")
    private String methodCode;

    /** 检验方法名称 */
    @Excel(name = "检验方法名称")
    private String method;

    /** 分组编码 */
    private String groupNameCode;

    /** 分组名称 */
    @Excel(name = "分组名称")
    private String groupName;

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
    public void setMethodCode(String methodCode) 
    {
        this.methodCode = methodCode;
    }

    public String getMethodCode() 
    {
        return methodCode;
    }
    public void setMethod(String method) 
    {
        this.method = method;
    }

    public String getMethod() 
    {
        return method;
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
            .append("methodCode", getMethodCode())
            .append("method", getMethod())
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
