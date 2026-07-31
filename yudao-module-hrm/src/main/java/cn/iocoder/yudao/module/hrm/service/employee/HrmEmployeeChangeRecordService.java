package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordCreateReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;
import jakarta.validation.Valid;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

/**
 * HRM 员工异动记录 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmEmployeeChangeRecordService {

    /**
     * 创建员工异动记录
     *
     * @param createReqVO 异动记录
     */
    void createEmployeeChangeRecord(@Valid HrmEmployeeChangeRecordCreateReqVO createReqVO);

    /**
     * 获得员工的异动记录列表
     *
     * @param employeeId 员工编号
     * @return 异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEmployeeId(Long employeeId);

    /**
     * 获得指定生效日期的异动记录列表
     *
     * @param effectTime 生效日期
     * @return 异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEffectTime(LocalDate effectTime);

    /**
     * 获得指定员工和生效日期范围的异动记录列表
     *
     * @param employeeIds 员工编号集合
     * @param beginEffectTime 开始生效日期
     * @param endEffectTime 结束生效日期
     * @return 异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getEmployeeChangeRecordListByEmployeeIdsAndEffectTimeBetween(
            Collection<Long> employeeIds, LocalDate beginEffectTime, LocalDate endEffectTime);

}
