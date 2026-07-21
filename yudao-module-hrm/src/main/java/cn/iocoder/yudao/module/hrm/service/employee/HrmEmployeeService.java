package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeImportExcelVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeImportRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeePageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeProfileUpdateReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.HrmEmployeeSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;

/**
 * HRM 员工档案 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmEmployeeService {

    // TODO @AI：是不是把用户自己的操作，分 ==== 出来？这样好理解一点；

    /**
     * 创建员工档案
     *
     * @param createReqVO 员工档案信息
     * @return 员工档案编号
     */
    Long createEmployee(HrmEmployeeSaveReqVO createReqVO);

    /**
     * 更新员工档案
     *
     * @param updateReqVO 员工档案信息
     */
    void updateEmployee(HrmEmployeeSaveReqVO updateReqVO);

    // TODO @AI：这个是不是注释下，要写自己写；
    /**
     * 更新员工自助档案
     *
     * @param userId 系统用户编号
     * @param updateReqVO 员工档案信息
     */
    void updateEmployeeProfile(Long userId, HrmEmployeeProfileUpdateReqVO updateReqVO);

    /**
     * 删除员工档案
     *
     * @param id 员工档案编号
     */
    void deleteEmployee(Long id);

    /**
     * 批量删除员工档案
     *
     * @param ids 员工档案编号集合
     */
    void deleteEmployeeList(List<Long> ids);

    /**
     * 将指定招聘渠道的员工迁移到新渠道
     *
     * @param channelId 原招聘渠道编号
     * @param newChannelId 新招聘渠道编号
     */
    void updateEmployeeChannelByChannelId(Long channelId, Long newChannelId);

    /**
     * 获得员工档案
     *
     * @param id 员工档案编号
     * @return 员工档案
     */
    HrmEmployeeDO getEmployee(Long id);

    /**
     * 获得后台用户对应的员工档案
     *
     * @param userId 后台用户编号
     * @return 员工档案
     */
    HrmEmployeeDO getEmployeeByUserId(Long userId);

    /**
     * 获得指定工号的员工档案
     *
     * @param jobNumber 工号
     * @return 员工档案
     */
    HrmEmployeeDO getEmployeeByJobNumber(String jobNumber);

    /**
     * 校验员工档案是否存在
     *
     * @param id 员工档案编号
     * @return 员工档案
     */
    HrmEmployeeDO validateEmployeeExists(Long id);

    /**
     * 获得招聘候选人对应的员工
     *
     * @param candidateId 招聘候选人编号
     * @return 员工
     */
    HrmEmployeeDO getEmployeeByCandidateId(Long candidateId);

    /**
     * 获得招聘候选人对应的员工 Map
     *
     * @param candidateIds 招聘候选人编号集合
     * @return 招聘候选人编号与员工的映射
     */
    Map<Long, HrmEmployeeDO> getEmployeeMapByCandidateIds(Collection<Long> candidateIds);

    /**
     * 获得员工档案列表
     *
     * @param ids 员工档案编号集合
     * @return 员工档案列表
     */
    List<HrmEmployeeDO> getEmployeeListByIds(Collection<Long> ids);

    /**
     * 获得指定入职状态的员工列表
     *
     * @param entryStatuses 入职状态集合
     * @return 员工列表
     */
    List<HrmEmployeeDO> getEmployeeListByEntryStatuses(Collection<Integer> entryStatuses);

    /**
     * 获得指定部门的员工列表
     *
     * @param deptIds 部门编号集合
     * @return 员工列表
     */
    List<HrmEmployeeDO> getEmployeeListByDeptIds(Collection<Long> deptIds);

    /**
     * 获得员工档案 Map
     *
     * @param ids 员工档案编号集合
     * @return 员工档案 Map
     */
    default Map<Long, HrmEmployeeDO> getEmployeeMap(Collection<Long> ids) {
        return convertMap(getEmployeeListByIds(ids), HrmEmployeeDO::getId);
    }

    /**
     * 获得员工档案分页
     *
     * @param pageReqVO 分页查询
     * @return 员工档案分页
     */
    PageResult<HrmEmployeeDO> getEmployeePage(HrmEmployeePageReqVO pageReqVO);

    /**
     * 获得员工档案列表
     *
     * @param listReqVO 列表查询
     * @return 员工档案列表
     */
    List<HrmEmployeeDO> getEmployeeList(HrmEmployeePageReqVO listReqVO);

    /**
     * 导入员工档案
     *
     * @param importEmployees 导入员工列表
     * @param updateSupport 是否更新已存在的员工
     * @return 导入结果
     */
    HrmEmployeeImportRespVO importEmployeeList(List<HrmEmployeeImportExcelVO> importEmployees, boolean updateSupport);

    /**
     * 获得员工状态数量
     *
     * @param pageReqVO 分页查询
     * @return 状态页签与数量的映射
     */
    Map<Integer, Long> getEmployeeStatusCount(HrmEmployeePageReqVO pageReqVO);

}
