package cn.iocoder.yudao.module.fire.service.alarmlog;

import cn.hutool.core.collection.CollUtil;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.alarmlog.AlarmlogMapper;
import cn.iocoder.yudao.module.fire.framework.sse.AlarmlogCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertList;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.diffList;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 报警日志 Service 实现类
 *
 * @author albert
 */
@Service
@Validated
public class AlarmlogServiceImpl implements AlarmlogService {

    @Resource
    private AlarmlogMapper alarmlogMapper;

    @Resource
    private ApplicationEventPublisher applicationEventPublisher;

    @Override
    public Long createAlarmlog(AlarmlogSaveReqVO createReqVO) {
        // 插入
        AlarmlogDO alarmlog = BeanUtils.toBean(createReqVO, AlarmlogDO.class);
        alarmlogMapper.insert(alarmlog);
        // 发布报警新建事件（由 AlarmlogSseEventListener 异步推送 SSE，不影响主流程）
        applicationEventPublisher.publishEvent(new AlarmlogCreatedEvent(this, alarmlog));

        // 返回
        return alarmlog.getId();
    }

    @Override
    public void updateAlarmlog(AlarmlogSaveReqVO updateReqVO) {
        // 校验存在
        validateAlarmlogExists(updateReqVO.getId());
        // 更新
        AlarmlogDO updateObj = BeanUtils.toBean(updateReqVO, AlarmlogDO.class);
        alarmlogMapper.updateById(updateObj);
    }

    @Override
    public void deleteAlarmlog(Long id) {
        // 校验存在
        validateAlarmlogExists(id);
        // 删除
        alarmlogMapper.deleteById(id);
    }

    @Override
        public void deleteAlarmlogListByIds(List<Long> ids) {
        // 删除
        alarmlogMapper.deleteByIds(ids);
        }


    private void validateAlarmlogExists(Long id) {
        if (alarmlogMapper.selectById(id) == null) {
            throw exception(ALARMLOG_NOT_EXISTS);
        }
    }

    @Override
    public AlarmlogDO getAlarmlog(Long id) {
        return alarmlogMapper.selectById(id);
    }

    @Override
    public PageResult<AlarmlogDO> getAlarmlogPage(AlarmlogPageReqVO pageReqVO) {
        return alarmlogMapper.selectPage(pageReqVO);
    }

}