package com.jyc.module.recruit.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "recruit_resume")
public class ResumeDO extends BaseDO {
    @TableId
    private Long id;
    private String name;
    private String gender;
    private LocalDate birthDate;
    private String appliedPosition;
    private String graduateSchool;
    private LocalDate graduationDate;
    private String educationLevel;
    private String major;
    private String resumeAttachment;
    private String phone;
    private String email;
    private Long inviterId;
    private Long tenantId;
}
