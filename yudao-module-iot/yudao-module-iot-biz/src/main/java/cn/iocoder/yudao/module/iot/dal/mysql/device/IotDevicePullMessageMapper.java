package cn.iocoder.yudao.module.iot.dal.mysql.device;

import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePullMessageDO;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * IoT 设备待拉取消息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface IotDevicePullMessageMapper extends BaseMapperX<IotDevicePullMessageDO> {

    /**
     * 查询设备待拉取消息（仅 PENDING 状态）
     *
     * @param deviceId 设备 ID
     * @param tenantId 租户 ID
     * @param limit 限制数量
     * @return 待拉取消息列表
     */
    default List<IotDevicePullMessageDO> selectPendingMessagesByDeviceId(
            @Param("deviceId") Long deviceId,
            @Param("tenantId") Long tenantId,
            @Param("limit") Integer limit) {
        return selectList(new LambdaQueryWrapperX<IotDevicePullMessageDO>()
                .eq(IotDevicePullMessageDO::getDeviceId, deviceId)
                .eq(IotDevicePullMessageDO::getTenantId, tenantId)
                .eq(IotDevicePullMessageDO::getStatus, 0) // PENDING
                .orderByAsc(IotDevicePullMessageDO::getCreateTime)
                .last("LIMIT " + limit));
    }

    /**
     * 更新消息状态（乐观锁）
     *
     * @param id 消息 ID
     * @param oldStatus 旧状态
     * @param newStatus 新状态
     * @param updateTime 更新时间字段（pulledTime 或 confirmedTime）
     * @return 更新行数
     */
    default int updateStatusById(@Param("id") Long id,
                                   @Param("oldStatus") Integer oldStatus,
                                   @Param("newStatus") Integer newStatus,
                                   @Param("updateTime") LocalDateTime updateTime) {
        return update(null, new LambdaUpdateWrapper<IotDevicePullMessageDO>()
                .set(IotDevicePullMessageDO::getStatus, newStatus)
                .set(newStatus == 1, IotDevicePullMessageDO::getPulledTime, updateTime) // PULLED
                .set(newStatus == 2, IotDevicePullMessageDO::getConfirmedTime, updateTime) // CONFIRMED
                .eq(IotDevicePullMessageDO::getId, id)
                .eq(IotDevicePullMessageDO::getStatus, oldStatus));
    }

    /**
     * 查询超时的 PULLED 消息
     *
     * @param timeoutTime 超时时间（pulledTime < timeoutTime 的消息）
     * @return 超时消息列表
     */
    default List<IotDevicePullMessageDO> selectTimeoutPulledMessages(@Param("timeoutTime") LocalDateTime timeoutTime) {
        return selectList(new LambdaQueryWrapperX<IotDevicePullMessageDO>()
                .eq(IotDevicePullMessageDO::getStatus, 1) // PULLED
                .lt(IotDevicePullMessageDO::getPulledTime, timeoutTime));
    }

    /**
     * 批量将消息回退为 PENDING 并增加重试次数
     *
     * @param ids 消息 ID 列表
     * @return 更新行数
     */
    default int batchResetToPending(@Param("ids") List<Long> ids) {
        return update(null, new LambdaUpdateWrapper<IotDevicePullMessageDO>()
                .set(IotDevicePullMessageDO::getStatus, 0) // PENDING
                .setSql("retry_count = retry_count + 1")
                .in(IotDevicePullMessageDO::getId, ids));
    }

    /**
     * 批量标记消息为 EXPIRED
     *
     * @param ids 消息 ID 列表
     * @return 更新行数
     */
    default int batchMarkAsExpired(@Param("ids") List<Long> ids) {
        return update(null, new LambdaUpdateWrapper<IotDevicePullMessageDO>()
                .set(IotDevicePullMessageDO::getStatus, 3) // EXPIRED
                .in(IotDevicePullMessageDO::getId, ids));
    }

    /**
     * 删除指定时间前的已确认消息
     *
     * @param beforeTime 时间阈值
     * @return 删除行数
     */
    default int deleteConfirmedMessages(@Param("beforeTime") LocalDateTime beforeTime) {
        return delete(new LambdaQueryWrapperX<IotDevicePullMessageDO>()
                .eq(IotDevicePullMessageDO::getStatus, 2) // CONFIRMED
                .lt(IotDevicePullMessageDO::getConfirmedTime, beforeTime));
    }

    /**
     * 删除指定时间前的已过期消息
     *
     * @param beforeTime 时间阈值
     * @return 删除行数
     */
    default int deleteExpiredMessages(@Param("beforeTime") LocalDateTime beforeTime) {
        return delete(new LambdaQueryWrapperX<IotDevicePullMessageDO>()
                .eq(IotDevicePullMessageDO::getStatus, 3) // EXPIRED
                .lt(IotDevicePullMessageDO::getCreateTime, beforeTime));
    }

    /**
     * 标记过期消息
     *
     * @return 更新行数
     */
    default int markExpiredMessages() {
        return update(null, new LambdaUpdateWrapper<IotDevicePullMessageDO>()
                .set(IotDevicePullMessageDO::getStatus, 3) // EXPIRED
                .in(IotDevicePullMessageDO::getStatus, 0, 1) // PENDING 或 PULLED
                .lt(IotDevicePullMessageDO::getExpireTime, LocalDateTime.now()));
    }

}
