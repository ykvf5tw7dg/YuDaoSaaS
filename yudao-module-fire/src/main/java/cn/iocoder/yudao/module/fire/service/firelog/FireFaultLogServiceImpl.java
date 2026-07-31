package cn.iocoder.yudao.module.fire.service.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFaultLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFaultLogRespVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFaultLogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFeedbackLogDO;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFaultLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFeedbackLogMapper;
import cn.hutool.core.util.IdUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 消防故障日志 Service 实现类
 *
 * 故障按 device_addr + loop_addr + point_addr + ctrl_no 聚合展示，每行代表一个反复上报的故障点位。
 * 处理状态通过 feedback_log 中 event_type IN ('0001','PLATFORM_HANDLE') 推导。
 *
 * @author eli
 */
@Deprecated // 已切换到 MySQL 方案（service/hitchlog/HitchlogServiceImpl），保留供未来时序库聚合统计场景参考
@Service
@Validated
@Slf4j
public class FireFaultLogServiceImpl implements FireFaultLogService {

    /**
     * 设备处理事件类型（主机复位/清除故障）
     */
    private static final String EVENT_TYPE_DEVICE_HANDLE = "0001";
    /**
     * 平台处理事件类型
     */
    private static final String EVENT_TYPE_PLATFORM_HANDLE = "PLATFORM_HANDLE";
    /**
     * 事件来源-平台
     */
    private static final String EVENT_SOURCE_PLATFORM = "platform";

    @Resource
    private FireFaultLogMapper faultLogMapper;
    @Resource
    private FireFeedbackLogMapper feedbackLogMapper;

