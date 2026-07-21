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
 * HRM 员工培训经历 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_training_experience")
@KeySequence("hrm_employee_training_experience_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeTrainingExperienceDO extends BaseDO {

    /**
     * 培训经历编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    // TODO @AI：是不是去掉 training 前缀，直接叫 course、organName、startTime、endTime、duration、results、certificateName
    /**
     * 培训课程
     */
    private String trainingCourse;
    // TODO @AI：Organ 是缩写么？
    /**
     * 培训机构名称
     */
    private String trainingOrganName;
    /**
     * 培训开始日期
     */
    private LocalDate startTime;
    /**
     * 培训结束日期
     */
    private LocalDate endTime;
    /**
     * 培训时长
     */
    private String trainingDuration;
    // TODO @AI：result 还是 results？
    /**
     * 培训成绩
     */
    private String trainingResults;
    /**
     * 培训证书名称
     */
    private String trainingCertificateName;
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
