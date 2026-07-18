package cn.iocoder.yudao.module.oa.service.schedule;

import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import jakarta.validation.*;
import cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.*;
import cn.iocoder.yudao.module.oa.dal.dataobject.schedule.ScheduleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;

/**
 * 日程管理 Service 接口
 *
 * @author gnomeshgh
 */
public interface ScheduleService {

    /**
     * 创建日程
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createSchedule(@Valid ScheduleSaveReqVO createReqVO);

    /**
     * 更新日程
     *
     * @param updateReqVO 更新信息
     */
    void updateSchedule(@Valid ScheduleSaveReqVO updateReqVO);

    /**
     * 删除日程
     *
     * @param id 编号
     */
    void deleteSchedule(Long id);

    /**
     * 批量删除日程
     *
     * @param ids 编号
     */
    void deleteScheduleListByIds(List<Long> ids);

    /**
     * 获得日程
     *
     * @param id 编号
     * @return 日程
     */
    ScheduleDO getSchedule(Long id);

    /**
     * 获得日程分页
     *
     * @param pageReqVO 分页查询
     * @return 日程分页
     */
    PageResult<ScheduleDO> getSchedulePage(SchedulePageReqVO pageReqVO);

    /**
     * 获得指定时间范围内的日程列表（日历视图）
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 日程列表
     */
    List<ScheduleDO> getScheduleList(LocalDate startDate, LocalDate endDate);

}
