package cn.iocoder.yudao.module.iot.service.device.data;

import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.json.JsonUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.iot.controller.admin.device.vo.data.IotDeviceLogPageReqVO;
import cn.iocoder.yudao.module.iot.dal.dataobject.device.IotDeviceLogDO;
import cn.iocoder.yudao.module.iot.dal.tdengine.IotDeviceLogMapper;
import cn.iocoder.yudao.module.iot.mq.message.IotDeviceMessage;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * IoT 设备日志数据 Service 实现类
 *
 * @author alwayssuper
 */
@Service
@Slf4j
@Validated
public class IotDeviceLogServiceImpl implements IotDeviceLogService {

    @Resource
    private IotDeviceLogMapper deviceLogMapper;

    @Override
    public void defineDeviceLog() {
        if (StrUtil.isNotEmpty(deviceLogMapper.showDeviceLogSTable())) {
            log.info("[defineDeviceLog][设备日志超级表已存在，创建跳过]");
            return;
        }

        log.info("[defineDeviceLog][设备日志超级表不存在，创建开始...]");
        deviceLogMapper.createDeviceLogSTable();
        log.info("[defineDeviceLog][设备日志超级表不存在，创建成功]");
    }

    @Override
    public void createDeviceLog(IotDeviceMessage message) {
        IotDeviceLogDO log = BeanUtils.toBean(message, IotDeviceLogDO.class)
                .setId(IdUtil.fastSimpleUUID())
                .setContent(JsonUtils.toJsonString(message.getData()));
        deviceLogMapper.insert(log);
    }

    @Override
    public PageResult<IotDeviceLogDO> getDeviceLogPage(IotDeviceLogPageReqVO pageReqVO) {
        try {
            IPage<IotDeviceLogDO> page = deviceLogMapper.selectPage(
                    new Page<>(pageReqVO.getPageNo(), pageReqVO.getPageSize()), pageReqVO);
            return new PageResult<>(page.getRecords(), page.getTotal());
        } catch (Exception exception) {
            if (exception.getMessage().contains("Table does not exist")) {
                return PageResult.empty();
            }
            throw exception;
        }
    }

    @Override
    public Long getDeviceLogCount(LocalDateTime createTime) {
        return deviceLogMapper.selectCountByCreateTime(createTime != null ? LocalDateTimeUtil.toEpochMilli(createTime) : null);
    }

    // TODO:这俩方法看看后续要不要抽到 utils 里
    /**
     * 根据起始和结束时间戳，生成每小时时间戳的列表
     *
     * @param startTimestamp 开始时间戳（毫秒）
     * @param endTimestamp 结束时间戳（毫秒）
     * @return 每小时时间戳的列表
     */
    public List<Long> generateHourlyTimestamps(Long startTimestamp, Long endTimestamp) {
        // 转换为Instant
        Instant startInstant = Instant.ofEpochMilli(startTimestamp);
        Instant endInstant = Instant.ofEpochMilli(endTimestamp);
        
        // 将起始时间调整为整点小时
        Instant alignedStart = startInstant.truncatedTo(ChronoUnit.HOURS);
        
        // 计算需要多少个小时
        long hoursBetween = ChronoUnit.HOURS.between(alignedStart, endInstant);
        // 如果结束时间有分钟秒的部分，需要多加一个小时
        if (!endInstant.equals(endInstant.truncatedTo(ChronoUnit.HOURS))) {
            hoursBetween++;
        }
        
        // 生成每小时时间戳列表
        List<Long> hourlyTimestamps = new ArrayList<>();
        for (int i = 0; i <= hoursBetween; i++) {
            Instant currentHour = alignedStart.plus(i, ChronoUnit.HOURS);
            hourlyTimestamps.add(currentHour.toEpochMilli());
        }
        
        return hourlyTimestamps;
    }
    
    /**
     * 根据起始和结束时间戳，生成每天时间戳的列表
     *
     * @param startTimestamp 开始时间戳（毫秒）
     * @param endTimestamp 结束时间戳（毫秒）
     * @return 每天时间戳的列表
     */
    public List<Long> generateDailyTimestamps(Long startTimestamp, Long endTimestamp) {
        // 转换为Instant
        Instant startInstant = Instant.ofEpochMilli(startTimestamp);
        Instant endInstant = Instant.ofEpochMilli(endTimestamp);
        
        // 将起始时间调整为一天的开始
        Instant alignedStart = startInstant.truncatedTo(ChronoUnit.DAYS);
        
        // 计算需要多少天
        long daysBetween = ChronoUnit.DAYS.between(alignedStart, endInstant);
        // 如果结束时间不是在一天的开始，需要多加一天
        if (!endInstant.equals(endInstant.truncatedTo(ChronoUnit.DAYS))) {
            daysBetween++;
        }
        
        // 生成每天时间戳列表
        List<Long> dailyTimestamps = new ArrayList<>();
        for (int i = 0; i <= daysBetween; i++) {
            Instant currentDay = alignedStart.plus(i, ChronoUnit.DAYS);
            dailyTimestamps.add(currentDay.toEpochMilli());
        }
        
        return dailyTimestamps;
    }

