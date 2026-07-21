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
    // TODO DONE @AI：类名已限定培训语义，字段去掉 training 前缀。
    /**
     * 培训课程
     */
    private String course;
    // TODO DONE @AI：不使用 Organ 缩写，统一命名为 organizationName。
    /**
     * 培训机构名称
     */
    private String organizationName;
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
    private String duration;
    // TODO DONE @AI：字段只保存单个培训结果，使用单数 result。
    /**
     * 培训成绩
     */
    private String result;
    /**
     * 培训证书名称
     */
    private String certificateName;
    // TODO DONE @AI：对齐 BaseDO 业务实体的单数 remark 命名。
    /**
     * 备注
     */
    private String remark;
    /**
     * 显示顺序
     */
    private Integer sort;

}
