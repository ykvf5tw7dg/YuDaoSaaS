package cn.iocoder.yudao.module.hrm.service.home;

import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeCalendarItemRespVO;
import cn.iocoder.yudao.module.hrm.controller.admin.home.vo.HrmHomeStatisticsRespVO;

import java.time.LocalDate;
import java.util.List;

/**
 * HRM 首页 Service 接口
 *
 * @author 芋道源码
 */
public interface HrmHomeService {

    /**
     * 获得 HRM 首页统计
     *
     * @return 首页统计
     */
    HrmHomeStatisticsRespVO getSummary();

    /**
     * 获得管理端首页日期范围内的日历
     *
     * @param loginUserId 登录用户编号
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 日历事项列表
     */
    List<HrmHomeCalendarItemRespVO> getCalendar(Long loginUserId, LocalDate startDate, LocalDate endDate);

    /**
     * 获得员工端首页日期范围内的日历
     *
     * @param loginUserId 登录用户编号
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @return 日历事项列表
     */
    List<HrmHomeCalendarItemRespVO> getEmployeeCalendar(
            Long loginUserId, LocalDate startDate, LocalDate endDate);

}