    @Override
    public PageResult<FireFaultLogRespVO> getFaultLogPage(FireFaultLogPageReqVO reqVO) {
        // 1. 确定时间范围
        Long startTime = resolveStartTime(reqVO.getCreateTime());
        Long endTime = resolveEndTime(reqVO.getCreateTime());

        // 2. 查询全部聚合结果（按 lastReportTime DESC 排序，子表可能尚未创建，需容错）
        List<Map<String, Object>> aggregates;
        try {
            aggregates = faultLogMapper.selectAggregateList(
                    reqVO.getDeviceId(), startTime, endTime);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[getFaultLogPage][fault table for device {} not found, return empty]",
                        reqVO.getDeviceId());
                return new PageResult<>(List.of(), 0L);
            }
            throw e;
        }
        if (!aggregates.isEmpty()) {
            log.info("[getFaultLogPage][aggregate first row keys={}, values={}][{} rows]",
                    aggregates.get(0).keySet(), aggregates.get(0).values(), aggregates.size());
        }

        // 3. 内存分页
        int total = aggregates.size();
        int pageNo = reqVO.getPageNo();
        int pageSize = reqVO.getPageSize();
        List<Map<String, Object>> pageAggregates = paginate(aggregates, pageNo, pageSize);

        // 4. 一次性预加载本页聚合组所需的故障详情和反馈日志，避免 N+1 查询
        FaultDetailCache detailCache = loadFaultDetailsForPage(reqVO.getDeviceId(), startTime, endTime, pageAggregates);
        List<FireFeedbackLogDO> feedbacks = loadFeedbacksForDerive(reqVO.getDeviceId(), pageAggregates);

        // 5. 每个聚合组：取最新详情 + 推导处理状态（从预加载数据中匹配）
        List<FireFaultLogRespVO> respList = pageAggregates.stream()
                .map(agg -> buildFaultRespVO(reqVO.getDeviceId(), agg, detailCache, feedbacks))
                .collect(Collectors.toList());

        return new PageResult<>(respList, (long) total);
    }

    @Override
    public List<FireFaultLogRespVO> getFaultLogListByDeviceId(Long deviceId, Integer limit) {
        long endTime = System.currentTimeMillis();
        long startTime = endTime - 7L * 24 * 60 * 60 * 1000; // 默认最近 7 天
        List<Map<String, Object>> aggregates;
        try {
            aggregates = faultLogMapper.selectAggregateList(deviceId, startTime, endTime);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[getFaultLogListByDeviceId][fault table for device {} not found, return empty]", deviceId);
                return List.of();
            }
            throw e;
        }
        // 一次性预加载故障详情和反馈日志
        FaultDetailCache detailCache = loadFaultDetailsForPage(deviceId, startTime, endTime, aggregates);
        List<FireFeedbackLogDO> feedbacks = loadFeedbacksForDerive(deviceId, aggregates);
        List<FireFaultLogRespVO> respList = aggregates.stream()
                .map(agg -> buildFaultRespVO(deviceId, agg, detailCache, feedbacks))
                .collect(Collectors.toList());
        if (limit != null && limit > 0 && respList.size() > limit) {
            return respList.subList(0, limit);
        }
        return respList;
    }

    @Override
    public void exportFaultLogExcel(FireFaultLogPageReqVO reqVO, HttpServletResponse response) throws IOException {
        // 导出时查全量聚合结果（不分页）
        Long startTime = resolveStartTime(reqVO.getCreateTime());
        Long endTime = resolveEndTime(reqVO.getCreateTime());
        List<Map<String, Object>> aggregates;
        try {
            aggregates = faultLogMapper.selectAggregateList(
                    reqVO.getDeviceId(), startTime, endTime);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[exportFaultLogExcel][fault table for device {} not found, export empty]",
                        reqVO.getDeviceId());
                ExcelUtils.write(response, "故障日志.xls", "数据", FireFaultLogRespVO.class, List.of());
                return;
            }
            throw e;
        }
        // 一次性预加载故障详情和反馈日志
        FaultDetailCache detailCache = loadFaultDetailsForPage(reqVO.getDeviceId(), startTime, endTime, aggregates);
        List<FireFeedbackLogDO> feedbacks = loadFeedbacksForDerive(reqVO.getDeviceId(), aggregates);
        List<FireFaultLogRespVO> respList = aggregates.stream()
                .map(agg -> buildFaultRespVO(reqVO.getDeviceId(), agg, detailCache, feedbacks))
                .collect(Collectors.toList());
        ExcelUtils.write(response, "故障日志.xls", "数据", FireFaultLogRespVO.class, respList);
    }

    @Override
    public void handleFault(Long deviceId, Long faultTs, String operator) {
        FireFeedbackLogDO feedback = FireFeedbackLogDO.builder()
                .ts(System.currentTimeMillis())
                .eventId(IdUtil.fastSimpleUUID())
                .eventType(EVENT_TYPE_PLATFORM_HANDLE)
                .eventSource(EVENT_SOURCE_PLATFORM)
                .eventLabel("人工处理")
                .operator(operator)
                .feedbackContent("人工处理故障")
                .deviceId(deviceId)
                .tenantId(TenantContextHolder.getTenantId())
                .build();
        feedbackLogMapper.insert(feedback);
    }

    @Override
    public List<FireFaultLogDO> getFaultDetail(Long deviceId, Integer deviceAddr, Integer loopAddr,
                                                Integer pointAddr, Long[] tsRange) {
        Long startTime = resolveStartTime(tsRange);
        Long endTime = resolveEndTime(tsRange);
        List<FireFaultLogDO> list;
        try {
            list = faultLogMapper.selectListByDeviceIdAndTimeRange(deviceId, startTime, endTime);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[getFaultDetail][fault table for device {} not found, return empty]", deviceId);
                return List.of();
            }
            throw e;
        }
        // selectListByDeviceIdAndTimeRange 仅按设备+时间过滤，这里再按点位过滤并按时间升序
        return list.stream()
                .filter(f -> Objects.equals(f.getDeviceAddr(), deviceAddr)
                        && Objects.equals(f.getLoopAddr(), loopAddr)
                        && Objects.equals(f.getPointAddr(), pointAddr))
                .sorted(Comparator.comparingLong(FireFaultLogDO::getTs))
                .collect(Collectors.toList());
    }

    // ==================== 内部方法 ====================

    /**
     * 故障详情缓存：按点位 (deviceAddr+loopAddr+pointAddr+ctrlNo) 索引的最新故障记录
     *
     * 通过一次性查询 {@link FireFaultLogMapper#selectListByDeviceIdAndTimeRange} 并在内存分组构建，
     * 替代每个聚合组单独调用 {@link FireFaultLogMapper#selectLatestByDeviceAndPoint}，消除 N+1 查询。
     */
    private static class FaultDetailCache {
        private final Map<String, FireFaultLogDO> latestByPoint;

        FaultDetailCache(List<FireFaultLogDO> list) {
            // selectListByDeviceIdAndTimeRange 已按 ts DESC 排序，分组后保留每组第一条（即最新）
            Map<String, FireFaultLogDO> map = new LinkedHashMap<>();
            for (FireFaultLogDO d : list) {
                String key = buildPointKey(d.getDeviceAddr(), d.getLoopAddr(), d.getPointAddr(), d.getCtrlNo());
                map.putIfAbsent(key, d);
            }
            this.latestByPoint = map;
        }

        FireFaultLogDO getLatest(Integer deviceAddr, Integer loopAddr, Integer pointAddr, Integer ctrlNo) {
            return latestByPoint.get(buildPointKey(deviceAddr, loopAddr, pointAddr, ctrlNo));
        }

        private static String buildPointKey(Integer deviceAddr, Integer loopAddr, Integer pointAddr, Integer ctrlNo) {
            return deviceAddr + "_" + loopAddr + "_" + pointAddr + "_" + ctrlNo;
        }
    }

    /**
     * 一次性预加载本页聚合组所需的故障详情
     *
     * 查询该设备时间范围内的所有故障日志（按 ts DESC），内存分组取每组最新。
     * 相比每个聚合组单独查 {@link FireFaultLogMapper#selectLatestByDeviceAndPoint}，将 N 次查询降为 1 次。
     */
    private FaultDetailCache loadFaultDetailsForPage(Long deviceId, Long startTime, Long endTime,
                                                     List<Map<String, Object>> pageAggregates) {
        if (pageAggregates == null || pageAggregates.isEmpty()) {
            return new FaultDetailCache(List.of());
        }
        try {
            List<FireFaultLogDO> list = faultLogMapper.selectListByDeviceIdAndTimeRange(deviceId, startTime, endTime);
            return new FaultDetailCache(list);
        } catch (Exception e) {
            if (isTableNotExists(e)) {
                log.warn("[loadFaultDetailsForPage][fault table for device {} not found, return empty]", deviceId);
                return new FaultDetailCache(List.of());
            }
            throw e;
        }
    }

    /**
     * 一次性预加载推导处理状态所需的反馈日志
     *
     * 取本页聚合组中最小的 lastReportTime 作为起点，当前时间作为终点，查一次反馈日志供所有聚合组共用。
     * 相比每个聚合组单独查，将 N 次查询降为 1 次。
     */
    private List<FireFeedbackLogDO> loadFeedbacksForDerive(Long deviceId, List<Map<String, Object>> pageAggregates) {
        if (pageAggregates == null || pageAggregates.isEmpty()) {
            return List.of();
        }
        long minLastReportTime = pageAggregates.stream()
                .mapToLong(agg -> {
                    Long t = toLong(getCI(agg, "lastReportTime"));
                    return t != null ? t : System.currentTimeMillis();
                })
                .min()
                .orElse(System.currentTimeMillis());
        return queryFeedbackSafely(deviceId, minLastReportTime, System.currentTimeMillis());
    }

    /**
     * 根据聚合组构建 RespVO：映射聚合字段 + 取最新详情 + 推导处理状态
     *
     * @param detailCache 预加载的故障详情缓存
     * @param feedbacks   预加载的反馈日志列表
     */
    private FireFaultLogRespVO buildFaultRespVO(Long deviceId, Map<String, Object> agg,
                                                FaultDetailCache detailCache, List<FireFeedbackLogDO> feedbacks) {
        FireFaultLogRespVO resp = new FireFaultLogRespVO();
        // 聚合字段（TDengine JDBC 返回的 Map 键名大小写不稳定，使用 getCI 大小写不敏感取值）
        resp.setDeviceAddr(toInt(getCI(agg, "deviceAddr")));
        resp.setLoopAddr(toInt(getCI(agg, "loopAddr")));
        resp.setPointAddr(toInt(getCI(agg, "pointAddr")));
        resp.setCtrlNo(toInt(getCI(agg, "ctrlNo")));
        resp.setFirstReportTime(toLong(getCI(agg, "firstReportTime")));
        resp.setLastReportTime(toLong(getCI(agg, "lastReportTime")));
        resp.setReportCount(toInt(getCI(agg, "reportCount")));

        // 取最新一条详情（从预加载缓存中匹配，避免 N+1 查询）
        FireFaultLogDO latest = detailCache.getLatest(
                resp.getDeviceAddr(), resp.getLoopAddr(), resp.getPointAddr(), resp.getCtrlNo());
        if (latest != null) {
            resp.setTs(latest.getTs());
            resp.setEventId(latest.getEventId());
            resp.setEventType(latest.getEventType());
            resp.setEventLabel(latest.getEventLabel());
            resp.setDeviceAddress(latest.getDeviceAddress());
            resp.setFaultContent(latest.getFaultContent());
            resp.setDeviceName(latest.getDeviceName());
            resp.setDeviceSn(latest.getDeviceSn());
            resp.setDeviceTypeName(latest.getDeviceTypeName());
            resp.setCompanyName(latest.getCompanyName());
            resp.setPlaceName(latest.getPlaceName());
        }

        // 推导处理状态：从预加载的反馈日志中匹配 ts > lastReportTime 且 event_type IN ('0001','PLATFORM_HANDLE')
        if (resp.getLastReportTime() != null) {
            final long lastReportTime = resp.getLastReportTime();
            feedbacks.stream()
                    .filter(f -> f.getTs() != null && f.getTs() > lastReportTime)
                    .filter(f -> EVENT_TYPE_DEVICE_HANDLE.equals(trim(f.getEventType()))
                            || EVENT_TYPE_PLATFORM_HANDLE.equals(trim(f.getEventType())))
                    .findFirst()
                    .ifPresent(handle -> {
                        resp.setDerivedHandleStatus(1);
                        resp.setHandleOperator(trim(handle.getOperator()));
                    });
        }
        return resp;
    }

    /**
     * 内存分页
     */
    private <T> List<T> paginate(List<T> list, int pageNo, int pageSize) {
        if (pageSize <= 0) {
            return list;
        }
        int fromIndex = (pageNo - 1) * pageSize;
        if (fromIndex >= list.size()) {
            return Collections.emptyList();
        }
        int toIndex = Math.min(fromIndex + pageSize, list.size());
        return new ArrayList<>(list.subList(fromIndex, toIndex));
    }

    private Long resolveStartTime(Long[] createTime) {
        if (createTime != null && createTime.length == 2 && createTime[0] != null) {
            return createTime[0];
        }
        return 0L;
    }

    private Long resolveEndTime(Long[] createTime) {
        if (createTime != null && createTime.length == 2 && createTime[1] != null) {
            return createTime[1];
        }
        return System.currentTimeMillis();
    }

    /**
     * 大小写不敏感地从 Map 中取值（TDengine JDBC 返回的 Map 键名可能被规范化为小写）
     */
    private static Object getCI(Map<String, Object> map, String key) {
        if (map == null) {
            return null;
        }
        Object v = map.get(key);
        if (v != null) {
            return v;
        }
        for (Map.Entry<String, Object> e : map.entrySet()) {
            if (e.getKey() != null && e.getKey().equalsIgnoreCase(key)) {
                return e.getValue();
            }
        }
        return null;
    }

    /**
     * 安全转换为 Integer（TDengine JDBC 可能返回 Integer / Long / Number）
     */
    private static Integer toInt(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        return Integer.parseInt(obj.toString());
    }

    /**
     * 安全转换为 Long（TDengine MIN(ts)/MAX(ts) 可能返回 Timestamp / Long / Number）
     */
    private static Long toLong(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        if (obj instanceof java.util.Date) {
            return ((java.util.Date) obj).getTime();
        }
        return Long.parseLong(obj.toString());
    }

    /**
     * TDengine NCHAR 字段可能尾部填充空格，比较前先 trim
     */
    private static String trim(String s) {
        return s == null ? null : s.trim();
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
