package cn.iocoder.yudao.module.iot.job.ota;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.quartz.core.handler.JobHandler;
import cn.iocoder.yudao.framework.tenant.core.job.TenantJob;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceStateEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.ota.IotOtaFirmwareDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.ota.IotOtaTaskRecordDO;
import cn.iocoder.yudao.module.iot.enums.ota.IotOtaTaskRecordStatusEnum;
import cn.iocoder.yudao.module.iot.service.config.IotConfigService;
import cn.iocoder.yudao.module.iot.service.device.IotDeviceService;
import cn.iocoder.yudao.module.iot.service.device.message.IotDevicePullMessageService;
import cn.iocoder.yudao.module.iot.service.ota.IotOtaFirmwareService;
import cn.iocoder.yudao.module.iot.service.ota.IotOtaTaskRecordService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * IoT OTA 升级推送 Job：查询待推送的 OTA 升级记录，并推送给设备
 * <p>
 * 支持两种推送模式：
 * 1. PUSH 模式：设备在线时直接推送升级指令
 * 2. PULL 模式：设备离线时保存到离线消息表，设备上线后主动拉取
 *
 * @author 芋道源码
 */
@Component
@Slf4j
public class IotOtaUpgradeJob implements JobHandler {

    @Resource
    private IotOtaTaskRecordService otaTaskRecordService;
    @Resource
    private IotOtaFirmwareService otaFirmwareService;
    @Resource
    private IotDeviceService deviceService;
    @Resource
    private IotDevicePullMessageService pullMessageService;
    @Resource
    private IotConfigService configService;

    @Override
    @TenantJob
    public String execute(String param) throws Exception {
        // 1. 查询待推送的 OTA 升级记录
        List<IotOtaTaskRecordDO> records = otaTaskRecordService.getOtaRecordListByStatus(
                IotOtaTaskRecordStatusEnum.PENDING.getStatus());
        if (CollUtil.isEmpty(records)) {
            return null;
        }

        // ========== 优化：批量查询设备，避免 N+1 查询 ==========
        // 2. 获取配置：是否允许离线推送
        boolean allowOfflinePush = configService.isAllowOtaOfflinePush();
        
        // 3. 收集所有设备 ID 并批量查询
        List<Long> deviceIds = CollUtil.map(records, IotOtaTaskRecordDO::getDeviceId, true);
        List<IotDeviceDO> devices = deviceService.getDeviceList(deviceIds);
        
        // 4. 构建设备 Map（根据配置决定是否包含离线设备）
        Map<Long, IotDeviceDO> deviceMap = new HashMap<>();
        for (IotDeviceDO device : devices) {
            if (device != null) {
                // 如果允许离线推送，则包含所有设备；否则只包含在线设备
                if (allowOfflinePush || !IotDeviceStateEnum.isNotOnline(device.getState())) {
                    deviceMap.put(device.getId(), device);
                }
            }
        }
        
        // 如果没有可推送的设备，直接返回
        if (deviceMap.isEmpty()) {
            return allowOfflinePush ? "无设备需要推送升级任务" : "无在线设备需要推送升级任务";
        }

        // ========== 处理阶段：推送升级任务（支持 PUSH 和 PULL 模式） ==========
        // 4. 遍历推送记录
        int pushSuccessCount = 0;    // PUSH 模式成功计数
        int pullSuccessCount = 0;    // PULL 模式成功计数（离线消息）
        int failureCount = 0;        // 失败计数
        int skippedCount = 0;        // 跳过计数（设备不存在或离线且不允许离线推送）
        Map<Long, IotOtaFirmwareDO> otaFirmwares = new HashMap<>();
        
        for (IotOtaTaskRecordDO record : records) {
            try {
                // 4.1 从 Map 中获取设备
                IotDeviceDO device = deviceMap.get(record.getDeviceId());
                if (device == null) {
                    skippedCount++;
                    continue; // 设备不存在或离线（且不允许离线推送）
                }
                
                // 4.2 获取 OTA 固件信息（使用缓存避免重复查询）
                IotOtaFirmwareDO firmware = otaFirmwares.get(record.getFirmwareId());
                if (firmware == null) {
                    firmware = otaFirmwareService.getOtaFirmware(record.getFirmwareId());
                    otaFirmwares.put(record.getFirmwareId(), firmware);
                }
                
                // 4.3 判断设备状态，选择推送模式
                boolean isOnline = !IotDeviceStateEnum.isNotOnline(device.getState());
                
                if (isOnline) {
                    // PUSH 模式：设备在线，直接推送
                    boolean result = otaTaskRecordService.pushOtaTaskRecord(record, firmware, device);
                    if (result) {
                        pushSuccessCount++;
                        log.info("[execute][PUSH 模式] 设备({}) OTA 升级任务({}) 推送成功", 
                                device.getDeviceName(), record.getId());
                    } else {
                        failureCount++;
                    }
                } else if (allowOfflinePush) {
                    // PULL 模式：设备离线，保存到离线消息表
                    IotDeviceMessage otaMessage = buildOtaUpgradeMessage(record, firmware, device);
                    pullMessageService.savePullMessage(otaMessage, device);
                    pullSuccessCount++;
                    log.info("[execute][PULL 模式] 设备({}) OTA 升级任务({}) 已保存到离线消息表", 
                            device.getDeviceName(), record.getId());
                    
                    // 注意：离线消息的状态更新由设备上线后拉取消息时处理
                    // 这里不需要手动更新状态，因为消息已保存到离线消息表
                }
            } catch (Exception e) {
                failureCount++;
                log.error("[execute][推送 OTA 升级任务({})发生异常]", record.getId(), e);
            }
        }
        
        // 5. 返回执行结果
        if (allowOfflinePush) {
            return StrUtil.format("升级任务推送完成 - PUSH 成功：{} 条，PULL 成功（离线）：{} 条，失败：{} 条，跳过：{} 条", 
                    pushSuccessCount, pullSuccessCount, failureCount, skippedCount);
        } else {
            return StrUtil.format("升级任务推送完成 - 成功：{} 条，失败：{} 条，跳过（离线）：{} 条", 
                    pushSuccessCount, failureCount, skippedCount);
        }
    }

    /**
     * 构建 OTA 升级消息
     * <p>
     * 用于离线消息场景，构造与在线推送相同格式的升级指令
     *
     * @param record   OTA 任务记录
     * @param firmware OTA 固件信息
     * @param device   设备信息
     * @return OTA 升级消息
     */
    private IotDeviceMessage buildOtaUpgradeMessage(IotOtaTaskRecordDO record, 
                                                     IotOtaFirmwareDO firmware, 
                                                     IotDeviceDO device) {
        // 使用与 pushOtaTaskRecord 相同的消息构建方式
        return IotDeviceMessage.buildOtaUpgrade(
                firmware.getVersion(), 
                firmware.getFileUrl(), 
                firmware.getFileSize(),
                firmware.getFileDigestAlgorithm(), 
                firmware.getFileDigestValue());
    }

}
