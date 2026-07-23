package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.leave.HrmAttendanceLeaveRecordPageReqVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceLeaveRecordDO;

import java.util.List;

/**
 * HRM 考勤请假记录 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmAttendanceLeaveRecordService {

    /**
     * 更新员工请假记录
     *
     * @param leaveRecord 请假记录
     */
    void updateLeaveRecord(HrmAttendanceLeaveRecordDO leaveRecord);

    /**
     * 校验员工请假记录是否存在
     *
     * @param id 请假记录编号
     * @return 请假记录
     */
    HrmAttendanceLeaveRecordDO validateLeaveRecordExists(Long id);

    /**
     * 获得员工请假记录分页
     *
     * @param reqVO 分页查询
     * @return 请假记录分页
     */
    PageResult<HrmAttendanceLeaveRecordDO> getLeaveRecordPage(HrmAttendanceLeaveRecordPageReqVO reqVO);

    /**
     * 获得员工请假记录列表
     *
     * @param reqVO 列表查询
     * @return 请假记录列表
     */
    List<HrmAttendanceLeaveRecordDO> getLeaveRecordList(HrmAttendanceLeaveRecordPageReqVO reqVO);

    /**
     * 获得指定员工的请假记录列表
     *
     * @param employeeId 员工编号
     * @return 请假记录列表
     */
    List<HrmAttendanceLeaveRecordDO> getLeaveRecordListByEmployeeId(Long employeeId);

    /**
     * 获得指定员工已生效的请假记录列表
     *
     * @param employeeId 员工编号
     * @return 请假记录列表
     */
    List<HrmAttendanceLeaveRecordDO> getEffectiveLeaveRecordListByEmployeeId(Long employeeId);

    /**
     * 获得请假类型列表
     *
     * @return 请假类型列表
     */
    List<String> getLeaveTypeList();

}
