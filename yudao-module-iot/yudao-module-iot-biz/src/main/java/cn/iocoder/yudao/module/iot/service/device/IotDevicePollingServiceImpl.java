package cn.iocoder.yudao.module.iot.service.device;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.HexUtil;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceMessageMethodEnum;
import cn.iocoder.yudao.module.iot.core.enums.IotDeviceStateEnum;
import cn.iocoder.yudao.module.iot.core.mq.message.IotDeviceMessage;
import cn.iocoder.yudao.module.iot.core.mq.producer.IotDeviceMessageProducer;
import cn.iocoder.yudao.module.iot.core.util.ModbusUtils;
import cn.iocoder.yudao.module.iot.core.util.ModbusTcpUtils;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.product.IotProductDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.IotThingModelDO;
import cn.iocoder.yudao.module.iot.dal.dataobject.thingmodel.model.ThingModelProperty;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotModbusCollectionModeEnum;
import cn.iocoder.yudao.module.iot.enums.thingmodel.IotThingModelTypeEnum;
import cn.iocoder.yudao.module.iot.framework.job.core.IotSchedulerManager;
import cn.iocoder.yudao.module.iot.service.product.IotProductService;
import cn.iocoder.yudao.module.iot.service.thingmodel.IotThingModelService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * IoT 设备轮询 Service 实现类
 *
 * @author 芋道源码
 */
@Slf4j
@Service
public class IotDevicePollingServiceImpl implements IotDevicePollingService {

    @Resource
    private IotSchedulerManager iotSchedulerManager;
    @Resource
    private IotDeviceService deviceService;
    @Resource
    private IotProductService productService;
    @Resource
    private IotThingModelService thingModelService;
    @Resource
    private IotDeviceMessageProducer deviceMessageProducer;
    @Resource
    private IotServerIdBuilder serverIdBuilder;
    @Resource
    private cn.iocoder.yudao.module.iot.service.device.property.IotDevicePropertyService devicePropertyService;
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /**
     * Modbus TCP 事务ID映射表
     * key: deviceId_transactionId (例如: "123_456")
     * value: requestId (用于查找物模型属性)
     */
    private final Map<String, String> transactionIdToRequestIdMap = new ConcurrentHashMap<>();


     /* Modbus 命令间隔时间（毫秒）
     * 避免连续发送命令造成设备响应冲突
     * 默认 500ms
     */
    @Value("${iot.modbus.command-interval:500}")
    private int modbusCommandInterval;

    /**
     * 监听设备状态变更事件，自动启停轮询任务
     *
     * @param event 设备状态变更事件
     */
    @EventListener
    @Async // 异步处理，避免阻塞主流程
    public void handleDeviceStateChanged(cn.iocoder.yudao.module.iot.service.device.event.IotDeviceStateChangedEvent event) {
        Integer newState = event.getNewState();
        Long deviceId = event.getDeviceId();
        IotDeviceDO device = event.getDevice();

        if (java.util.Objects.equals(newState, IotDeviceStateEnum.ONLINE.getState())) {
            // 设备上线 → 启动轮询任务
            try {
                startDevicePolling(deviceId);
                log.info("[handleDeviceStateChanged][设备上线，启动轮询任务] deviceId={}, deviceName={}",
                        deviceId, device.getDeviceName());
            } catch (Exception e) {
                log.error("[handleDeviceStateChanged][启动轮询任务失败] deviceId={}, deviceName={}",
                        deviceId, device.getDeviceName(), e);
            }
        } else if (java.util.Objects.equals(newState, IotDeviceStateEnum.OFFLINE.getState())) {
            // 设备离线 → 停止轮询任务
            try {
                stopDevicePolling(deviceId);
                log.info("[handleDeviceStateChanged][设备离线，停止轮询任务] deviceId={}, deviceName={}",
                        deviceId, device.getDeviceName());
            } catch (Exception e) {
                log.error("[handleDeviceStateChanged][停止轮询任务失败] deviceId={}, deviceName={}",
                        deviceId, device.getDeviceName(), e);
            }
        }
    }


