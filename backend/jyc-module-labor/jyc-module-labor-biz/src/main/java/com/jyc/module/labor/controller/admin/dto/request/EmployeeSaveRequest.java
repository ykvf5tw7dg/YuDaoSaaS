package com.jyc.module.labor.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.time.LocalDate;

@Data
@Schema(description = "创建/更新员工请求")
public class EmployeeSaveRequest {
    private Long id;

    @Schema(description = "员工编号", example = "1024")
    private String employeeId;

    @Schema(description = "员工姓名", required = true, example = "张三")
    @NotEmpty(message = "员工姓名不能为空")
    private String username;

    @Schema(description = "派遣单位", example = "XX劳务派遣公司")
    private String dispatchCompany;

    @Schema(description = "用工单位ID", example = "123")
    private Long clientCompanyId;

    @Schema(description = "派遣岗位", example = "软件开发工程师")
    private String dispatchPosition;

    @Schema(description = "身份证号码", required = true, example = "110101199001011234")
    @NotEmpty(message = "身份证号码不能为空")
    private String idNumber;

    @Schema(description = "入职时间", example = "2025-01-01")
    private LocalDate hireDate;

    @Schema(description = "派遣期限(月)", example = "10")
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

    @Schema(description = "联系电话", required = true, example = "13800138000")
    @NotEmpty(message = "联系电话不能为空")
    private String mobile;

    @Schema(description = "紧急联系人", example = "李四")
    private String emergencyContact;

    @Schema(description = "银行卡号", example = "6222021234567890123")
    private String bankCardNumber;

    @Schema(description = "企业微信UserID", example = "ZhangSan")
    private String wechatUserId;
}
