package cn.iocoder.yudao.module.fire.service.alarmlog;

import cn.iocoder.yudao.module.fire.service.devicecontact.DeviceContactNotifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import cn.iocoder.yudao.module.fire.controller.admin.alarmlog.vo.*;
import cn.iocoder.yudao.module.fire.dal.dataobject.alarmlog.AlarmlogDO;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;

import cn.iocoder.yudao.module.fire.dal.mysql.alarmlog.AlarmlogMapper;
import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.fire.enums.ErrorCodeConstants.*;

/**
 * 报警日志 Service 实现类
 *
 * @author albert
 */
@Deprecated
@Service
@Validated
@Slf4j
public class AlarmlogServiceImpl implements AlarmlogService {

    @Resource
    private AlarmlogMapper alarmlogMapper;

    @Resource
    private DeviceContactNotifyService deviceContactNotifyService;

    @Override
    public Long createAlarmlog(AlarmlogSaveReqVO createReqVO) {
        // 插入
        AlarmlogDO alarmlog = BeanUtils.toBean(createReqVO, AlarmlogDO.class);
        alarmlogMapper.insert(alarmlog);

        // 触发设备联系人通知（火警自动通知）
        if (alarmlog.getDeviceId() != null) {
            try {
                deviceContactNotifyService.notifyByDeviceId(alarmlog.getDeviceId(),
                        alarmlog.getDeviceName(), alarmlog.getAlarmTypeName());
            } catch (Exception e) {
                log.error("[createAlarmlog][触发联系人通知失败 deviceId={}]", alarmlog.getDeviceId(), e);
            }
        }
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
