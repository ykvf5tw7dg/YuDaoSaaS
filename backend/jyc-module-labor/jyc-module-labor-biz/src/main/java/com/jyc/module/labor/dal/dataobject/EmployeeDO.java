package com.jyc.module.labor.dal.dataobject;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDate;

/**
 * 员工信息DO
 */
@TableName("labor_employee")
@KeySequence("labor_employee")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDO extends BaseDO {
    /**
     * 编号，主键自增
     */
    @TableId
    private Long id;

    /**
     * 员工编号
     */
    private String employeeId;

    /**
     * 员工姓名
     */
    private String username;

    /**
     * 派遣单位
     */
    private String dispatchCompany;

    /**
     * 用工单位
     */
    private Long clientCompanyId;

    /**
     * 派遣岗位
     */
    private String dispatchPosition;

    /**
     * 身份证号码
     */
    private String idNumber;

    /**
     * 入职时间
     */
    private LocalDate hireDate;

    /**
     * 派遣期限(月)
     */
    private Integer dispatchMonths;

    /**
     * 试用期(月)
     */
    private Integer probationMonths;

    /**
     * 学历
     */
    private String educationBackground;

    /**
     * 专业
     */
    private String major;

    /**
     * 毕业年限
     */
    private String yearOfGraduation;

    /**
     * 前任雇主
     */
    private String previousEmployer;

    /**
     * 联系电话
     */
    private String mobile;

    /**
     * 紧急联系人
     */
    private String emergencyContact;

    /**
     * 银行卡号
     */
    private String bankCardNumber;

    /**
     * 企业微信UserID
     */
    private String wechatUserId;
}
