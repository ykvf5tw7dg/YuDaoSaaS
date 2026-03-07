package com.jyc.module.labor.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = false)
@TableName("labor_salary")
public class SalaryDO {

    @TableId(type = IdType.AUTO)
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
    private String creator;
    private LocalDate createTime;
    private String updater;
    private LocalDate updateTime;
    private Boolean deleted;
    private Long tenantId;
}
