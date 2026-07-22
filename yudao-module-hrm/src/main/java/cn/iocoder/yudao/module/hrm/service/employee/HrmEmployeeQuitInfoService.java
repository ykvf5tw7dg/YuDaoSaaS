package cn.iocoder.yudao.module.hrm.service.employee;

import cn.iocoder.yudao.module.hrm.controller.admin.employee.vo.quitinfo.HrmEmployeeQuitInfoSaveReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.employee.HrmEmployeeQuitInfoDO;

import java.time.LocalDate;
import java.util.List;

/**
 * HRM 员工离职信息 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmEmployeeQuitInfoService {

    /**
     * 保存员工离职信息，并更新员工离职状态
     *
     * @param reqVO 离职信息
     * @return 离职信息编号
     */
    Long saveQuitInfo(HrmEmployeeQuitInfoSaveReqVO reqVO);

    /**
     * 取消员工离职
     *
     * @param employeeId 员工编号
     */
    void cancelQuitInfo(Long employeeId);

    /**
     * 保存员工离职信息
     *
     * @param quitInfo 离职信息
     * @return 离职信息编号
     */
    Long saveQuitInfo(HrmEmployeeQuitInfoDO quitInfo);

    /**
     * 删除员工离职信息
     *
     * @param employeeId 员工编号
     */
    void deleteQuitInfoByEmployeeId(Long employeeId);

    /**
     * 获得员工离职信息
     *
     * @param employeeId 员工编号
     * @return 离职信息
     */
    HrmEmployeeQuitInfoDO getQuitInfoByEmployeeId(Long employeeId);

    /**
     * 校验员工离职信息是否存在
     *
     * @param employeeId 员工编号
     * @return 离职信息
     */
    HrmEmployeeQuitInfoDO validateQuitInfoByEmployeeId(Long employeeId);

    /**
     * 获得计划离职日期对应的离职信息列表
     *
     * @param planQuitDate 计划离职日期
     * @return 离职信息列表
     */
    List<HrmEmployeeQuitInfoDO> getQuitInfoListByPlanQuitDate(LocalDate planQuitDate);

}
