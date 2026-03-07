package com.jyc.module.labor.controller.admin.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;

@Data
@Schema(description = "员工响应信息")
public class EmployeeResponse {
    private Long id;

    @Schema(description = "员工编号", example = "1024")
    private String employeeId;

    @Schema(description = "员工姓名", example = "张三")
    private String username;

    @Schema(description = "派遣单位", example = "XX劳务派遣公司")
    private String dispatchCompany;

    @Schema(description = "用工单位Id", example = "1234")
    private Long clientCompanyId;

    @Schema(description = "用工单位", example = "XX科技有限公司")
    private String clientCompany;

    @Schema(description = "派遣岗位", example = "软件开发工程师")
    private String dispatchPosition;

    @Schema(description = "身份证号码", example = "110101199001011234")
    private String idNumber;

    @Schema(description = "入职时间", example = "2022-02-12")
    @JsonFormat(pattern = "yyyy-MM-dd")  // 直接注解格式化
    private LocalDate hireDate;

    @Schema(description = "派遣期限(月)", example = "12")
    private Integer dispatchMonths;

    @Schema(description = "试用期(月)", example = "3")
    private Integer probationMonths;

    @Schema(description = "学历", example = "本科")
    private String educationBackground;

    @Schema(description = "专业", example = "计算机科学与技术")
    private String major;

    @Schema(description = "毕业年限", example = "2020")
    private String yearOfGraduation;

    @Schema(description = "前任雇主", example = "YY科技有限公司")
    private String previousEmployer;

    @Schema(description = "联系电话", example = "13800138000")
    private String mobile;

    @Schema(description = "紧急联系人", example = "李四")
    private String emergencyContact;

    @Schema(description = "银行卡号", example = "6222021234567890123")
    private String bankCardNumber;
}
