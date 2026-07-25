package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.socialsecurity.HrmEmployeeSocialSecuritySaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeSocialSecurityInfoDO;
import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertMap;

/**
 * HRM 员工社保信息 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmEmployeeSocialSecurityService {

    /**
     * 保存员工社保信息
     *
     * @param reqVO 社保信息
     * @return 社保信息编号
     */
    Long saveSocialSecurity(@Valid HrmEmployeeSocialSecuritySaveReqVO reqVO);

    /**
     * 校验员工社保信息是否存在
     *
     * @param id 社保信息编号
     * @return 社保信息
     */
    HrmEmployeeSocialSecurityInfoDO validateSocialSecurityExists(Long id);

    /**
     * 获得员工社保信息
     *
     * @param employeeId 员工编号
     * @return 社保信息
     */
    HrmEmployeeSocialSecurityInfoDO getSocialSecurityByEmployeeId(Long employeeId);

    /**
     * 获得全部员工社保信息
     *
     * @return 社保信息列表
     */
    List<HrmEmployeeSocialSecurityInfoDO> getSocialSecurityList();

    /**
     * 获得员工社保信息列表
     *
     * @param employeeIds 员工编号集合
     * @return 员工社保信息列表
     */
    List<HrmEmployeeSocialSecurityInfoDO> getSocialSecurityList(Collection<Long> employeeIds);

    /**
     * 获得员工社保信息 Map
     *
     * @param employeeIds 员工编号集合
     * @return 员工编号与社保信息的映射
     */
    default Map<Long, HrmEmployeeSocialSecurityInfoDO> getSocialSecurityMap(Collection<Long> employeeIds) {
        return convertMap(getSocialSecurityList(employeeIds), HrmEmployeeSocialSecurityInfoDO::getEmployeeId);
    }

    /**
     * 获得使用指定社保方案的员工数量
     *
     * @param schemeId 社保方案编号
     * @return 员工数量
     */
    long getSocialSecurityCountBySchemeId(Long schemeId);

    /**
     * 获得各社保方案的使用员工数量
     *
     * @param schemeIds 社保方案编号集合
     * @return 社保方案编号与员工数量的映射
     */
    Map<Long, Long> getSocialSecurityCountMapBySchemeIds(Collection<Long> schemeIds);

    /**
     * 更新员工参保方案
     *
     * @param employeeId 员工编号
     * @param schemeId 社保方案编号
     */
    void updateEmployeeScheme(Long employeeId, Long schemeId);

    /**
     * 在员工尚未设置社保起缴月份时进行回填
     *
     * @param employeeId 员工编号
     * @param startMonthTime 社保起缴月份
     */
    void updateSocialSecurityStartMonthIfAbsent(Long employeeId, LocalDateTime startMonthTime);

}
