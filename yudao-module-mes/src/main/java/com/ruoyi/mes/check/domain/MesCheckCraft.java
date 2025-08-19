package com.ruoyi.mes.check.domain;

import com.ruoyi.mes.task.domain.MesTask;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 工序巡检对象 mes_check_craft
 * 
 * @author robin
 * @date 2022-12-23
 */
public class MesCheckCraft extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 校验单编号 */
    @Excel(name = "校验单编号")
    private String checkCode;

    /** 检验类型编码 */
    private String checkTypeCode;

    /** 检验类型名称 */
    @Excel(name = "检验类型名称")
    private String checkType;

    /** 检验方案编号 */
    @Excel(name = "检验方案编号")
    private String schemeCode;

    /** 检验方案 */
    @Excel(name = "检验方案")
    private String scheme;

    /**  */
    private String taskCode;
    /**  */
    private String checkList;

    /** 检验项目清单 */
    private String itemList;

    /** 状态 */
    @Excel(name = "状态")
    private String status;
    /** 状态 */
    private MesTask mesTask;

    public MesTask getMesTask() {
        return mesTask;
    }

    public void setMesTask(MesTask mesTask) {
        this.mesTask = mesTask;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCheckCode(String checkCode) 
    {
        this.checkCode = checkCode;
    }

    public String getCheckCode() 
    {
        return checkCode;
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
    public void setCheckList(String checkList) 
    {
        this.checkList = checkList;
    }

    public String getCheckList() 
    {
        return checkList;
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

    public String getTaskCode() {
        return taskCode;
    }

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("checkCode", getCheckCode())
            .append("checkTypeCode", getCheckTypeCode())
            .append("checkType", getCheckType())
            .append("schemeCode", getSchemeCode())
            .append("scheme", getScheme())
            .append("checkList", getCheckList())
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
