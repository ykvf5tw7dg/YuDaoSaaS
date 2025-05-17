package com.jyc.module.pelegant.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import com.jyc.module.pelegant.dal.typehandler.ResumeEducationArrayTypeHandler;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName(value = "pelegant_resume", autoResultMap = true)
public class ResumeDO extends BaseDO {
    @TableId
    private Long id;
    private Long jobSeekerId;
    @TableField(value = "personal_info", typeHandler = JacksonTypeHandler.class)
    private PersonalInfo personalInfo;
    @TableField(value = "work_experience", typeHandler = JacksonTypeHandler.class)
    private List<WorkExperience> workExperience;
    @TableField(value = "education", typeHandler = ResumeEducationArrayTypeHandler.class)
    private Education[] education;
    @TableField(value = "certifications", typeHandler = JacksonTypeHandler.class)
    private List<Certification> certifications;
    @TableField(value = "skills", typeHandler = JacksonTypeHandler.class)
    private List<String> skills;
    private String filePath;

    @Data
    public static class PersonalInfo {
        private String name;
        private String gender;
        private int age;
        private Contact contact;
        private String workExperience;
        private JobIntention jobIntention;
        private String personalStrengths;
    }

    @Data
    public static class Contact {
        private String phone;
        private String email;
    }

    @Data
    public static class JobIntention {
        private String position;
        private String expectedSalary;
        private String location;
    }

    @Data
    public static class WorkExperience {
        private String company;
        private String position;
        private String duration;
        private List<String> responsibilities;
    }

    @Data
    public static class Education {
        private String institution;
        private String degree;
        private String major;
        private String duration;
    }

    @Data
    public static class Certification {
        private String name;
    }
}
