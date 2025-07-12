package com.jyc.module.labor.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

public class EmployeeImportDTO {
    @ExcelProperty("员工姓名")
    private String username;

    @ExcelProperty("身份证号码")
    private String idNumber;

    @ExcelProperty("联系电话")
    private String mobile;

    @ExcelProperty("派遣单位")
    private String dispatchCompany;

    @ExcelProperty("用工单位")
    private String clientCompany;

    @ExcelProperty("派遣岗位")
    private String dispatchPosition;

    @ExcelProperty("派遣期限(yyyy-MM-dd)")
    private String dispatchDate;

    @ExcelProperty("试用期(月)")
    private Integer probationMonths;

    @ExcelProperty("学历")
    private String educationBackground;

    @ExcelProperty("专业")
    private String major;

    @ExcelProperty("毕业年限")
    private String yearOfGraduation;

    @ExcelProperty("前任雇主")
    private String previousEmployer;

    @ExcelProperty("紧急联系人")
    private String emergencyContact;

    @ExcelProperty("银行卡号")
    private String bankCardNumber;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getDispatchCompany() {
        return dispatchCompany;
    }

    public void setDispatchCompany(String dispatchCompany) {
        this.dispatchCompany = dispatchCompany;
    }

    public String getClientCompany() {
        return clientCompany;
    }

    public void setClientCompany(String clientCompany) {
        this.clientCompany = clientCompany;
    }

    public String getDispatchPosition() {
        return dispatchPosition;
    }

    public void setDispatchPosition(String dispatchPosition) {
        this.dispatchPosition = dispatchPosition;
    }

    public String getDispatchDate() {
        return dispatchDate;
    }

    public void setDispatchDate(String dispatchDate) {
        this.dispatchDate = dispatchDate;
    }

    public Integer getProbationMonths() {
        return probationMonths;
    }

    public void setProbationMonths(Integer probationMonths) {
        this.probationMonths = probationMonths;
    }

    public String getEducationBackground() {
        return educationBackground;
    }

    public void setEducationBackground(String educationBackground) {
        this.educationBackground = educationBackground;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getYearOfGraduation() {
        return yearOfGraduation;
    }

    public void setYearOfGraduation(String yearOfGraduation) {
        this.yearOfGraduation = yearOfGraduation;
    }

    public String getPreviousEmployer() {
        return previousEmployer;
    }

    public void setPreviousEmployer(String previousEmployer) {
        this.previousEmployer = previousEmployer;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getBankCardNumber() {
        return bankCardNumber;
    }

    public void setBankCardNumber(String bankCardNumber) {
        this.bankCardNumber = bankCardNumber;
    }
}
