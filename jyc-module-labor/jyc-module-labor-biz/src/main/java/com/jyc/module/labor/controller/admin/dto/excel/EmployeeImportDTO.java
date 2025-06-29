package com.jyc.module.labor.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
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
}
