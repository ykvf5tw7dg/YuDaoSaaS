package com.jyc.module.labor.controller.admin.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Schema(description = "创建/更新考勤请求")
public class AttendanceSaveRequest {
    @Schema(description = "考勤ID", example = "1024")
    private Long id;

    @Schema(description = "员工编号", required = true, example = "JYC00001")
    @NotEmpty(message = "员工编号不能为空")
    private String employeeId;

    @Schema(description = "身份证号码", required = true, example = "110101199001011234")
    @NotEmpty(message = "身份证号码不能为空")
    private String idCardNumber;

    @Schema(description = "员工姓名", required = true, example = "张三")
    @NotEmpty(message = "员工姓名不能为空")
    private String username;

    @Schema(description = "派遣单位", example = "XX劳务派遣公司")
    private String dispatchCompany;

    @Schema(description = "入职时间", example = "2025-01-01")
    private LocalDate entryDate;

    @Schema(description = "考勤周期(YYYY-MM)", required = true, example = "2025-06")
    @NotEmpty(message = "考勤周期不能为空")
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
