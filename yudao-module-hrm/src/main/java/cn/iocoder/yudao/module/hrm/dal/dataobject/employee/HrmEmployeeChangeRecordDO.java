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
    // TODO DONE @AI：类名已限定异动语义，类型和原因字段去掉 change 前缀。
    /**
     * 异动类型
     *
     * 枚举 {@link HrmEmployeeChangeTypeEnum}
     */
    private Integer type;
    /**
     * 异动原因
     *
     * 枚举 {@link HrmEmployeeChangeReasonEnum}
     */
    private Integer reason;
    // TODO DONE @AI：部门关联字段统一补充 Id 后缀。
    /**
     * 原部门编号
     *
     * 关联 {@link DeptDO#getId()}
     */
    private Long oldDeptId;
    // TODO DONE @AI：部门关联字段统一补充 Id 后缀。
    /**
     * 新部门编号
     *
     * 关联 {@link DeptDO#getId()}
     */
    private Long newDeptId;
    // TODO DONE @AI：岗位为文本快照，统一补充 Name 后缀。
    /**
     * 原岗位
     */
    private String oldPostName;
    /**
     * 新岗位
     */
    private String newPostName;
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
    // TODO DONE @AI：对齐 BaseDO 业务实体的单数 remark 命名。
    /**
     * 备注
     */
    private String remark;

}
