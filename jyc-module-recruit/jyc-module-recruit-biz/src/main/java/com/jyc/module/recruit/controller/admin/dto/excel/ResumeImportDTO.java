package com.jyc.module.recruit.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ResumeImportDTO {
    @ExcelProperty("姓名")
    private String name;
    
    @ExcelProperty("性别")
    private String gender;
    
    @ExcelProperty("出生日期")
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDate birthDate;
    
    @ExcelProperty("申请职位")
    private String appliedPosition;
    
    @ExcelProperty("毕业院校")
    private String graduateSchool;
    
    @ExcelProperty("毕业日期")
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDate graduationDate;
    
    @ExcelProperty("学历")
    private String educationLevel;
    
    @ExcelProperty("专业")
    private String major;
    
    @ExcelProperty("简历附件")
    private String resumeAttachment;
    
    @ExcelProperty("手机号")
    private String phone;
    
    @ExcelProperty("邮箱")
    private String email;
    
    @ExcelProperty("推荐人ID")
    private Long inviterId;
}
