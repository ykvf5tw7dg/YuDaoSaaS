package com.jyc.module.labor.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public class SalaryImportDTO {

    @ExcelProperty("")
    private Long id;
    
    private Long employeeId;
    
    private String company;
    private String position;
    private String name;
    private String idNumber;
    private LocalDate entryDate;

    // 薪资信息
    private BigDecimal monthlySalary;
    private BigDecimal overtimePay;
    private BigDecimal allowance;
    private BigDecimal otherSubsidies;
    private BigDecimal deductions;
    private BigDecimal grossSalary;

    // 社保信息
    private BigDecimal pensionBase;
    private BigDecimal otherInsuranceBase;
    private BigDecimal housingFundBase;
    private BigDecimal housingFund;
    private BigDecimal pensionInsurance;
    private BigDecimal medicalInsurance;
    private BigDecimal unemploymentInsurance;
    private BigDecimal totalInsuranceDeduction;

    // 税务信息
    private BigDecimal pretaxSalary;
    private BigDecimal accumulatedSalary;
    private BigDecimal taxDeductions;
    private BigDecimal taxThreshold;
    private BigDecimal taxableSalary;
    private BigDecimal totalTax;
    private BigDecimal paidTax;
    private BigDecimal currentMonthTax;
    private BigDecimal postTaxAdjustment;
    private BigDecimal netSalary;

    // 单位缴纳部分
    private BigDecimal pensionInsurance2;
    private BigDecimal localPensionSupplement;
    private BigDecimal medicalInsurance2;
    private BigDecimal unemploymentInsurance2;
    private BigDecimal workInjuryInsurance;
    private BigDecimal maternityInsurance;
    private BigDecimal housingFund2;
    private BigDecimal totalInsurance;
    private BigDecimal totalLaborCost;

    // 银行信息
    private String bankCardNumber;
    private String bankName;

    // 其他费用
    private BigDecimal operationFee;
    private BigDecimal vatAndSurcharge;

    private String remarks;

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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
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

    public BigDecimal getMonthlySalary() {
        return monthlySalary;
    }

    public void setMonthlySalary(BigDecimal monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    public BigDecimal getOvertimePay() {
        return overtimePay;
    }

    public void setOvertimePay(BigDecimal overtimePay) {
        this.overtimePay = overtimePay;
    }

    public BigDecimal getAllowance() {
        return allowance;
    }

    public void setAllowance(BigDecimal allowance) {
        this.allowance = allowance;
    }

    public BigDecimal getOtherSubsidies() {
        return otherSubsidies;
    }

    public void setOtherSubsidies(BigDecimal otherSubsidies) {
        this.otherSubsidies = otherSubsidies;
    }

    public BigDecimal getDeductions() {
        return deductions;
    }

    public void setDeductions(BigDecimal deductions) {
        this.deductions = deductions;
    }

    public BigDecimal getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(BigDecimal grossSalary) {
        this.grossSalary = grossSalary;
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

    public BigDecimal getPretaxSalary() {
        return pretaxSalary;
    }

    public void setPretaxSalary(BigDecimal pretaxSalary) {
        this.pretaxSalary = pretaxSalary;
    }

    public BigDecimal getAccumulatedSalary() {
        return accumulatedSalary;
    }

    public void setAccumulatedSalary(BigDecimal accumulatedSalary) {
        this.accumulatedSalary = accumulatedSalary;
    }

    public BigDecimal getTaxDeductions() {
        return taxDeductions;
    }

    public void setTaxDeductions(BigDecimal taxDeductions) {
        this.taxDeductions = taxDeductions;
    }

    public BigDecimal getTaxThreshold() {
        return taxThreshold;
    }

    public void setTaxThreshold(BigDecimal taxThreshold) {
        this.taxThreshold = taxThreshold;
    }

    public BigDecimal getTaxableSalary() {
        return taxableSalary;
    }

    public void setTaxableSalary(BigDecimal taxableSalary) {
        this.taxableSalary = taxableSalary;
    }

    public BigDecimal getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(BigDecimal totalTax) {
        this.totalTax = totalTax;
    }

    public BigDecimal getPaidTax() {
        return paidTax;
    }

    public void setPaidTax(BigDecimal paidTax) {
        this.paidTax = paidTax;
    }

    public BigDecimal getCurrentMonthTax() {
        return currentMonthTax;
    }

    public void setCurrentMonthTax(BigDecimal currentMonthTax) {
        this.currentMonthTax = currentMonthTax;
    }

    public BigDecimal getPostTaxAdjustment() {
        return postTaxAdjustment;
    }

    public void setPostTaxAdjustment(BigDecimal postTaxAdjustment) {
        this.postTaxAdjustment = postTaxAdjustment;
    }

    public BigDecimal getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(BigDecimal netSalary) {
        this.netSalary = netSalary;
    }

    public BigDecimal getPensionInsurance2() {
        return pensionInsurance2;
    }

    public void setPensionInsurance2(BigDecimal pensionInsurance2) {
        this.pensionInsurance2 = pensionInsurance2;
    }

    public BigDecimal getLocalPensionSupplement() {
        return localPensionSupplement;
    }

    public void setLocalPensionSupplement(BigDecimal localPensionSupplement) {
        this.localPensionSupplement = localPensionSupplement;
    }

    public BigDecimal getMedicalInsurance2() {
        return medicalInsurance2;
    }

    public void setMedicalInsurance2(BigDecimal medicalInsurance2) {
        this.medicalInsurance2 = medicalInsurance2;
    }

    public BigDecimal getUnemploymentInsurance2() {
        return unemploymentInsurance2;
    }

    public void setUnemploymentInsurance2(BigDecimal unemploymentInsurance2) {
        this.unemploymentInsurance2 = unemploymentInsurance2;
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

    public BigDecimal getHousingFund2() {
        return housingFund2;
    }

    public void setHousingFund2(BigDecimal housingFund2) {
        this.housingFund2 = housingFund2;
    }

    public BigDecimal getTotalInsurance() {
        return totalInsurance;
    }

    public void setTotalInsurance(BigDecimal totalInsurance) {
        this.totalInsurance = totalInsurance;
    }

    public BigDecimal getTotalLaborCost() {
        return totalLaborCost;
    }

    public void setTotalLaborCost(BigDecimal totalLaborCost) {
        this.totalLaborCost = totalLaborCost;
    }

    public String getBankCardNumber() {
        return bankCardNumber;
    }

    public void setBankCardNumber(String bankCardNumber) {
        this.bankCardNumber = bankCardNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public BigDecimal getOperationFee() {
        return operationFee;
    }

    public void setOperationFee(BigDecimal operationFee) {
        this.operationFee = operationFee;
    }

    public BigDecimal getVatAndSurcharge() {
        return vatAndSurcharge;
    }

    public void setVatAndSurcharge(BigDecimal vatAndSurcharge) {
        this.vatAndSurcharge = vatAndSurcharge;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
