package com.jyc.module.pelegant.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("pelegant_resume_experience")
public class ResumeExperienceDO {
    private Long id;
    private Long resumeId;
    private String company;
    private String position;
    private String startDate;
    private String endDate;
    private String description;
}
