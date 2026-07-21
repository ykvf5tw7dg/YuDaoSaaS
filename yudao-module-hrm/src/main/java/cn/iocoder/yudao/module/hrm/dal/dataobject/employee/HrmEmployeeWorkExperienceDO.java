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
 * HRM 员工工作经历 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_work_experience")
@KeySequence("hrm_employee_work_experience_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeWorkExperienceDO extends BaseDO {

    /**
     * 工作经历编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    /**
     * 工作单位
     */
    private String workUnit;
    // TODO DONE @AI：职位为文本名称，补充 Name 后缀。
    /**
     * 职务
     */
    private String postName;
    // TODO DONE @AI：类名已限定工作经历语义，日期、原因和备注字段去掉 work 前缀。
    /**
     * 工作开始日期
     */
    private LocalDate startTime;
    /**
     * 工作结束日期
     */
    private LocalDate endTime;
    /**
     * 离职原因
     */
    private String reason;
    // TODO DONE @AI：字段保存证明人姓名，补充 Name 后缀。
    /**
     * 证明人
     */
    private String witnessName;
    /**
     * 证明人手机号
     */
    private String witnessPhone;
    // TODO DONE @AI：对齐 BaseDO 业务实体的单数 remark 命名。
    /**
     * 工作备注
     */
    private String remark;
    /**
     * 显示顺序
     */
    private Integer sort;

}
