package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 岗位要求数据对象
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "pelegant_job_description", autoResultMap = true)
@KeySequence("pelegant_job_description_seq")
public class JobDescriptionDO extends BaseDO {

    private Long id;
    private Long companyId;
    private String jobTitle;
    private String location;
    private String summary;
    @TableField(value = "responsibilities", typeHandler = JacksonTypeHandler.class)
    private List<String> responsibilities;
    
    @TableField(value = "requirements", typeHandler = JacksonTypeHandler.class)
    private List<String> requirements;
    
    @TableField(value = "preferred_qualifications", typeHandler = JacksonTypeHandler.class)
    private List<String> preferredQualifications;
    private String compensation;
    private String employmentType;
    private String minEducation;
    private String requiredMajor;
}
