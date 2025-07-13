package com.jyc.module.pelegant.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;

public class ResumeImportDTO {
    @ExcelProperty("个人信息")
    private String personalInfo;
    @ExcelProperty("工作经历")
    private String workExperience;
    @ExcelProperty("教育经历")
    private String education;
    @ExcelProperty("资质证书")
    private String certifications;
    @ExcelProperty("专业技能")
    private String skills;

    public String getPersonalInfo() {
        return personalInfo;
    }

    public void setPersonalInfo(String personalInfo) {
        this.personalInfo = personalInfo;
    }

    public String getWorkExperience() {
        return workExperience;
    }

    public void setWorkExperience(String workExperience) {
        this.workExperience = workExperience;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getCertifications() {
        return certifications;
    }

    public void setCertifications(String certifications) {
        this.certifications = certifications;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }
}
