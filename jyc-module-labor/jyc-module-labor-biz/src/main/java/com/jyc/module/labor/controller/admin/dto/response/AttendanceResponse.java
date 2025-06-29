package com.jyc.module.labor.controller.admin.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "考勤响应")
public class AttendanceResponse {
    @Schema(description = "考勤ID", example = "1024")
    private Long id;

    @Schema(description = "员工编号", example = "123")
    private String employeeId;

    @Schema(description = "身份证号码", example = "110101199001011234")
    private String idCardNumber;

    @Schema(description = "员工姓名", example = "张三")
    private String username;

    @Schema(description = "派遣单位", example = "XX劳务派遣公司")
    private String dispatchCompany;

    @Schema(description = "入职时间", example = "2025-01-01")
    private LocalDate entryDate;

    @Schema(description = "考勤周期(YYYY-MM)", example = "2025-06")
    private String attendancePeriod;

    @Schema(description = "标准工时(小时)", example = "160.00")
    private BigDecimal standardHours;

    @Schema(description = "加班时间(小时)", example = "20.00")
    private BigDecimal overtimeHours;

    @Schema(description = "缺勤时间(小时)", example = "8.00")
    private BigDecimal absenceHours;

    @Schema(description = "年假标准(天)", example = "5.00")
    private BigDecimal annualLeaveStandard;

    @Schema(description = "已请天数(天)", example = "2.00")
    private BigDecimal usedLeaveDays;

    @Schema(description = "剩余年假(天)", example = "3.00")
    private BigDecimal remainingLeaveDays;
}
