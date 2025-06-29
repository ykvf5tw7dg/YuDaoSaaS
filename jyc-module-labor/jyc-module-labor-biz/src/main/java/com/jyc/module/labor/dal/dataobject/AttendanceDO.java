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
@TableName("labor_attendance")
public class AttendanceDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 员工编号
     */
    private String employeeId;

    private String idCardNumber;

    private String username;

    private String dispatchCompany;

    private LocalDate entryDate;

    private String attendancePeriod;

    private BigDecimal standardHours;

    private BigDecimal overtimeHours;

    private BigDecimal absenceHours;

    private BigDecimal annualLeaveStandard;

    private BigDecimal usedLeaveDays;

    private BigDecimal remainingLeaveDays;
}
