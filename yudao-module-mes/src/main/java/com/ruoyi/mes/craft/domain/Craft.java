package com.ruoyi.mes.craft.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.List;

/**
 * 工艺管理对象 mes_craft
 * 
 * @author robin
 * @date 2022-03-16
 */
public class Craft extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /**  */
    @Excel(name = "工序名称")
    private String craft;

    /** 工时 */
    private Integer outsource;

    /**  */
    private String checkModelCode;
    /**  */
    private String workhour;

    /**  */
    @Excel(name = "校验模式")
    private String checkModel;

    /**  */
    @Excel(name = "作业模式")
    private String jobType;

    /**  */
    private String jobTypeCode;

    private String postCode;
    private String post;

    private String craftMaterial;

    private String craftId;

    private List<CraftMaterial> list;

    private String station;


    private String equName;

    /**  */
    private String equNameCode;


    public String getEquName() {
        return equName;
    }

    public void setEquName(String equName) {
        this.equName = equName;
    }

    public String getEquNameCode() {
        return equNameCode;
    }

    public void setEquNameCode(String equNameCode) {
        this.equNameCode = equNameCode;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setCraft(String craft) 
    {
        this.craft = craft;
    }

    public String getCraft() 
    {
        return craft;
    }
    public void setOutsource(Integer outsource) 
    {
        this.outsource = outsource;
    }

    public Integer getOutsource() 
    {
        return outsource;
    }
    public void setCheckModelCode(String checkModelCode) 
    {
        this.checkModelCode = checkModelCode;
    }

    public String getCheckModelCode() 
    {
        return checkModelCode;
    }
    public void setCheckModel(String checkModel) 
    {
        this.checkModel = checkModel;
    }

    public String getCheckModel() 
    {
        return checkModel;
    }
    public void setJobType(String jobType) 
    {
        this.jobType = jobType;
    }

    public String getJobType() 
    {
        return jobType;
    }
    public void setJobTypeCode(String jobTypeCode) 
    {
        this.jobTypeCode = jobTypeCode;
    }

    public String getJobTypeCode() 
    {
        return jobTypeCode;
    }

    public String getWorkhour() {
        return workhour;
    }

    public void setWorkhour(String workhour) {
        this.workhour = workhour;
    }

    public String getPostCode() {
        return postCode;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getCraftMaterial() {
        return craftMaterial;
    }

    public void setCraftMaterial(String craftMaterial) {
        this.craftMaterial = craftMaterial;
    }

    public List<CraftMaterial> getList() {
        return list;
    }

    public void setList(List<CraftMaterial> list) {
        this.list = list;
    }


    public String getCraftId() {
        return craftId;
    }

    public void setCraftId(String craftId) {
        this.craftId = craftId;
    }


    public String getStation() {
        return station;
    }

    public void setStation(String station) {
        this.station = station;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("craft", getCraft())
            .append("outsource", getOutsource())
            .append("checkModelCode", getCheckModelCode())
            .append("checkModel", getCheckModel())
            .append("jobType", getJobType())
            .append("jobTypeCode", getJobTypeCode())
            .append("workhour", getWorkhour())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
