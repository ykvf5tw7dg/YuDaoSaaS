package cn.iocoder.yudao.module.hrm.service.attendance;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockPageReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockSaveReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockShiftReqVO;
import cn.iocoder.yudao.module.hrm.controller.admin.attendance.vo.clock.HrmAttendanceClockShiftRespVO;
import cn.iocoder.yudao.module.hrm.dal.dataobject.attendance.HrmAttendanceClockDO;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

/**
 * HRM 考勤打卡 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmAttendanceClockService {

    /**
     * 创建手工打卡记录
     *
     * @param createReqVO 打卡记录信息
     * @return 打卡记录编号
     */
    Long createAttendanceClock(HrmAttendanceClockSaveReqVO createReqVO);

    /**
     * 更新手工打卡记录
     *
     * @param updateReqVO 打卡记录信息
     */
    void updateAttendanceClock(HrmAttendanceClockSaveReqVO updateReqVO);

    /**
     * 删除手工打卡记录
     *
     * @param id 打卡记录编号
     */
    void deleteAttendanceClock(Long id);

    /**
     * 批量删除手工打卡记录
     *
     * @param ids 打卡记录编号数组
     */
    void deleteAttendanceClockList(List<Long> ids);

    /**
     * 获得打卡记录
     *
     * @param id 打卡记录编号
     * @return 打卡记录
     */
    HrmAttendanceClockDO getAttendanceClock(Long id);

    /**
     * 获得员工实际班次和允许打卡时间
     *
     * @param reqVO 员工和考勤时间
     * @return 实际班次；休息日返回 {@code null}
     */
    HrmAttendanceClockShiftRespVO getAttendanceClockShift(HrmAttendanceClockShiftReqVO reqVO);

    /**
     * 获得指定员工在打卡时间范围内的打卡记录
     *
     * @param employeeId 员工编号
     * @param beginClockTime 打卡开始时间
     * @param endClockTime 打卡结束时间
     * @return 打卡记录列表
     */
    List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdAndClockTimeBetween(
            Long employeeId, LocalDateTime beginClockTime, LocalDateTime endClockTime);

    /**
     * 获得指定员工在打卡时间范围内的打卡记录
     *
     * @param employeeIds 员工编号集合
     * @param beginClockTime 打卡开始时间
     * @param endClockTime 打卡结束时间
     * @return 打卡记录列表
     */
    List<HrmAttendanceClockDO> getAttendanceClockListByEmployeeIdsAndClockTimeBetween(
            Collection<Long> employeeIds, LocalDateTime beginClockTime, LocalDateTime endClockTime);

    /**
     * 获得打卡记录分页
     *
     * @param pageReqVO 分页查询条件
     * @return 打卡记录分页
     */
    PageResult<HrmAttendanceClockRespVO> getAttendanceClockPage(HrmAttendanceClockPageReqVO pageReqVO);

    /**
     * 获得打卡记录列表
     *
     * @param reqVO 查询条件
     * @return 打卡记录列表
     */
    List<HrmAttendanceClockRespVO> getAttendanceClockList(HrmAttendanceClockPageReqVO reqVO);

}
