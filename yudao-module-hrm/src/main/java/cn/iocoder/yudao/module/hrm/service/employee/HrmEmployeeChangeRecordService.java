package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.changerecord.HrmEmployeeChangeRecordSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeChangeRecordDO;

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
     * 保存员工异动记录，并按生效时间更新员工档案
     *
     * @param reqVO 异动信息
     * @return 异动记录编号
     */
    Long saveChangeRecord(HrmEmployeeChangeRecordSaveReqVO reqVO);

    /**
     * 保存员工异动记录
     *
     * @param changeRecord 异动记录
     * @return 异动记录编号
     */
    Long saveChangeRecord(HrmEmployeeChangeRecordDO changeRecord);

    /**
     * 校验员工异动记录是否存在
     *
     * @param id 异动记录编号
     * @return 异动记录
     */
    HrmEmployeeChangeRecordDO validateChangeRecordExists(Long id);

    /**
     * 获得员工的异动记录列表
     *
     * @param employeeId 员工编号
     * @return 异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getChangeRecordListByEmployeeId(Long employeeId);

    /**
     * 获得指定生效日期的异动记录列表
     *
     * @param effectTime 生效日期
     * @return 异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getChangeRecordListByEffectTime(LocalDate effectTime);

    /**
     * 获得指定员工和生效日期范围的异动记录列表
     *
     * @param employeeIds 员工编号集合
     * @param beginEffectTime 开始生效日期
     * @param endEffectTime 结束生效日期
     * @return 异动记录列表
     */
    List<HrmEmployeeChangeRecordDO> getChangeRecordListByEmployeeIdsAndEffectTimeBetween(
            Collection<Long> employeeIds, LocalDate beginEffectTime, LocalDate endEffectTime);

}
