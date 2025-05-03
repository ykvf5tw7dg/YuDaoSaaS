package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("pelegant_resume")
public class ResumeDO extends BaseDO {

    private Long id;
    private Long userId;
    private String name;
    private Integer gender;
    private String birthday;
    private String phone;
    private String email;
    private String education;
    private Integer workYears;
    private String currentSalary;
    private String expectedSalary;
    private String skills;
    private String selfEvaluation;

    @TableField(exist = false)
    private List<ResumeEducationDO> educations;

    @TableField(exist = false)
    private List<ResumeExperienceDO> experiences;
}
