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

/**
 * HRM 员工联系人 DO
 *
 * @author 芋道源码
 */
@TableName("hrm_employee_contacts")
@KeySequence("hrm_employee_contacts_seq")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HrmEmployeeContactsDO extends BaseDO {

    /**
     * 联系人编号
     */
    @TableId
    private Long id;
    /**
     * 员工编号
     *
     * 关联 {@link HrmEmployeeDO#getId()}
     */
    private Long employeeId;
    // TODO @AI：按照项目风格，是不是要简化掉 contacts 前缀；
    /**
     * 联系人名称
     */
    private String contactsName;
    /**
     * 与员工的关系
     */
    private String relation;
    /**
     * 联系人电话
     */
    private String contactsPhone;
    /**
     * 联系人工作单位
     */
    private String contactsWorkUnit;
    /**
     * 联系人职务
     */
    private String contactsPost;
    /**
     * 联系人地址
     */
    private String contactsAddress;
    /**
     * 显示顺序
     */
    private Integer sort;

}
