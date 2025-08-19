package com.ruoyi.mes.equlog.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 采集任务日志对象 mes_collect_task_log
 * 
 * @author robin
 * @date 2023-04-27
 */
public class MesCollectTaskLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 设备编号 */
    @Excel(name = "设备编号")
    private String macNo;

    /** 生产日期 */
    @Excel(name = "生产日期")
    private String planDate;

    /** 文件名称 */
    @Excel(name = "文件名称")
    private String fileName;

    /** 排版方案 */
    @Excel(name = "排版方案")
    private String drawingName;

    /** 教程方案 */
    @Excel(name = "教程方案")
    private String techName;

    /** 单片计划用时秒 */
    @Excel(name = "单片计划用时秒")
    private String planUseTime;

    /** 计划生产数量 */
    @Excel(name = "计划生产数量")
    private String planCount;

    /** 开始生产时生产总数量 */
    @Excel(name = "开始生产时生产总数量")
    private String beginWorkCount;

    /** 当前任务总打孔数量 */
    @Excel(name = "当前任务总打孔数量")
    private String totalPierceCount;

    /** 开始生产时总的打孔数量 */
    @Excel(name = "开始生产时总的打孔数量")
    private String beginTotalPierceCount;

    /** 开始生产时总的切割长度 */
    @Excel(name = "开始生产时总的切割长度")
    private String beginTotalCutLength;

    /** 当前任务切割长度 */
    @Excel(name = "当前任务切割长度")
    private String totalCutLength;

    /** 开始生产时总的切割时长秒 */
    @Excel(name = "开始生产时总的切割时长秒")
    private String beginTotalPierceSecs;

    /** 当前任务切割时长秒 */
    @Excel(name = "当前任务切割时长秒")
    private String totalPierceSecs;

    /** 当前任务生产总数量 */
    @Excel(name = "当前任务生产总数量")
    private String workCount;

    /** 刷新时间 */
    @Excel(name = "刷新时间")
    private String flushTime;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setMacNo(String macNo) 
    {
        this.macNo = macNo;
    }

    public String getMacNo() 
    {
        return macNo;
    }
    public void setPlanDate(String planDate) 
    {
        this.planDate = planDate;
    }

    public String getPlanDate() 
    {
        return planDate;
    }
    public void setFileName(String fileName) 
    {
        this.fileName = fileName;
    }

    public String getFileName() 
    {
        return fileName;
    }
    public void setDrawingName(String drawingName) 
    {
        this.drawingName = drawingName;
    }

    public String getDrawingName() 
    {
        return drawingName;
    }
    public void setTechName(String techName) 
    {
        this.techName = techName;
    }

    public String getTechName() 
    {
        return techName;
    }
    public void setPlanUseTime(String planUseTime) 
    {
        this.planUseTime = planUseTime;
    }

    public String getPlanUseTime() 
    {
        return planUseTime;
    }
    public void setPlanCount(String planCount) 
    {
        this.planCount = planCount;
    }

    public String getPlanCount() 
    {
        return planCount;
    }
    public void setBeginWorkCount(String beginWorkCount) 
    {
        this.beginWorkCount = beginWorkCount;
    }

    public String getBeginWorkCount() 
    {
        return beginWorkCount;
    }
    public void setTotalPierceCount(String totalPierceCount) 
    {
        this.totalPierceCount = totalPierceCount;
    }

    public String getTotalPierceCount() 
    {
        return totalPierceCount;
    }
    public void setBeginTotalPierceCount(String beginTotalPierceCount) 
    {
        this.beginTotalPierceCount = beginTotalPierceCount;
    }

    public String getBeginTotalPierceCount() 
    {
        return beginTotalPierceCount;
    }
    public void setBeginTotalCutLength(String beginTotalCutLength) 
    {
        this.beginTotalCutLength = beginTotalCutLength;
    }

    public String getBeginTotalCutLength() 
    {
        return beginTotalCutLength;
    }
    public void setTotalCutLength(String totalCutLength) 
    {
        this.totalCutLength = totalCutLength;
    }

    public String getTotalCutLength() 
    {
        return totalCutLength;
    }
    public void setBeginTotalPierceSecs(String beginTotalPierceSecs) 
    {
        this.beginTotalPierceSecs = beginTotalPierceSecs;
    }

    public String getBeginTotalPierceSecs() 
    {
        return beginTotalPierceSecs;
    }
    public void setTotalPierceSecs(String totalPierceSecs) 
    {
        this.totalPierceSecs = totalPierceSecs;
    }

    public String getTotalPierceSecs() 
    {
        return totalPierceSecs;
    }
    public void setWorkCount(String workCount) 
    {
        this.workCount = workCount;
    }

    public String getWorkCount() 
    {
        return workCount;
    }
    public void setFlushTime(String flushTime) 
    {
        this.flushTime = flushTime;
    }

    public String getFlushTime() 
    {
        return flushTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("macNo", getMacNo())
            .append("planDate", getPlanDate())
            .append("fileName", getFileName())
            .append("drawingName", getDrawingName())
            .append("techName", getTechName())
            .append("planUseTime", getPlanUseTime())
            .append("planCount", getPlanCount())
            .append("beginWorkCount", getBeginWorkCount())
            .append("totalPierceCount", getTotalPierceCount())
            .append("beginTotalPierceCount", getBeginTotalPierceCount())
            .append("beginTotalCutLength", getBeginTotalCutLength())
            .append("totalCutLength", getTotalCutLength())
            .append("beginTotalPierceSecs", getBeginTotalPierceSecs())
            .append("totalPierceSecs", getTotalPierceSecs())
            .append("workCount", getWorkCount())
            .append("flushTime", getFlushTime())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
