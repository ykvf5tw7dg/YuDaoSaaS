package cn.iocoder.yudao.module.iot.service.device.message;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.iot.core.enums.IotPullMessageStatusEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePullMessageDO;
import cn.iocoder.yudao.module.iot.dal.mysql.device.IotDevicePullMessageMapper;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.iot.enums.ErrorCodeConstants.*;

/**
 * IoT 设备待拉取消息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
@Slf4j
public class IotDevicePullMessageServiceImpl implements IotDevicePullMessageService {

    /**
     * 默认消息过期时间：7 天
     */
    private static final int DEFAULT_EXPIRE_DAYS = 7;

    /**
     * 默认最大重试次数：3 次
     */
    private static final int DEFAULT_MAX_RETRY_COUNT = 3;

    /**
     * 拉取超时时间：5 分钟
     */
    private static final int PULL_TIMEOUT_MINUTES = 5;

    /**
     * 历史消息保留时间：30 天
     */
    private static final int HISTORY_RETENTION_DAYS = 30;

    @Resource
    private IotDevicePullMessageMapper pullMessageMapper;

    @Resource
    private IotDeviceService deviceService;

    @Override
    public void savePullMessage(IotDeviceMessage message, IotDeviceDO device) {
        // 1. 构建离线消息对象
        IotDevicePullMessageDO pullMessage = IotDevicePullMessageDO.builder()
                .deviceId(device.getId())
                .tenantId(device.getTenantId())
                .messageId(message.getId())
                .method(message.getMethod())
                .messageContent(JsonUtils.toJsonString(message))
                .status(IotPullMessageStatusEnum.PENDING.getStatus())
                .retryCount(0)
                .maxRetryCount(DEFAULT_MAX_RETRY_COUNT)
                .expireTime(LocalDateTime.now().plusDays(DEFAULT_EXPIRE_DAYS))
                .build();

        // 2. 保存到数据库
        pullMessageMapper.insert(pullMessage);
        log.info("[savePullMessage][设备({}) 离线消息已保存，messageId({})]",
                device.getDeviceName(), message.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<IotDevicePullMessageDO> pullMessages(Long deviceId, Integer limit) {
        // 1. 校验设备存在
        IotDeviceDO device = deviceService.validateDeviceExists(deviceId);

        // 2. 查询待拉取消息（仅 PENDING 状态）
        List<IotDevicePullMessageDO> messages = pullMessageMapper.selectPendingMessagesByDeviceId(
                deviceId, device.getTenantId(), limit);

        if (CollUtil.isEmpty(messages)) {
            return new ArrayList<>();
        }

        // 3. 更新消息状态为 PULLED（使用乐观锁确保幂等性）
        LocalDateTime now = LocalDateTime.now();
        for (IotDevicePullMessageDO message : messages) {
            int updateCount = pullMessageMapper.updateStatusById(
                    message.getId(),
                    IotPullMessageStatusEnum.PENDING.getStatus(),
                    IotPullMessageStatusEnum.PULLED.getStatus(),
                    now);

            if (updateCount > 0) {
                message.setStatus(IotPullMessageStatusEnum.PULLED.getStatus());
                message.setPulledTime(now);
            }
        }

        log.info("[pullMessages][设备({}) 拉取消息数量: {}]", device.getDeviceName(), messages.size());
        return messages;
    }

    @Override
    public void confirmMessage(Long messageId, Long deviceId) {
        // 1. 查询消息
        IotDevicePullMessageDO message = pullMessageMapper.selectById(messageId);
        if (message == null) {
            throw exception(DEVICE_PULL_MESSAGE_NOT_EXISTS);
        }

        // 2. 校验设备权限
        if (!message.getDeviceId().equals(deviceId)) {
            throw exception(DEVICE_PULL_MESSAGE_NO_PERMISSION);
        }

        // 3. 校验消息状态
        if (IotPullMessageStatusEnum.CONFIRMED.getStatus().equals(message.getStatus())) {
            throw exception(DEVICE_PULL_MESSAGE_ALREADY_CONFIRMED);
        }
        if (IotPullMessageStatusEnum.EXPIRED.getStatus().equals(message.getStatus())) {
            throw exception(DEVICE_PULL_MESSAGE_EXPIRED);
        }

        // 4. 更新状态为 CONFIRMED（仅允许从 PULLED 状态确认）
        int updateCount = pullMessageMapper.updateStatusById(
                messageId,
                IotPullMessageStatusEnum.PULLED.getStatus(),
                IotPullMessageStatusEnum.CONFIRMED.getStatus(),
                LocalDateTime.now());

        if (updateCount == 0) {
            log.warn("[confirmMessage][消息({}) 确认失败，可能状态已变更]", messageId);
        } else {
            log.info("[confirmMessage][设备({}) 确认消息({})]", deviceId, messageId);
        }
    }

    @Override
    public int resetTimeoutPulledMessages() {
        // 1. 查询超时的 PULLED 消息（超过 5 分钟未确认）
        LocalDateTime timeoutTime = LocalDateTime.now().minusMinutes(PULL_TIMEOUT_MINUTES);
        List<IotDevicePullMessageDO> timeoutMessages = pullMessageMapper.selectTimeoutPulledMessages(timeoutTime);

        if (CollUtil.isEmpty(timeoutMessages)) {
            return 0;
        }

        // 2. 分组处理：未超过重试次数的回退为 PENDING，超过的标记为 EXPIRED
        List<Long> resetIds = new ArrayList<>();
        List<Long> expiredIds = new ArrayList<>();

        for (IotDevicePullMessageDO message : timeoutMessages) {
            if (message.getRetryCount() < message.getMaxRetryCount()) {
                resetIds.add(message.getId());
            } else {
                expiredIds.add(message.getId());
            }
        }

        int totalCount = 0;

        // 3. 批量回退为 PENDING
        if (CollUtil.isNotEmpty(resetIds)) {
            int resetCount = pullMessageMapper.batchResetToPending(resetIds);
            totalCount += resetCount;
            log.info("[resetTimeoutPulledMessages][回退超时消息为 PENDING，数量: {}]", resetCount);
        }

        // 4. 批量标记为 EXPIRED
        if (CollUtil.isNotEmpty(expiredIds)) {
            int expiredCount = pullMessageMapper.batchMarkAsExpired(expiredIds);
            totalCount += expiredCount;
            log.info("[resetTimeoutPulledMessages][标记超限消息为 EXPIRED，数量: {}]", expiredCount);
        }

        return totalCount;
    }

    @Override
    public int cleanExpiredMessages() {
        int totalCount = 0;

        // 1. 标记过期消息（expireTime < NOW() 且状态为 PENDING/PULLED）
        int markedCount = pullMessageMapper.markExpiredMessages();
        totalCount += markedCount;
        log.info("[cleanExpiredMessages][标记过期消息数量: {}]", markedCount);

        // 2. 删除历史已确认消息（confirmedTime < NOW() - 30天）
        LocalDateTime confirmedBeforeTime = LocalDateTime.now().minusDays(HISTORY_RETENTION_DAYS);
        int deletedConfirmedCount = pullMessageMapper.deleteConfirmedMessages(confirmedBeforeTime);
        totalCount += deletedConfirmedCount;
        log.info("[cleanExpiredMessages][删除历史已确认消息数量: {}]", deletedConfirmedCount);

        // 3. 删除历史已过期消息（createTime < NOW() - 30天）
        LocalDateTime expiredBeforeTime = LocalDateTime.now().minusDays(HISTORY_RETENTION_DAYS);
        int deletedExpiredCount = pullMessageMapper.deleteExpiredMessages(expiredBeforeTime);
        totalCount += deletedExpiredCount;
        log.info("[cleanExpiredMessages][删除历史已过期消息数量: {}]", deletedExpiredCount);

        return totalCount;
    }


    @Override
    public List<IotDevicePullMessageDO> getPullMessageList(Long deviceId, Integer status) {
        // 1. 校验设备存在
        IotDeviceDO device = deviceService.validateDeviceExists(deviceId);

        // 2. 查询离线消息列表
        return pullMessageMapper.selectList(
                new LambdaQueryWrapperX<IotDevicePullMessageDO>()
                        .eq(IotDevicePullMessageDO::getDeviceId, deviceId)
                        .eq(IotDevicePullMessageDO::getTenantId, device.getTenantId())
                        .eqIfPresent(IotDevicePullMessageDO::getStatus, status)
                        .orderByDesc(IotDevicePullMessageDO::getCreateTime));
    }


    @Override
    public void deletePullMessage(Long messageId, Long deviceId) {
        // 1. 查询消息
        IotDevicePullMessageDO message = pullMessageMapper.selectById(messageId);
        if (message == null) {
            throw exception(DEVICE_PULL_MESSAGE_NOT_EXISTS);
        }

        // 2. 校验设备权限
        if (!message.getDeviceId().equals(deviceId)) {
            throw exception(DEVICE_PULL_MESSAGE_NO_PERMISSION);
        }

        // 3. 删除消息
        pullMessageMapper.deleteById(messageId);
        log.info("[deletePullMessage][设备({}) 删除离线消息({})]", deviceId, messageId);
    }

}