    @Override
    public void startDevicePolling(Long deviceId) {
        try {
            IotDeviceDO device = deviceService.getDeviceFromCache(deviceId);
            if (device == null) {
                log.warn("[startDevicePolling][设备不存在] deviceId: {}", deviceId);
                return;
            }

            // 获取产品信息
            IotProductDO product = productService.getProductFromCache(device.getProductId());
            if (product == null) {
                log.warn("[startDevicePolling][产品不存在] deviceId: {}, productId: {}", deviceId, device.getProductId());
                return;
            }

            // 先停止所有该设备的轮询任务（清理旧任务）
            stopDevicePolling(deviceId);

            // 获取物模型属性，为每个属性创建独立的调度任务
            List<IotThingModelDO> thingModels = thingModelService.getThingModelListByProductId(product.getId());
            List<ThingModelProperty> pollingProperties = thingModels.stream()
                    .filter(model -> IotThingModelTypeEnum.PROPERTY.getType().equals(model.getType()))
                    .map(IotThingModelDO::getProperty)
                    .filter(property -> property != null
                            && property.getModbusConfig() != null
                            && isPollingMode(property.getModbusConfig())
                            && property.getModbusConfig().getPollingInterval() != null
                            && property.getModbusConfig().getPollingInterval() > 0)
                    .toList();

            if (CollUtil.isEmpty(pollingProperties)) {
                log.debug("[startDevicePolling][设备无需轮询的属性] deviceId: {}", deviceId);
                return;
            }

            // 为每个属性创建独立的调度任务
            int taskCount = 0;
            for (IotThingModelDO thingModel : thingModels) {
                if (!IotThingModelTypeEnum.PROPERTY.getType().equals(thingModel.getType())) {
                    continue;
                }

                ThingModelProperty property = thingModel.getProperty();
                if (property == null || property.getModbusConfig() == null
                        || !isPollingMode(property.getModbusConfig())
                        || property.getModbusConfig().getPollingInterval() == null
                        || property.getModbusConfig().getPollingInterval() <= 0) {
                    continue;
                }

                Integer pollingInterval = property.getModbusConfig().getPollingInterval();

                // 使用物模型创建时间的秒数作为起始偏移，自动错开时间
                int startOffset = (int) (thingModel.getCreateTime().getSecond() % pollingInterval);

                // 构建 CRON 表达式：每 N 秒执行一次，从 startOffset 秒开始
                // 例如："3/15 * * * * ?" 表示从第3秒开始，每15秒执行一次（03, 18, 33, 48...）
                String cronExpression = String.format("%d/%d * * * * ?", startOffset, pollingInterval);

                // 创建任务数据
                Map<String, Object> jobDataMap = new HashMap<>();
                jobDataMap.put("deviceId", deviceId);
                jobDataMap.put("propertyIdentifier", property.getIdentifier()); // 保存属性标识符
                jobDataMap.put("tenantId", device.getTenantId());

                // 任务名称：设备ID_属性标识符
                String jobName = String.format("device_polling_%d_%s", deviceId, property.getIdentifier());

                // 调试：打印 JobDataMap 内容
                log.info("[startDevicePolling][准备创建任务] jobName: {}, JobDataMap: deviceId={}, propertyIdentifier={}, tenantId={}",
                        jobName, jobDataMap.get("deviceId"), jobDataMap.get("propertyIdentifier"), jobDataMap.get("tenantId"));

                iotSchedulerManager.addOrUpdateJob(DevicePollingJob.class, jobName, cronExpression, jobDataMap);
                taskCount++;

                log.info("[startDevicePolling][创建属性轮询任务成功] deviceId: {}, property: {}, interval: {}秒, startOffset: {}秒, CRON: {}, jobName: {}",
                        deviceId, property.getIdentifier(), pollingInterval, startOffset, cronExpression, jobName);
            }

            log.info("[startDevicePolling][启动设备轮询成功] deviceId: {}, tenantId: {}, 属性数: {}, 任务数: {}",
                    deviceId, device.getTenantId(), pollingProperties.size(), taskCount);
        } catch (Exception e) {
            log.error("[startDevicePolling][启动设备轮询失败] deviceId: {}", deviceId, e);
        }
    }

    @Override
    public void stopDevicePolling(Long deviceId) {
        try {
            int deletedCount = 0;
            
            // 使用 Quartz API 直接查询所有匹配的任务,而不依赖数据库中的物模型
            // 这样即使物模型被删除,也能正确清理对应的轮询任务
            String jobPrefix = "device_polling_" + deviceId;
            
            try {
                List<String> jobNames = iotSchedulerManager.getJobNamesByPrefix(jobPrefix);
                
                for (String jobName : jobNames) {
                    try {
                        iotSchedulerManager.deleteJob(jobName);
                        deletedCount++;
                        log.info("[stopDevicePolling][删除轮询任务成功] jobName: {}", jobName);
                    } catch (Exception e) {
                        log.warn("[stopDevicePolling][删除任务失败] jobName: {}", jobName, e);
                    }
                }
                
                log.info("[stopDevicePolling][停止设备轮询成功] deviceId: {}, 删除任务数: {}", deviceId, deletedCount);
            } catch (Exception e) {
                log.error("[stopDevicePolling][查询任务失败] deviceId: {}", deviceId, e);
            }
            
        } catch (Exception e) {
            log.error("[stopDevicePolling][停止设备轮询失败] deviceId: {}", deviceId, e);
        }
    }

