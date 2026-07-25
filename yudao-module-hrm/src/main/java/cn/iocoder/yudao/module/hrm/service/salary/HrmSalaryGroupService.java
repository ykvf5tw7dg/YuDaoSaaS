package cn.iocoder.yudao.module.hrm.service.salary;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.group.HrmSalaryGroupPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.salary.vo.group.HrmSalaryGroupSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.salary.HrmSalaryGroupDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * HRM 薪资组 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmSalaryGroupService {

    Long createSalaryGroup(HrmSalaryGroupSaveReqVO createReqVO);

    void updateSalaryGroup(HrmSalaryGroupSaveReqVO updateReqVO);

    void deleteSalaryGroup(Long id);

    HrmSalaryGroupDO getSalaryGroup(Long id);

    PageResult<HrmSalaryGroupDO> getSalaryGroupPage(HrmSalaryGroupPageReqVO pageReqVO);

    List<HrmSalaryGroupDO> getSalaryGroupList();

    /**
     * 获得员工适用的薪资组 Map
     *
     * 员工单独配置优先于部门配置，部门配置向下覆盖子部门
     *
     * @param employees 员工列表
     * @return 员工编号与薪资组的映射
     */
    Map<Long, HrmSalaryGroupDO> getEmployeeSalaryGroupMap(Collection<HrmEmployeeDO> employees);

    /**
     * 获得计税规则使用的薪资组数量 Map
     *
     * @param taxRuleIds 计税规则编号集合
     * @return 计税规则编号与薪资组数量的映射
     */
    Map<Long, Long> getTaxRuleUsedGroupCountMap(Collection<Long> taxRuleIds);

}
