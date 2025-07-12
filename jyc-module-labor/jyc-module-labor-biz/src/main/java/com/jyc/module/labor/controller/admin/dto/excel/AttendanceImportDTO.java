package com.jyc.module.labor.controller.admin.dto.excel;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.math.BigDecimal;
import java.time.LocalDate;

public class AttendanceImportDTO {
    @ExcelProperty("考勤ID")
    private Long id;

    @ExcelProperty("员工编号")
    private String employeeId;

    @ExcelProperty("身份证号码")
    private String idCardNumber;

    @ExcelProperty("员工姓名")
    private String username;

    @ExcelProperty("派遣单位")
    private String dispatchCompany;

    @ExcelProperty("入职时间")
    private LocalDate entryDate;

    @ExcelProperty("考勤周期(YYYY-MM)")
    private String attendancePeriod;

    @ExcelProperty("标准工时(小时)")
    private BigDecimal standardHours;

    @ExcelProperty("加班时间(小时)")
    private BigDecimal overtimeHours;

    @ExcelProperty("缺勤时间(小时)")
    private BigDecimal absenceHours;

    @ExcelProperty("年假标准(天)")
    private BigDecimal annualLeaveStandard;

    @ExcelProperty("已请天数(天)")
    private BigDecimal usedLeaveDays;

    @ExcelProperty("剩余年假(天)")
    private BigDecimal remainingLeaveDays;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getIdCardNumber() {
        return idCardNumber;
    }

    public void setIdCardNumber(String idCardNumber) {
        this.idCardNumber = idCardNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getDispatchCompany() {
        return dispatchCompany;
    }

    public void setDispatchCompany(String dispatchCompany) {
        this.dispatchCompany = dispatchCompany;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public String getAttendancePeriod() {
        return attendancePeriod;
    }

    public void setAttendancePeriod(String attendancePeriod) {
        this.attendancePeriod = attendancePeriod;
    }

    public BigDecimal getStandardHours() {
        return standardHours;
    }

    public void setStandardHours(BigDecimal standardHours) {
        this.standardHours = standardHours;
    }

    public BigDecimal getOvertimeHours() {
        return overtimeHours;
    }

    public void setOvertimeHours(BigDecimal overtimeHours) {
        this.overtimeHours = overtimeHours;
    }

    public BigDecimal getAbsenceHours() {
        return absenceHours;
    }

    public void setAbsenceHours(BigDecimal absenceHours) {
        this.absenceHours = absenceHours;
    }

    public BigDecimal getAnnualLeaveStandard() {
        return annualLeaveStandard;
    }

    public void setAnnualLeaveStandard(BigDecimal annualLeaveStandard) {
        this.annualLeaveStandard = annualLeaveStandard;
    }

    public BigDecimal getUsedLeaveDays() {
        return usedLeaveDays;
    }

    public void setUsedLeaveDays(BigDecimal usedLeaveDays) {
        this.usedLeaveDays = usedLeaveDays;
    }

    public BigDecimal getRemainingLeaveDays() {
        return remainingLeaveDays;
    }

    public void setRemainingLeaveDays(BigDecimal remainingLeaveDays) {
        this.remainingLeaveDays = remainingLeaveDays;
    }
}
