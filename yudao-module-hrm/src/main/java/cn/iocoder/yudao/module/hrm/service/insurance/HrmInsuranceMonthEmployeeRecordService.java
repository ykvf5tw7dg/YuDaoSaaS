package cn.iocoder.yudao.module.hrm.service.insurance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordCreateListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordUpdateListReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.insurance.vo.monthrecord.employee.HrmInsuranceMonthEmployeeRecordUpdateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthEmployeeRecordDO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.insurance.HrmInsuranceMonthRecordDO;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * HRM 员工月度社保 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmInsuranceMonthEmployeeRecordService {

    /**
     * 创建月度员工社保记录
     *
     * @param monthRecord 月度社保表
     */
    void createMonthEmployeeRecordList(HrmInsuranceMonthRecordDO monthRecord);

    /**
     * 添加月度参保员工
     *
     * @param reqVO 添加信息
     */
    void createMonthEmployeeRecordList(HrmInsuranceMonthEmployeeRecordCreateListReqVO reqVO);

    /**
     * 更新员工月度社保记录
     *
     * @param reqVO 更新信息
     */
    void updateMonthEmployeeRecord(HrmInsuranceMonthEmployeeRecordUpdateReqVO reqVO);

    /**
     * 批量更新员工月度社保记录
     *
     * @param reqVO 批量更新信息
     */
    void updateMonthEmployeeRecordList(HrmInsuranceMonthEmployeeRecordUpdateListReqVO reqVO);

    /**
     * 停止员工参保
     *
     * @param ids 员工月度社保记录编号集合
     */
    void stopMonthEmployeeRecordList(Collection<Long> ids);

    /**
     * 删除指定月度社保表的员工记录
     *
     * @param monthRecordId 月度社保表编号
     */
    void deleteMonthEmployeeRecordListByMonthRecordId(Long monthRecordId);

    /**
     * 获得员工月度社保分页
     *
     * @param reqVO 分页查询
     * @return 员工月度社保分页
     */
    PageResult<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordPage(
            HrmInsuranceMonthEmployeeRecordPageReqVO reqVO);

    /**
     * 获得员工月度社保记录
     *
     * @param id 员工月度社保记录编号
     * @return 员工月度社保记录
     */
    HrmInsuranceMonthEmployeeRecordDO getMonthEmployeeRecord(Long id);

    // TODO @AI：如果 limit 永远是最大值，是不是不要有这个变量了？简化掉
    /**
     * 获得指定员工的月度社保记录
     *
     * @param employeeId 员工编号
     * @param year 年份
     * @param limit 最大数量
     * @return 月度社保记录列表
     */
    List<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordListByEmployeeIdAndYear(
            Long employeeId, Integer year, int limit);

    /**
     * 获得指定月度社保表的员工记录
     *
     * @param monthRecordId 月度社保表编号
     * @return 员工月度社保记录列表
     */
    List<HrmInsuranceMonthEmployeeRecordDO> getMonthEmployeeRecordListByMonthRecordId(Long monthRecordId);

    /**
     * 获得指定月度社保表的员工记录数量
     *
     * @param monthRecordId 月度社保表编号
     * @return 员工月度社保记录数量
     */
    long getMonthEmployeeRecordCountByMonthRecordId(Long monthRecordId);

    /**
     * 获得使用指定社保方案的月度记录数量
     *
     * @param schemeId 社保方案编号
     * @return 月度记录数量
     */
    long getMonthEmployeeRecordCountBySchemeId(Long schemeId);

    /**
     * 获得指定月度社保表的未参保员工列表
     *
     * @param monthRecordId 月度社保表编号
     * @return 未参保员工列表
     */
    List<HrmEmployeeDO> getUninsuredEmployeeList(Long monthRecordId);

    /**
     * 获得指定月份正常参保的员工记录 Map
     *
     * @param year 年份
     * @param month 月份
     * @return 员工编号与月度社保记录的映射
     */
    Map<Long, HrmInsuranceMonthEmployeeRecordDO> getNormalMonthEmployeeRecordMap(Integer year, Integer month);

}
