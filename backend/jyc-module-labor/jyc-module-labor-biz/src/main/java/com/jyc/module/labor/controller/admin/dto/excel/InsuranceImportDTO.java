package com.jyc.module.labor.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;

import java.math.BigDecimal;
import java.time.LocalDate;

public class InsuranceImportDTO {

    @ExcelProperty("ID")
    private Long id;

    @ExcelProperty("员工ID")
    private Long employeeId;

    @ExcelProperty("用工单位")
    private String company;

    @ExcelProperty("姓名")
    private String name;

    @ExcelProperty("身份证号")
    private String idNumber;

    @ExcelProperty("入职日期")
    private LocalDate entryDate;

    // 社保基数
    @ExcelProperty("社保基数*养老")
    private BigDecimal pensionBase;

    @ExcelProperty("社保基数*其他")
    private BigDecimal otherInsuranceBase;

    @ExcelProperty("公积金基数")
    private BigDecimal housingFundBase;

    @ExcelProperty("住房公积金")
    private BigDecimal housingFund;

    // 社保扣款
    @ExcelProperty("养老保险")
    private BigDecimal pensionInsurance;

    @ExcelProperty("医疗保险")
    private BigDecimal medicalInsurance;

    @ExcelProperty("失业保险")
    private BigDecimal unemploymentInsurance;

    @ExcelProperty("社保和公积金代扣小计")
    private BigDecimal totalInsuranceDeduction;

    // 税金
    @ExcelProperty("当月应缴税金")
    private BigDecimal currentMonthTax;

    // 单位缴纳部分
    @ExcelProperty("养老保险(单位)")
    private BigDecimal companyPension;

    @ExcelProperty("地补养老保险")
    private BigDecimal localPensionSupplement;

    @ExcelProperty("医疗保险(单位)")
    private BigDecimal companyMedical;

    @ExcelProperty("失业保险(单位)")
    private BigDecimal companyUnemployment;

    @ExcelProperty("工伤保险")
    private BigDecimal workInjuryInsurance;

    @ExcelProperty("生育保险")
    private BigDecimal maternityInsurance;

    @ExcelProperty("住房公积金(单位)")
    private BigDecimal companyHousingFund;

    @ExcelProperty("社保和公积金小计")
    private BigDecimal totalCompanyContribution;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = idNumber;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public BigDecimal getPensionBase() {
        return pensionBase;
    }

    public void setPensionBase(BigDecimal pensionBase) {
        this.pensionBase = pensionBase;
    }

    public BigDecimal getOtherInsuranceBase() {
        return otherInsuranceBase;
    }

    public void setOtherInsuranceBase(BigDecimal otherInsuranceBase) {
        this.otherInsuranceBase = otherInsuranceBase;
    }

    public BigDecimal getHousingFundBase() {
        return housingFundBase;
    }

    public void setHousingFundBase(BigDecimal housingFundBase) {
        this.housingFundBase = housingFundBase;
    }

    public BigDecimal getHousingFund() {
        return housingFund;
    }

    public void setHousingFund(BigDecimal housingFund) {
        this.housingFund = housingFund;
    }

    public BigDecimal getPensionInsurance() {
        return pensionInsurance;
    }

    public void setPensionInsurance(BigDecimal pensionInsurance) {
        this.pensionInsurance = pensionInsurance;
    }

    public BigDecimal getMedicalInsurance() {
        return medicalInsurance;
    }

    public void setMedicalInsurance(BigDecimal medicalInsurance) {
        this.medicalInsurance = medicalInsurance;
    }

    public BigDecimal getUnemploymentInsurance() {
        return unemploymentInsurance;
    }

    public void setUnemploymentInsurance(BigDecimal unemploymentInsurance) {
        this.unemploymentInsurance = unemploymentInsurance;
    }

    public BigDecimal getTotalInsuranceDeduction() {
        return totalInsuranceDeduction;
    }

    public void setTotalInsuranceDeduction(BigDecimal totalInsuranceDeduction) {
        this.totalInsuranceDeduction = totalInsuranceDeduction;
    }

    public BigDecimal getCurrentMonthTax() {
        return currentMonthTax;
    }

    public void setCurrentMonthTax(BigDecimal currentMonthTax) {
        this.currentMonthTax = currentMonthTax;
    }

    public BigDecimal getCompanyPension() {
        return companyPension;
    }

    public void setCompanyPension(BigDecimal companyPension) {
        this.companyPension = companyPension;
    }

    public BigDecimal getLocalPensionSupplement() {
        return localPensionSupplement;
    }

    public void setLocalPensionSupplement(BigDecimal localPensionSupplement) {
        this.localPensionSupplement = localPensionSupplement;
    }

    public BigDecimal getCompanyMedical() {
        return companyMedical;
    }

    public void setCompanyMedical(BigDecimal companyMedical) {
        this.companyMedical = companyMedical;
    }

    public BigDecimal getCompanyUnemployment() {
        return companyUnemployment;
    }

    public void setCompanyUnemployment(BigDecimal companyUnemployment) {
        this.companyUnemployment = companyUnemployment;
    }

    public BigDecimal getWorkInjuryInsurance() {
        return workInjuryInsurance;
    }

    public void setWorkInjuryInsurance(BigDecimal workInjuryInsurance) {
        this.workInjuryInsurance = workInjuryInsurance;
    }

    public BigDecimal getMaternityInsurance() {
        return maternityInsurance;
    }

    public void setMaternityInsurance(BigDecimal maternityInsurance) {
        this.maternityInsurance = maternityInsurance;
    }

    public BigDecimal getCompanyHousingFund() {
        return companyHousingFund;
    }

    public void setCompanyHousingFund(BigDecimal companyHousingFund) {
        this.companyHousingFund = companyHousingFund;
    }

    public BigDecimal getTotalCompanyContribution() {
        return totalCompanyContribution;
    }

    public void setTotalCompanyContribution(BigDecimal totalCompanyContribution) {
        this.totalCompanyContribution = totalCompanyContribution;
    }
}
