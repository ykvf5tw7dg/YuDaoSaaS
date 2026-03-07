package com.jyc.module.labor.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "社保信息保存请求")
public class InsuranceSaveRequest {

    @Schema(description = "ID")
    private Long id;

    @NotNull(message = "员工ID不能为空")
    @Schema(description = "员工ID", required = true)
    private Long employeeId;

    @Schema(description = "用工单位")
    private String company;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "身份证号")
    private String idNumber;

    @Schema(description = "入职日期")
    private LocalDate entryDate;

    // 社保基数
    @Schema(description = "社保基数*养老")
    private BigDecimal pensionBase;

    @Schema(description = "社保基数*其他")
    private BigDecimal otherInsuranceBase;

    @Schema(description = "公积金基数")
    private BigDecimal housingFundBase;

    @Schema(description = "住房公积金")
    private BigDecimal housingFund;

    // 社保扣款
    @Schema(description = "养老保险")
    private BigDecimal pensionInsurance;

    @Schema(description = "医疗保险")
    private BigDecimal medicalInsurance;

    @Schema(description = "失业保险")
    private BigDecimal unemploymentInsurance;

    @Schema(description = "社保和公积金代扣小计")
    private BigDecimal totalInsuranceDeduction;

    // 税金
    @Schema(description = "当月应缴税金")
    private BigDecimal currentMonthTax;

    // 单位缴纳部分
    @Schema(description = "养老保险(单位)")
    private BigDecimal companyPension;

    @Schema(description = "地补养老保险")
    private BigDecimal localPensionSupplement;

    @Schema(description = "医疗保险(单位)")
    private BigDecimal companyMedical;

    @Schema(description = "失业保险(单位)")
    private BigDecimal companyUnemployment;

    @Schema(description = "工伤保险")
    private BigDecimal workInjuryInsurance;

    @Schema(description = "生育保险")
    private BigDecimal maternityInsurance;

    @Schema(description = "住房公积金(单位)")
    private BigDecimal companyHousingFund;

    @Schema(description = "社保和公积金小计")
    private BigDecimal totalCompanyContribution;
}
