package com.jyc.module.labor.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDate;

/**
 * 员工和用工单位关联DTO
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCompanyDTO extends BaseDO {
    // EmployeeDO fields
    private Long id;
    private String employeeId;
    private String username;
    private String dispatchCompany;
    private Long clientCompanyId; // 仅用于内部关联
    private String clientCompany; // 对外展示的公司名称
    private String dispatchPosition;
    private String idNumber;
    private LocalDate hireDate;
    private Integer dispatchMonths;
    private Integer probationMonths;
    private String educationBackground;
    private String major;
    private String yearOfGraduation;
    private String previousEmployer;
    private String mobile;
    private String emergencyContact;
    private String bankCardNumber;
}
