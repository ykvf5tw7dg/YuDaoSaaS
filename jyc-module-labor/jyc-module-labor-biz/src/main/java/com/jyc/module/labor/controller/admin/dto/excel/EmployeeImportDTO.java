package com.jyc.module.labor.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;

public class EmployeeImportDTO {
    @ExcelProperty("员工编号")
    private String employeeId;

    @ExcelProperty("员工姓名")
    private String username;

    @ExcelProperty("派遣单位")
    private String dispatchCompany;

    @ExcelProperty("用工单位")
    private String clientCompany;

    @ExcelProperty("派遣岗位")
    private String dispatchPosition;

    @ExcelProperty("身份证号码")
    private String idNumber;

    @ExcelProperty("入职时间")
    private String hireDate;

    @ExcelProperty("派遣期限(月)")
    private String dispatchMonths;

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

    @ExcelProperty("联系电话")
    private String mobile;

    @ExcelProperty("紧急联系人")
    private String emergencyContact;

    @ExcelProperty("银行卡号")
    private String bankCardNumber;

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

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

    public String getDispatchMonths() {
        return dispatchMonths;
    }

    public void setDispatchMonths(String dispatchMonths) {
        this.dispatchMonths = dispatchMonths;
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

    public String getHireDate() {
        return hireDate;
    }

    public void setHireDate(String hireDate) {
        this.hireDate = hireDate;
    }

}
