package cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * HRM 员工异动记录保存 Request VO
 *
 * @author 芋道源码
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class HrmEmployeeChangeRecordSaveReqVO extends HrmEmployeeChangeRecordCreateReqVO {

    /**
     * 原部门编号
     */
    private Long oldDeptId;
    /**
     * 原岗位名称
     */
    private String oldPostName;
    /**
     * 原职级
     */
    private String oldPostLevel;
    /**
     * 原工作地点
     */
    private String oldWorkAddress;
    /**
     * 原直属上级员工编号
     */
    private Long oldLeaderEmployeeId;

}
