package cn.iocoder.yudao.module.hrm.dal.dataobject.employee;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeReasonEnum;
import cn.iocoder.yudao.module.hrm.enums.employee.HrmEmployeeChangeTypeEnum;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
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
 * HRM 员工异动记录 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_change_record")
@KeySequence("hrm_employee_change_record_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeChangeRecordDO extends BaseDO {

    /**
     * 异动记录编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    // TODO @AI：按照项目风格，是不是要简化掉 change 前缀；
    /**
     * 异动类型
     *
     * 枚举 {@link HrmEmployeeChangeTypeEnum}
     */
    private Integer changeType;
    /**
     * 异动原因
     *
     * 枚举 {@link HrmEmployeeChangeReasonEnum}
     */
    private Integer changeReason;
    // TODO @AI：oldDeptId？
    /**
     * 原部门编号
     *
     * 关联 {@link DeptDO#getId()}
     */
    private Long oldDept;
    // TODO @AI：newDeptId？
    /**
     * 新部门编号
     *
     * 关联 {@link DeptDO#getId()}
     */
    private Long newDept;
    // TODO @AI：oldPostName？你看看，是不是和 post 名字相关的，都要补充下 Name 更好理解；
    /**
     * 原岗位
     */
    private String oldPost;
    /**
     * 新岗位
     */
    private String newPost;
    /**
     * 原职级
     */
    private String oldPostLevel;
    /**
     * 新职级
     */
    private String newPostLevel;
    /**
     * 原工作地点
     */
    private String oldWorkAddress;
    /**
     * 新工作地点
     */
    private String newWorkAddress;
    /**
     * 原直属上级员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long oldLeaderEmployeeId;
    /**
     * 新直属上级员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long newLeaderEmployeeId;
    /**
     * 试用期，单位：月
     */
    private Integer probation;
    /**
     * 生效日期
     */
    private LocalDate effectTime;
    // TODO @AI：remark？
    /**
     * 备注
     */
    private String remarks;

}