    // TODO @super：加一个参数，Boolean upstream：true 上行，false 下行，null 不过滤
    // TODO 这块后续和 mapper 方法一起再做进一步改进
    @Override
    public List<Map<Long, Integer>> getDeviceLogCountByHour(Boolean upstream, String deviceKey, Long startTime, Long endTime) {
        // TODO @super：不能只基于数据库统计。因为有一些小时，可能出现没数据的情况，导致前端展示的图是不全的。可以参考 CrmStatisticsCustomerService 来实现
        // TODO 讨论：因为 tdengine 的时间数据要转为时间戳，所有没有复用 CrmStatisticsCustomerService 中调用的 utils 方法 还有目前时间戳与 LocalDateTime 的转换还是比较混乱，艿哥这里要不要统一全转成 LocalDateTime 输出，现在是将时间戳交给前端去处理了
        
        // 获取数据库中的统计数据
        List<Map<String, Object>> list = null;
        if(upstream == true){
            list = deviceLogMapper.selectDeviceLogUpCountByHour(deviceKey, startTime, endTime);
        }
        else {
            list = deviceLogMapper.selectDeviceLogDownCountByHour(deviceKey, startTime, endTime);
        }
        
        // 将数据库返回的结果转换成Map结构
        Map<Long, Integer> hourlyCountMap = list.stream()
                .collect(Collectors.toMap(
                    map -> ((Timestamp) map.get("time")).getTime(),
                    map -> ((Number) map.get("data")).intValue()
                ));
        
        // 当时间范围过大  前端图表组件会产生问题 所以以天返回 判断时间跨度是否大于30天（30天 * 24小时 * 60分钟 * 60秒 * 1000毫秒）
        long thirtyDaysInMillis = TimeUnit.DAYS.toMillis(30);
        boolean isLongTimeSpan = (endTime - startTime) > thirtyDaysInMillis;
        
        if (isLongTimeSpan) {
            //TODO: 这里的 SQL 等后续一块优化时 改成分查小时还是查天
             // 按天统计 - 先生成每天的时间戳列表
            List<Long> allDailyTimestamps = generateDailyTimestamps(startTime, endTime);
            
            // 将小时数据按天进行合并
            Map<Long, Integer> dailyCountMap = new HashMap<>();
            
            // 遍历每个小时的数据，将其归入对应的天
            hourlyCountMap.forEach((hourTimestamp, count) -> {
                // 将小时时间戳转为当天开始的时间戳
                Instant hourInstant = Instant.ofEpochMilli(hourTimestamp);
                Instant dayInstant = hourInstant.truncatedTo(ChronoUnit.DAYS);
                Long dayTimestamp = dayInstant.toEpochMilli();
                
                // 累加到对应的天
                dailyCountMap.merge(dayTimestamp, count, Integer::sum);
            });
            
            // 确保每天都有数据，没有的填充0
            return allDailyTimestamps.stream()
                    .map(timestamp -> Map.of(timestamp, dailyCountMap.getOrDefault(timestamp, 0)))
                    .collect(Collectors.toList());
        } else {
            // 按小时统计 - 生成所有小时的时间戳列表
            List<Long> allHourlyTimestamps = generateHourlyTimestamps(startTime, endTime);
            
            // 确保每个小时都有数据，没有的填充0
            return allHourlyTimestamps.stream()
                    .map(timestamp -> Map.of(timestamp, hourlyCountMap.getOrDefault(timestamp, 0)))
                    .collect(Collectors.toList());
        }
    }

    // TODO @super：getDeviceLogDownCountByHour 融合到 getDeviceLogUpCountByHour
//    @Override
//    public List<Map<Long, Integer>> getDeviceLogDownCountByHour(String deviceKey, Long startTime, Long endTime) {
//        // 获取数据库中的统计数据
//        List<Map<String, Object>> list = deviceLogMapper.selectDeviceLogDownCountByHour(deviceKey, startTime, endTime);
//        Map<Long, Integer> hourlyCountMap = list.stream()
//                .collect(Collectors.toMap(
//                    map -> ((Timestamp) map.get("time")).getTime(),
//                    map -> ((Number) map.get("data")).intValue()
//                ));
//
//        // 生成所有小时的时间戳列表
//        List<Long> allHourlyTimestamps = generateHourlyTimestamps(startTime, endTime);
//
//        // 确保每个小时都有数据，没有的填充0
//        return allHourlyTimestamps.stream()
//                .map(timestamp -> Map.of(timestamp, hourlyCountMap.getOrDefault(timestamp, 0)))
//                .collect(Collectors.toList());
//    }

}