    @Override
    public void updateDevicePollingInterval(Long deviceId, Integer pollingInterval) {
        try {
            // 重新启动任务即可（会自动更新CRON表达式）
            startDevicePolling(deviceId);
            log.info("[updateDevicePollingInterval][更新设备轮询间隔成功] deviceId: {}, interval: {}秒", deviceId, pollingInterval);
        } catch (Exception e) {
            log.error("[updateDevicePollingInterval][更新设备轮询间隔失败] deviceId: {}", deviceId, e);
        }
    }

    @Override
    public void pollDevice(Long deviceId) {
        pollDevice(deviceId, null); // 轮询所有属性
    }

    /**
     * 轮询设备属性（支持单个属性和所有属性）
     *
     * @param deviceId 设备ID
     * @param propertyIdentifier 属性标识符，为null时轮询所有属性
     */
    @Override
    public void pollDevice(Long deviceId, String propertyIdentifier) {
        try {
            // 1. 获取设备信息(优先从缓存获取,减少数据库查询)
            IotDeviceDO device = deviceService.getDeviceFromCache(deviceId);
            if (device == null) {
                log.warn("[pollDevice][设备不存在] deviceId: {}", deviceId);
                return;
            }

            // 2. 检查设备状态
            if (!IotDeviceStateEnum.isOnline(device.getState())) {
                log.debug("[pollDevice][设备离线，跳过轮询] deviceId: {}, deviceName: {}", deviceId, device.getDeviceName());
                return;
            }

            // 3. 获取产品信息(优先从缓存获取)
            IotProductDO product = productService.getProductFromCache(device.getProductId());
            if (product == null) {
                log.warn("[pollDevice][产品不存在] deviceId: {}, productId: {}", deviceId, device.getProductId());
                return;
            }

            // 4. 获取物模型属性
            List<IotThingModelDO> thingModels = thingModelService.getThingModelListByProductId(product.getId());
            List<ThingModelProperty> modbusProperties = thingModels.stream()
                    .filter(model -> IotThingModelTypeEnum.PROPERTY.getType().equals(model.getType()))
                    .map(IotThingModelDO::getProperty)
                    .filter(property -> property != null
                            && property.getModbusConfig() != null
                            && isPollingMode(property.getModbusConfig())
                            && shouldPollProperty(property)
                            && (propertyIdentifier == null || propertyIdentifier.equals(property.getIdentifier()))) // 支持单个属性过滤
                    .toList();

            if (CollUtil.isEmpty(modbusProperties)) {
                log.debug("[pollDevice][设备无可轮询属性] deviceId: {}, deviceName: {}, propertyIdentifier: {}",
                        deviceId, device.getDeviceName(), propertyIdentifier);
                return;
            }

            log.info("[pollDevice][开始轮询设备] deviceId: {}, deviceName: {}, 属性数: {}, propertyIdentifier: {}",
                    deviceId, device.getDeviceName(), modbusProperties.size(), propertyIdentifier);

            // 5. 发送轮询命令（单个属性无需延迟）
            for (ThingModelProperty property : modbusProperties) {
                ThingModelProperty.ModbusConfig config = property.getModbusConfig();

                log.info("[pollDevice][处理属性] device: {}, property: {}, identifier: {}, config: {}",
                        device.getDeviceName(), property.getName(), property.getIdentifier(), config);

                try {
                    // 生成 Modbus 命令（根据协议类型选择 RTU 或 TCP）
                    int functionCode = config.getFunctionCode() != null ? config.getFunctionCode() : 0x03;
                    int registerCount = config.getRegisterCount() != null ? config.getRegisterCount() : 1;
                    
                    ModbusUtils.ModbusCommand command;
                    String protocolType = getModbusProtocolType(product);
                    
                    if ("MODBUS_TCP".equalsIgnoreCase(protocolType)) {
                        // Modbus TCP: 生成事务ID并建立映射
                        String requestId = cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils.generateMessageId();
                        int transactionId = generateAndMapTransactionId(device.getId(), requestId);
                        
                        command = ModbusTcpUtils.generateTcpReadCommand(
                                transactionId,
                                product.getModbusSlaveId(),
                                functionCode,
                                config.getRegisterAddress(),
                                registerCount
                        );
                        
                        log.debug("[pollDevice][Modbus TCP] 设备: {}, 属性: {}, 事务ID: {}, requestId: {}",
                                device.getDeviceName(), property.getIdentifier(), transactionId, requestId);
                    } else {
                        // Modbus RTU: 使用现有逻辑
                        boolean bigEndian = config.getByteOrder() == null || config.getByteOrder() == 1;
                        command = ModbusUtils.generateReadCommand(
                                product.getModbusSlaveId(),
                                functionCode,
                                config.getRegisterAddress(),
                                registerCount,
                                bigEndian
                        );
                    }

                    // 发送命令到设备
                    sendModbusCommandToDevice(device, product, command, property.getIdentifier(), config);

                    log.info("[pollDevice][发送命令成功] device: {}, property: {}, command: {}",
                            device.getDeviceName(), property.getIdentifier(), command.getFullFrame());
                } catch (Exception e) {
                    log.error("[pollDevice][发送命令失败] device: {}, property: {}",
                            device.getDeviceName(), property.getIdentifier(), e);
                }
            }

        } catch (Exception e) {
            log.error("[pollDevice][轮询设备异常] deviceId: {}, propertyIdentifier: {}", deviceId, propertyIdentifier, e);
        }
    }

