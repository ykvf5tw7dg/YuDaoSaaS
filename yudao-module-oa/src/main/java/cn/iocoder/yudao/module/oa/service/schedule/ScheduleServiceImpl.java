package cn.iocoder.yudao.module.oa.service.schedule;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import cn.iocoder.yudao.module.oa.controller.admin.schedule.vo.*;
import cn.iocoder.yudao.module.oa.convert.ScheduleConvert;
import cn.iocoder.yudao.module.oa.dal.dataobject.schedule.ScheduleDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.security.core.util.SecurityFrameworkUtils;

import cn.iocoder.yudao.module.oa.dal.mysql.schedule.ScheduleMapper;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.oa.enums.ErrorCodeConstants.*;

/**
 * 日程管理 Service 实现类
 *
 * @author gnomeshgh
 */
@Service
@Validated
public class ScheduleServiceImpl implements ScheduleService {

    @Resource
    private ScheduleMapper scheduleMapper;

    @Override
    @Transactional
    public Long createSchedule(ScheduleSaveReqVO createReqVO) {
        // 校验时间冲突
        validateTimeConflict(createReqVO.getStartTime(), createReqVO.getEndTime(), null);
        // 插入
        ScheduleDO schedule = ScheduleConvert.INSTANCE.convert(createReqVO);
        schedule.setStatus(0);
        scheduleMapper.insert(schedule);
        // 返回
        return schedule.getId();
    }

    @Override
    @Transactional
    public void updateSchedule(ScheduleSaveReqVO updateReqVO) {
        // 校验存在
        validateScheduleExists(updateReqVO.getId());
        // 校验时间冲突（排除自身）
        validateTimeConflict(updateReqVO.getStartTime(), updateReqVO.getEndTime(), updateReqVO.getId());
        // 更新
        ScheduleDO updateObj = ScheduleConvert.INSTANCE.convert(updateReqVO);
        scheduleMapper.updateById(updateObj);
    }

    @Override
    public void deleteSchedule(Long id) {
        // 校验存在
        validateScheduleExists(id);
        // 删除
        scheduleMapper.deleteById(id);
    }

    @Override
    public void deleteScheduleListByIds(List<Long> ids) {
        // 校验存在
        validateScheduleExists(ids);
        // 删除
        scheduleMapper.deleteByIds(ids);
    }

    private void validateScheduleExists(List<Long> ids) {
        List<ScheduleDO> list = scheduleMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(SCHEDULE_NOT_EXISTS);
        }
    }

    private void validateScheduleExists(Long id) {
        if (scheduleMapper.selectById(id) == null) {
            throw exception(SCHEDULE_NOT_EXISTS);
        }
    }

    /**
     * 校验时间冲突
     *
     * @param startTime   开始时间
     * @param endTime     结束时间
     * @param excludeId   排除的日程ID（更新时排除自身）
     */
    private void validateTimeConflict(LocalDateTime startTime, LocalDateTime endTime, Long excludeId) {
        Long loginUserId = SecurityFrameworkUtils.getLoginUserId();
        List<ScheduleDO> conflictList = scheduleMapper.selectListByTimeRange(startTime, endTime, loginUserId);
        if (CollUtil.isNotEmpty(conflictList)) {
            // 如果指定了排除ID，过滤掉自身
            for (ScheduleDO schedule : conflictList) {
                if (excludeId != null && schedule.getId().equals(excludeId)) {
                    continue;
                }
                throw exception(SCHEDULE_TIME_CONFLICT);
            }
        }
    }

    @Override
    public ScheduleDO getSchedule(Long id) {
        return scheduleMapper.selectById(id);
    }

    @Override
    public PageResult<ScheduleDO> getSchedulePage(SchedulePageReqVO pageReqVO) {
        return scheduleMapper.selectPage(pageReqVO);
    }

    @Override
    public List<ScheduleDO> getScheduleList(LocalDate startDate, LocalDate endDate) {
        return scheduleMapper.selectListByTimeRange(startDate.atStartOfDay(), endDate.plusDays(1).atStartOfDay());
    }

}
