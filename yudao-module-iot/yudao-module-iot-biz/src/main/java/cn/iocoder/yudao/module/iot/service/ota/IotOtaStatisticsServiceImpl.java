package cn.iocoder.yudao.module.iot.service.ota;

import cn.iocoder.yudao.module.iot.controller.admin.ota.vo.task.IotOtaTaskStatisticsRespVO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDevicePullMessageDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.ota.IotOtaTaskRecordDO;
import cn.iocoder.yudao.module.iot.dal.mysql.device.IotDeviceMapper;
import cn.iocoder.yudao.module.iot.dal.mysql.device.IotDevicePullMessageMapper;
import cn.iocoder.yudao.module.iot.dal.mysql.ota.IotOtaTaskRecordMapper;
import cn.iocoder.yudao.module.iot.enums.ota.IotOtaTaskRecordStatusEnum;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceStateEnum;
import cn.iocoder.yudao.module.iot.core.enums.IotPullMessageStatusEnum;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * OTA 统计 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Slf4j
public class IotOtaStatisticsServiceImpl {

    @Resource
    private IotOtaTaskRecordMapper otaTaskRecordMapper;
    @Resource
    private IotDeviceMapper deviceMapper;
    @Resource
    private IotDevicePullMessageMapper pullMessageMapper;

    /**
     * 获取 OTA 任务统计信息
     *
     * @param startTime 开始时间（可选）
     * @param endTime   结束时间（可选）
     * @return 统计信息
     */
    public IotOtaTaskStatisticsRespVO getOtaTaskStatistics(LocalDateTime startTime, LocalDateTime endTime) {
        IotOtaTaskStatisticsRespVO result = new IotOtaTaskStatisticsRespVO();

        // ========== PUSH 模式统计 ==========
        // 统计 PUSHED_ONLINE 状态的任务记录
        Long pushOnlineTotalCount = otaTaskRecordMapper.selectCount(
                "status", IotOtaTaskRecordStatusEnum.PUSHED_ONLINE.getStatus());
        result.setPushOnlineTotalCount(pushOnlineTotalCount != null ? pushOnlineTotalCount : 0L);

        // 统计 PUSHED_ONLINE 且最终成功的任务记录
        // 这里简化处理：统计从 PUSHED_ONLINE 到 SUCCESS 的记录
        Long pushOnlineSuccessCount = otaTaskRecordMapper.selectCount(
                "status", IotOtaTaskRecordStatusEnum.SUCCESS.getStatus());
        result.setPushOnlineSuccessCount(pushOnlineSuccessCount != null ? pushOnlineSuccessCount : 0L);

        // 计算 PUSH 成功率
        if (result.getPushOnlineTotalCount() > 0) {
            BigDecimal rate = BigDecimal.valueOf(result.getPushOnlineSuccessCount())
                    .divide(BigDecimal.valueOf(result.getPushOnlineTotalCount()), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            result.setPushSuccessRate(rate);
        } else {
            result.setPushSuccessRate(BigDecimal.ZERO);
        }

        // ========== PULL 模式统计 ==========
        // 统计离线消息总数（OTA 相关的离线消息）
        Long pullOfflineCount = pullMessageMapper.selectCount(
                "status", IotPullMessageStatusEnum.PENDING.getStatus());
        result.setPullOfflineCount(pullOfflineCount != null ? pullOfflineCount : 0L);

        // 统计已送达的离线消息（已被拉取）
        Long pullDeliveredCount = pullMessageMapper.selectCount(
                "status", IotPullMessageStatusEnum.PULLED.getStatus());
        result.setPullDeliveredCount(pullDeliveredCount != null ? pullDeliveredCount : 0L);

        // TODO 今日新增暂时设为 0（可后续通过添加 Mapper 方法优化）
        result.setPullTodayCount(0L);

        // ========== 设备统计 ==========
        // 统计总设备数
        Long totalDeviceCount = deviceMapper.selectCount();
        result.setTotalDeviceCount(totalDeviceCount != null ? totalDeviceCount : 0L);

        // 统计在线设备数
        Long onlineDeviceCount = deviceMapper.selectCount(
                "state", IotDeviceStateEnum.ONLINE.getState());
        result.setOnlineDeviceCount(onlineDeviceCount != null ? onlineDeviceCount : 0L);

        // 计算离线设备数
        Long offlineDeviceCount = result.getTotalDeviceCount() - result.getOnlineDeviceCount();
        result.setOfflineDeviceCount(offlineDeviceCount);

        // 计算离线设备比例
        if (result.getTotalDeviceCount() > 0) {
            BigDecimal rate = BigDecimal.valueOf(result.getOfflineDeviceCount())
                    .divide(BigDecimal.valueOf(result.getTotalDeviceCount()), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            result.setOfflineRate(rate);
        } else {
            result.setOfflineRate(BigDecimal.ZERO);
        }

        // ========== 任务完成率 ==========
        // 统计总任务数（所有状态）
        Long totalTaskCount = otaTaskRecordMapper.selectCount();
        result.setTotalTaskCount(totalTaskCount != null ? totalTaskCount : 0L);

        // 统计已完成任务数（SUCCESS + FAILURE）
        Long successCount = otaTaskRecordMapper.selectCount(
                "status", IotOtaTaskRecordStatusEnum.SUCCESS.getStatus());
        Long failureCount = otaTaskRecordMapper.selectCount(
                "status", IotOtaTaskRecordStatusEnum.FAILURE.getStatus());
        Long completedTaskCount = (successCount != null ? successCount : 0L) +
                                   (failureCount != null ? failureCount : 0L);
        result.setCompletedTaskCount(completedTaskCount);

        // 计算任务完成率
        if (result.getTotalTaskCount() > 0) {
            BigDecimal rate = BigDecimal.valueOf(result.getCompletedTaskCount())
                    .divide(BigDecimal.valueOf(result.getTotalTaskCount()), 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            result.setCompletionRate(rate);
        } else {
            result.setCompletionRate(BigDecimal.ZERO);
        }

        return result;
    }

}