    /**
     * 判断是否为定时轮询模式
     */
    private boolean isPollingMode(ThingModelProperty.ModbusConfig config) {
        if (config == null) {
            return false;
        }
        Integer collectionMode = config.getCollectionMode();
        return collectionMode == null || IotModbusCollectionModeEnum.POLLING.getMode().equals(collectionMode);
    }

    /**
     * 判断属性是否应该轮询（检查基本配置）
     */
    private boolean shouldPollProperty(ThingModelProperty property) {
        if (property == null || property.getModbusConfig() == null) {
            return false;
        }

        ThingModelProperty.ModbusConfig config = property.getModbusConfig();
        Integer pollingInterval = config.getPollingInterval();

        // 如果没有设置采集频率或者为0，则不轮询
        if (pollingInterval == null || pollingInterval <= 0) {
            return false;
        }

        return true; // 由独立的调度任务控制频率
    }

    /**
     * 发送 Modbus 命令到设备
     */
    private void sendModbusCommandToDevice(IotDeviceDO device, IotProductDO product,
                                           ModbusUtils.ModbusCommand command, String propertyIdentifier,
                                           ThingModelProperty.ModbusConfig config) {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("hexCommand", command.getFullFrame());
            params.put("registerAddress", command.getDataFrame()[3] & 0xFF);
            params.put("propertyIdentifier", propertyIdentifier);

            String requestId = cn.iocoder.yudao.module.iot.core.util.IotDeviceMessageUtils.generateMessageId();
            IotDeviceMessage message = IotDeviceMessage.requestOf(requestId, "modbus.poll", params);
            message.setDeviceId(device.getId());
            message.setTenantId(device.getTenantId());
            message.setReportTime(LocalDateTime.now());

            // 设置 serverId（从设备实际连接的网关获取）
            // 注释掉：使用 IotServerIdBuilder 会返回固定的 serverId 或 null
            // String serverId = serverIdBuilder.buildServerId(device);
            // 改用：从 Redis 获取设备实际连接的 serverId
            String serverId = devicePropertyService.getDeviceServerId(device.getId());
            message.setServerId(serverId);

            // 发送消息到网关
            deviceMessageProducer.sendDeviceMessageToGateway(serverId, message);

            log.info("[sendModbusCommandToDevice][发送命令] device: {}, property: {}, command: {}, serverId: {}",
                    device.getDeviceName(), propertyIdentifier, command.getFullFrame(), serverId);

        } catch (Exception e) {
            log.error("[sendModbusCommandToDevice][发送命令异常] device: {}, property: {}",
                    device.getDeviceName(), propertyIdentifier, e);
        }
    }



    /**
     * 设备轮询 Job（由 Quartz 调度）
     * 支持单个属性的独立调度
     */
    public static class DevicePollingJob implements Job {
        @Override
        public void execute(JobExecutionContext context) {
            Long deviceId = null;
            Long tenantId = null;
            String propertyIdentifier = null;
            try {
                JobDataMap dataMap = context.getJobDetail().getJobDataMap();
                // 从 JobDataMap 获取参数（注意：需要转换类型）
                deviceId = (Long) dataMap.get("deviceId");
                tenantId = (Long) dataMap.get("tenantId");
                propertyIdentifier = (String) dataMap.get("propertyIdentifier"); // 可为 null（轮询所有属性）

                // 调试：打印任务名称和参数
                String jobName = context.getJobDetail().getKey().getName();
                log.info("[DevicePollingJob][执行任务] jobName: {}, deviceId: {}, tenantId: {}, propertyIdentifier: {}",
                        jobName, deviceId, tenantId, propertyIdentifier);

                // 从 Scheduler Context 获取 Spring ApplicationContext
                org.springframework.context.ApplicationContext applicationContext =
                    (org.springframework.context.ApplicationContext) context.getScheduler().getContext().get("applicationContext");

                if (applicationContext == null) {
                    log.error("[DevicePollingJob][ApplicationContext 为 null，无法执行轮询任务] deviceId: {}, tenantId: {}", deviceId, tenantId);
                    return;
                }

                if (deviceId == null || tenantId == null) {
                    log.error("[DevicePollingJob][参数缺失] deviceId: {}, tenantId: {}", deviceId, tenantId);
                    return;
                }

                // 设置租户上下文
                cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder.setTenantId(tenantId);

                try {
                    // 从 Spring 容器获取 Service（使用接口类型）
                    IotDevicePollingService pollingService = applicationContext.getBean(IotDevicePollingService.class);
                    // 调用支持单个属性的轮询方法
                    pollingService.pollDevice(deviceId, propertyIdentifier);
                } finally {
                    // 清理租户上下文
                    cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder.clear();
                }
            } catch (Exception e) {
                log.error("[DevicePollingJob][执行设备轮询任务异常] deviceId: {}, tenantId: {}, propertyIdentifier: {}",
                        deviceId, tenantId, propertyIdentifier, e);
            }
        }
    }

    // ==================== Modbus TCP 辅助方法 ====================

    /**
     * 获取 Modbus 协议类型
     *
     * @param product 产品信息
     * @return 协议类型（MODBUS_RTU 或 MODBUS_TCP），默认 MODBUS_RTU
     */
    private String getModbusProtocolType(IotProductDO product) {
        if (product == null || product.getProtocolType() == null) {
            return "MODBUS_RTU"; // 默认使用 RTU
        }
        return product.getProtocolType();
    }

    /**
     * 生成 Modbus TCP 事务ID 并建立映射关系
     *
     * @param deviceId  设备ID
     * @param requestId 请求ID (用于匹配物模型属性)
     * @return 事务ID
     */
    private int generateAndMapTransactionId(Long deviceId, String requestId) {
        // 1. 生成事务ID（设备级别递增）
        String key = "modbus:tcp:transaction:" + deviceId;
        Long transactionId = stringRedisTemplate.opsForValue().increment(key);
        if (transactionId == null || transactionId > 65535) {
            stringRedisTemplate.opsForValue().set(key, "1");
            transactionId = 1L;
        }

        // 2. 建立映射关系：transactionId -> requestId
        String mapKey = deviceId + "_" + transactionId;
        transactionIdToRequestIdMap.put(mapKey, requestId);

        // 3. 设置过期时间（60秒后自动清理，避免内存泄漏）
        stringRedisTemplate.expire(key, 60, TimeUnit.SECONDS);

        log.debug("[generateAndMapTransactionId][建立映射] 设备: {}, 事务ID: {}, requestId: {}",
                deviceId, transactionId, requestId);

        return transactionId.intValue();
    }

    /**
     * 根据事务ID查找 requestId
     *
     * @param deviceId      设备ID
     * @param transactionId 事务ID
     * @return requestId，如果不存在则返回 null
     */
    public String getRequestIdByTransactionId(Long deviceId, int transactionId) {
        String mapKey = deviceId + "_" + transactionId;
        String requestId = transactionIdToRequestIdMap.remove(mapKey); // 一次性使用

        if (requestId != null) {
            log.debug("[getRequestIdByTransactionId][找到映射] 设备: {}, 事务ID: {}, requestId: {}",
                    deviceId, transactionId, requestId);
        } else {
            log.warn("[getRequestIdByTransactionId][映射不存在] 设备: {}, 事务ID: {}",
                    deviceId, transactionId);
        }

        return requestId;
    }

}
