package cn.iocoder.yudao.module.fire.service.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireAlarmLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireAlarmLogRespVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireAlarmLogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFeedbackLogDO;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireAlarmLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFeedbackLogMapper;
import cn.hutool.core.util.IdUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 消防报警日志 Service 实现类
 *
 * 消警状态、处理状态通过 feedback_log 推导：
 * - 消警：feedback_log 中同设备 ts > 报警ts 且 event_type='0011' 且 event_source='device'
 * - 处理：feedback_log 中同设备 ts > 报警ts 且 event_type='PLATFORM_CONFIRM' 且 event_source='platform'
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（service/alarmlog/AlarmlogServiceImpl），保留供未来时序库聚合统计场景参考
@Service
@Validated
@Slf4j
public class FireAlarmLogServiceImpl implements FireAlarmLogService {

    /**
     * 设备复位事件类型（消警）
     */
    private static final String EVENT_TYPE_RESET = "0011";
    /**
     * 平台确认事件类型
     */
    private static final String EVENT_TYPE_PLATFORM_CONFIRM = "PLATFORM_CONFIRM";
    /**
     * 事件来源-设备
     */
    private static final String EVENT_SOURCE_DEVICE = "device";
    /**
     * 事件来源-平台
     */
    private static final String EVENT_SOURCE_PLATFORM = "platform";

    @Resource
    private FireAlarmLogMapper alarmLogMapper;
    @Resource
    private FireFeedbackLogMapper feedbackLogMapper;

