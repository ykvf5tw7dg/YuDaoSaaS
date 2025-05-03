package com.jyc.module.pelegant.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("pelegant_resume_education")
public class ResumeEducationDO {
    private Long id;
    private Long resumeId;
    private String school;
    private String major;
    private String degree;
    private String startDate;
    private String endDate;
    private String description;
}
