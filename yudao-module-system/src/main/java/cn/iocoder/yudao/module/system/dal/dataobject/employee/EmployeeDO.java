package cn.iocoder.yudao.module.system.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.framework.tenant.core.aop.TenantIgnore;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 员工信息表
 */
@TableName("att_employee")
@KeySequence("att_employee_seq")
@TenantIgnore
@Data
@EqualsAndHashCode(callSuper = true)
public class EmployeeDO extends BaseDO {

    @TableId(value = "emp_id")
    private Long empId;

    private String empNo;

    private String realName;

    private Integer gender;

    private String idCard;

    private Long orgId;

    private String orgCompany;

    private String orgDept;

    private LocalDate hireDate;

    private LocalDate leaveDate;

    private String attendanceNo;

    private String defaultSchcode;

    private String mobile;

    private String workWechatId;

    private String attendanceLocation;

    private Long shiftGroupId;

    private BigDecimal socialWorkYears;

    private LocalDate socialWorkDate;

    private BigDecimal companyWorkYears;

    private LocalDate companyWorkDate;

    private Integer status;

    @TableField("is_deleted")
    private Boolean deleted;
}