    @Override
    public PageResult<FireAlarmLogRespVO> getAlarmLogPage(FireAlarmLogPageReqVO reqVO) {
        // 1. TDengine 分页查询（子表可能尚未创建，需容错）
        IPage<FireAlarmLogDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        try {
            page = alarmLogMapper.selectPage(page, reqVO);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[getAlarmLogPage][alarm table for device {} not found, return empty]",
                        reqVO.getDeviceId());
                return new PageResult<>(List.of(), 0L);
            }
            throw e;
        }

        // 2. 一次性查询该设备所有反馈日志（覆盖本页报警的时间范围），避免 N+1 查询
        List<FireAlarmLogDO> records = page.getRecords();
        List<FireFeedbackLogDO> feedbacks = loadFeedbacksForDerive(reqVO.getDeviceId(), records);

        // 3. 转换 + 状态推导（TDengine 子表 SELECT * 不返回 TAG 列 device_id，需手动设置）
        List<FireAlarmLogRespVO> respList = records.stream()
                .peek(d -> d.setDeviceId(reqVO.getDeviceId()))
                .map(alarm -> convertAndDerive(alarm, feedbacks))
                .collect(Collectors.toList());

        return new PageResult<>(respList, page.getTotal());
    }

    @Override
    public List<FireAlarmLogRespVO> getAlarmLogListByDeviceId(Long deviceId, Integer limit) {
        long endTime = System.currentTimeMillis();
        long startTime = endTime - 7L * 24 * 60 * 60 * 1000; // 默认最近 7 天
        List<FireAlarmLogDO> list;
        try {
            list = alarmLogMapper.selectListByDeviceIdAndTimeRange(deviceId, startTime, endTime);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[getAlarmLogListByDeviceId][alarm table for device {} not found, return empty]", deviceId);
                return List.of();
            }
            throw e;
        }
        // 一次性查询反馈日志，避免 N+1 查询
        List<FireFeedbackLogDO> feedbacks = loadFeedbacksForDerive(deviceId, list);
        List<FireAlarmLogRespVO> respList = list.stream()
                .peek(d -> d.setDeviceId(deviceId))
                .map(alarm -> convertAndDerive(alarm, feedbacks))
                .collect(Collectors.toList());
        if (limit != null && limit > 0 && respList.size() > limit) {
            return respList.subList(0, limit);
        }
        return respList;
    }

    @Override
    public void exportAlarmLogExcel(FireAlarmLogPageReqVO reqVO, HttpServletResponse response) throws IOException {
        reqVO.setPageSize(PageParam.PAGE_SIZE_NONE); // 不分页，查全量
        reqVO.setPageNo(1);
        IPage<FireAlarmLogDO> page = new Page<>(reqVO.getPageNo(), reqVO.getPageSize());
        try {
            page = alarmLogMapper.selectPage(page, reqVO);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[exportAlarmLogExcel][alarm table for device {} not found, export empty]",
                        reqVO.getDeviceId());
                ExcelUtils.write(response, "报警日志.xls", "数据", FireAlarmLogRespVO.class, List.of());
                return;
            }
            throw e;
        }
        // 一次性查询反馈日志，避免 N+1 查询
        List<FireFeedbackLogDO> feedbacks = loadFeedbacksForDerive(reqVO.getDeviceId(), page.getRecords());
        List<FireAlarmLogRespVO> respList = page.getRecords().stream()
                .peek(d -> d.setDeviceId(reqVO.getDeviceId()))
                .map(alarm -> convertAndDerive(alarm, feedbacks))
                .collect(Collectors.toList());
        ExcelUtils.write(response, "报警日志.xls", "数据", FireAlarmLogRespVO.class, respList);
    }

    @Override
    public void confirmAlarm(Long deviceId, Long alarmTs, String handleResult, String operator) {
        FireFeedbackLogDO feedback = FireFeedbackLogDO.builder()
                .ts(System.currentTimeMillis())
                .eventId(IdUtil.fastSimpleUUID())
                .eventType(EVENT_TYPE_PLATFORM_CONFIRM)
                .eventSource(EVENT_SOURCE_PLATFORM)
                .eventLabel("人工确认")
                .operator(operator)
                .handleResult(handleResult)
                .feedbackContent("人工确认报警，处理结果：" + handleResult)
                .deviceId(deviceId)
                .tenantId(TenantContextHolder.getTenantId())
                .build();
        feedbackLogMapper.insert(feedback);
    }

    /**
     * 一次性加载推导状态所需的反馈日志
     *
     * 取本批报警中最早 ts 作为起点，当前时间作为终点，查一次反馈日志供所有报警共用。
     * 这样把 N+1 次查询降为 1 次。
     */
    private List<FireFeedbackLogDO> loadFeedbacksForDerive(Long deviceId, List<FireAlarmLogDO> alarmLogs) {
        if (alarmLogs == null || alarmLogs.isEmpty()) {
            return List.of();
        }
        long minAlarmTs = alarmLogs.stream()
                .mapToLong(FireAlarmLogDO::getTs)
                .min()
                .orElse(System.currentTimeMillis());
        return queryFeedbackSafely(deviceId, minAlarmTs, System.currentTimeMillis());
    }

    /**
     * 将 DO 转换为 RespVO，并基于预先加载的反馈日志推导消警状态、处理状态
     */
    private FireAlarmLogRespVO convertAndDerive(FireAlarmLogDO alarmLog, List<FireFeedbackLogDO> feedbacks) {
        FireAlarmLogRespVO resp = BeanUtils.toBean(alarmLog, FireAlarmLogRespVO.class);
        // 仅匹配该报警之后的反馈事件（ts > 报警 ts）
        // 推导消警状态：找 RESET 事件（event_type='0011' 且 event_source='device'）（TDengine NCHAR 字段需 trim 空格）
        feedbacks.stream()
                .filter(f -> f.getTs() != null && f.getTs() > alarmLog.getTs())
                .filter(f -> EVENT_TYPE_RESET.equals(trim(f.getEventType()))
                        && EVENT_SOURCE_DEVICE.equals(trim(f.getEventSource())))
                .findFirst()
                .ifPresent(reset -> {
                    resp.setDerivedClearedStatus(1);
                    resp.setClearedTime(reset.getTs());
                });
        // 推导处理状态：找 PLATFORM_CONFIRM 事件（event_type='PLATFORM_CONFIRM' 且 event_source='platform'）
        feedbacks.stream()
                .filter(f -> f.getTs() != null && f.getTs() > alarmLog.getTs())
                .filter(f -> EVENT_TYPE_PLATFORM_CONFIRM.equals(trim(f.getEventType()))
                        && EVENT_SOURCE_PLATFORM.equals(trim(f.getEventSource())))
                .findFirst()
                .ifPresent(confirm -> {
                    resp.setDerivedHandleStatus(1);
                    resp.setHandleOperator(trim(confirm.getOperator()));
                    resp.setHandleResult(trim(confirm.getHandleResult()));
                });
        return resp;
    }

    /**
     * 安全查询反馈日志（子表可能尚未创建，返回空列表）
     */
    private List<FireFeedbackLogDO> queryFeedbackSafely(Long deviceId, Long startTime, Long endTime) {
        try {
            return feedbackLogMapper.selectListByDeviceIdAndTimeRange(deviceId, startTime, endTime);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[queryFeedbackSafely][feedback table for device {} not found, return empty]", deviceId);
                return List.of();
            }
            throw e;
        }
    }

    /**
     * TDengine NCHAR 字段可能尾部填充空格，比较前先 trim
     */
    private static String trim(String s) {
        return s == null ? null : s.trim();
    }

    /**
     * 判断异常是否为 TDengine 子表不存在（错误码 0x2603）
     *
     * TDengine 子表在首次 INSERT 时自动创建，查询不存在的子表会报此错误
     */
    private static boolean isTableNotExists(Throwable e) {
        while (e != null) {
            String msg = e.getMessage();
            if (msg != null && (msg.contains("Table does not exist") || msg.contains("0x2603"))) {
                return true;
            }
            e = e.getCause();
        }
        return false;
    }

}
