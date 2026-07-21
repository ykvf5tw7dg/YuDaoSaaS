package cn.iocoder.yudao.module.hrm.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;

/**
 * HRM 员工证书 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_certificate")
@KeySequence("hrm_employee_certificate_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeCertificateDO extends BaseDO {

    /**
     * 证书编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    // TODO @AI：按照项目风格，是不是要简化掉 certificate 前缀；
    /**
     * 证书名称
     */
    private String certificateName;
    /**
     * 证书级别
     */
    private String certificateLevel;
    // TODO @AI：Num 是不是要改成全称？
    /**
     * 证书编号
     */
    private String certificateNum;
    /**
     * 有效开始日期
     */
    private LocalDate startTime;
    /**
     * 有效结束日期
     */
    private LocalDate endTime;
    /**
     * 发证机构
     */
    private String issuingAuthority;
    /**
     * 发证日期
     */
    private LocalDate issuingTime;
    // TODO @AI：remark？
    /**
     * 备注
     */
    private String remarks;
    /**
     * 显示顺序
     */
    private Integer sort;

}
