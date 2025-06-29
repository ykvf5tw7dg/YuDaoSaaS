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
@TableName("labor_insurance")
public class InsuranceDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long employeeId;
    private String company;
    private String name;
    private String idNumber;
    private LocalDate entryDate;

    // 社保基数
    private BigDecimal pensionBase;
    private BigDecimal otherInsuranceBase;
    private BigDecimal housingFundBase;
    private BigDecimal housingFund;

    // 社保扣款
    private BigDecimal pensionInsurance;
    private BigDecimal medicalInsurance;
    private BigDecimal unemploymentInsurance;
    private BigDecimal totalInsuranceDeduction;

    // 税金
    private BigDecimal currentMonthTax;

    // 单位缴纳部分
    private BigDecimal companyPension;
    private BigDecimal localPensionSupplement;
    private BigDecimal companyMedical;
    private BigDecimal companyUnemployment;
    private BigDecimal workInjuryInsurance;
    private BigDecimal maternityInsurance;
    private BigDecimal companyHousingFund;
    private BigDecimal totalCompanyContribution;

    private String creator;
    private LocalDate createTime;
    private String updater;
    private LocalDate updateTime;
    private Boolean deleted;
    private Long tenantId;
}
