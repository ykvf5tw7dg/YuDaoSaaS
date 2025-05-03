package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;

import java.util.List;

@Data
@TableName(value = "pelegant_job_seeker", autoResultMap = true)
public class JobSeekerDO extends BaseDO {
    @TableId
    private Long userId;
    private Long resumeId;

    @TableField(value="saved_jobs", typeHandler = JacksonTypeHandler.class)
    private List<Long> savedJobs;
    @TableField(value="applied_jobs", typeHandler = JacksonTypeHandler.class)
    private List<Long> appliedJobs;
}
