package com.ruoyi.mes.check.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.mes.task.domain.MesTask;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 质检单对象 mes_check
 *
 * @author xgz
 * @date 2022-07-06
 */
public class MesCheck extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;
    private Long taskId;
    /** 检测时间 */
    @Excel(name = "检测时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private String checkTime;

    /** 检测人 */
    @Excel(name = "检测人")
    private String checkBy;

    /** 不良原因 */
    @Excel(name = "不良原因")
    private String badCause;

    /** 合格数量 */
    @Excel(name = "合格数量")
    private Long qualifiedNum;

    /** 不合格数量 */
    @Excel(name = "不合格数量")
    private Long unQualifiedNum;

    private String status;

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public String getCheckBy() {
        return checkBy;
    }

    public void setCheckBy(String checkBy) {
        this.checkBy = checkBy;
    }

    public String getBadCause() {
        return badCause;
    }

    public void setBadCause(String badCause) {
        this.badCause = badCause;
    }

    public Long getQualifiedNum() {
        return qualifiedNum;
    }

    public void setQualifiedNum(Long qualifiedNum) {
        this.qualifiedNum = qualifiedNum;
    }

    public Long getUnQualifiedNum() {
        return unQualifiedNum;
    }

    public void setUnQualifiedNum(Long unQualifiedNum) {
        this.unQualifiedNum = unQualifiedNum;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", id)
                .append("checkTime", checkTime)
                .append("checkBy", checkBy)
                .append("badCause", badCause)
                .append("qualifiedNum", qualifiedNum)
                .append("unQualifiedNum", unQualifiedNum)
                .append("status", status)
                .toString();
    }
}
