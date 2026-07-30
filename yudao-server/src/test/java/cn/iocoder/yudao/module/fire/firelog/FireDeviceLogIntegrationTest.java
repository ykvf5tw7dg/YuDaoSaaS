package cn.iocoder.yudao.module.fire.firelog;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.tenant.core.context.TenantContextHolder;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireAlarmLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireAlarmLogRespVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFaultLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFaultLogRespVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFeedbackLogPageReqVO;
import cn.iocoder.yudao.module.fire.controller.admin.firelog.vo.FireFeedbackLogRespVO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireAlarmLogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFaultLogDO;
import cn.iocoder.yudao.module.fire.dal.dataobject.firelog.FireFeedbackLogDO;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireAlarmLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFaultLogMapper;
import cn.iocoder.yudao.module.fire.dal.tdengine.FireFeedbackLogMapper;
import cn.iocoder.yudao.module.fire.service.firelog.FireAlarmLogService;
import cn.iocoder.yudao.module.fire.service.firelog.FireFaultLogService;
import cn.iocoder.yudao.module.fire.service.firelog.FireFeedbackLogService;
import cn.iocoder.yudao.server.YudaoServerApplication;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 消防设备日志集成测试
 *
 * 测试内容：
 * 1. 报文 body 构造（模拟 V1.0.7 协议事件上报帧）
 * 2. 报警日志写入和查询
 * 3. 故障日志写入和聚合查询
 * 4. 反馈日志写入
 * 5. 报警消警状态推导（写入报警 -> 写入复位 -> 查询报警验证已消警）
 * 6. 故障处理状态推导
 * 7. 人工确认报警
 * 8. 人工处理故障
 *
 * 前置条件：
 * - TDengine 数据源已配置（application-local.yaml 指向阿里云 116.62.164.79:6041）
 * - 三个超级表（fire_alarm_log/fire_fault_log/fire_feedback_log）已通过 FireTDengineTableInitRunner 自动创建
 * - 测试使用的 deviceId 需要是 iot_device 表中存在的设备 ID（测试前先查询一个真实设备 ID）
 */
@SpringBootTest(classes = YudaoServerApplication.class)
@Disabled // 默认禁用，需要启动完整应用上下文 + TDengine 连接，手动启用
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Slf4j
public class FireDeviceLogIntegrationTest {

    @Resource
    private FireAlarmLogMapper alarmLogMapper;
    @Resource
    private FireFaultLogMapper faultLogMapper;
    @Resource
    private FireFeedbackLogMapper feedbackLogMapper;
    @Resource
    private FireAlarmLogService alarmLogService;
    @Resource
    private FireFaultLogService faultLogService;
    @Resource
    private FireFeedbackLogService feedbackLogService;

    // 测试用的设备 ID 和租户 ID（需要根据实际数据库调整）
    private static final Long TEST_DEVICE_ID = 107L;  // TODO: 替换为真实的 iot_device ID
    private static final Long TEST_TENANT_ID = 1L;

    // ==================== 报文构造辅助方法 ====================

    /**
     * 构造事件上报帧的 body（模拟 V1.0.7 协议动作码 0x02 的 body）
     * body = 事件类型(2B大端) + 设备地址(2B大端) + 上报内容(变长)
     */
    private byte[] buildEventBody(short eventType, short deviceAddress, byte[] content) {
        byte[] body = new byte[4 + (content != null ? content.length : 0)];
        body[0] = (byte) ((eventType >> 8) & 0xFF);
        body[1] = (byte) (eventType & 0xFF);
        body[2] = (byte) ((deviceAddress >> 8) & 0xFF);
        body[3] = (byte) (deviceAddress & 0xFF);
        if (content != null) {
            System.arraycopy(content, 0, body, 4, content.length);
        }
        return body;
    }

    /**
     * 构造青鸟/其他主机的内容（ASCII 文本，如 "L01P0001" 表示回路1点位1）
     */
    private byte[] buildOtherContent(String loop, String point) {
        String text = "L" + loop + "P" + point;
        return text.getBytes(StandardCharsets.US_ASCII);
    }

    /**
     * 构造海湾主机的内容（二次码3B + 部件类型1B）
     */
    private byte[] buildHaiwanContent(byte[] secondaryCode, byte partType) {
        byte[] content = new byte[4];
        System.arraycopy(secondaryCode, 0, content, 0, 3);
        content[3] = partType;
        return content;
    }

    // ==================== 日志写入辅助方法 ====================

    /**
     * 构造并写入一条报警日志
     */
    private FireAlarmLogDO writeAlarmLog(long ts, String eventType, String deviceAddress, String content) {
        FireAlarmLogDO log = FireAlarmLogDO.builder()
                .ts(ts)
                .eventId(UUID.randomUUID().toString())
                .eventType(eventType)
                .eventLabel("报警")
                .deviceAddress(deviceAddress)
                .alarmContent(content)
                .deviceName("测试设备")
                .deviceSn("TEST-SN-001")
                .deviceTypeName("测试型号")
                .companyName("测试企业")
                .placeName("测试场所")
                .rawHex("test")
                .deviceId(TEST_DEVICE_ID)
                .tenantId(TEST_TENANT_ID)
                .build();
        alarmLogMapper.insert(log);
        return log;
    }

    /**
     * 构造并写入一条故障日志
     */
    private FireFaultLogDO writeFaultLog(long ts, String deviceAddress, Integer deviceAddr, Integer loopAddr,
                                         Integer pointAddr, Integer ctrlNo, String content) {
        FireFaultLogDO log = FireFaultLogDO.builder()
                .ts(ts)
                .eventId(UUID.randomUUID().toString())
                .eventType("0002")
                .eventLabel("故障")
                .deviceAddress(deviceAddress)
                .deviceAddr(deviceAddr)
                .loopAddr(loopAddr)
                .pointAddr(pointAddr)
                .ctrlNo(ctrlNo)
                .faultContent(content)
                .deviceName("测试设备")
                .deviceSn("TEST-SN-001")
                .deviceTypeName("测试型号")
                .companyName("测试企业")
                .placeName("测试场所")
                .rawHex("test")
                .deviceId(TEST_DEVICE_ID)
                .tenantId(TEST_TENANT_ID)
                .build();
        faultLogMapper.insert(log);
        return log;
    }

    /**
     * 构造并写入一条反馈日志（设备事件）
     */
    private FireFeedbackLogDO writeFeedbackLog(long ts, String eventType, String eventLabel,
                                               String deviceAddress, String content) {
        FireFeedbackLogDO log = FireFeedbackLogDO.builder()
                .ts(ts)
                .eventId(UUID.randomUUID().toString())
                .eventType(eventType)
                .eventSource("device")
                .eventLabel(eventLabel)
                .operator("主机")
                .deviceAddress(deviceAddress)
                .feedbackContent(content)
                .deviceName("测试设备")
                .deviceSn("TEST-SN-001")
                .deviceTypeName("测试型号")
                .companyName("测试企业")
                .placeName("测试场所")
                .rawHex("test")
                .deviceId(TEST_DEVICE_ID)
                .tenantId(TEST_TENANT_ID)
                .build();
        feedbackLogMapper.insert(log);
        return log;
    }

    // ==================== 测试方法 ====================

    /**
     * 测试1：报文 body 构造（验证 V1.0.7 协议事件上报帧的 body 拼装）
     */
    @Test
    @Order(1)
    @DisplayName("测试报文body构造 - 火警事件")
    void testBuildAlarmEventBody() {
        // 构造火警事件 body：事件类型 0x0000 + 设备地址 0x0001 + 内容 "L01P0001"
        byte[] content = buildOtherContent("01", "0001");
        byte[] body = buildEventBody((short) 0x0000, (short) 0x0001, content);

        // 验证 body 长度 = 4 + 内容长度
        assertEquals(4 + content.length, body.length);

        // 验证事件类型
        assertEquals(0x00, body[0]);
        assertEquals(0x00, body[1]);

        // 验证设备地址
        assertEquals(0x00, body[2]);
        assertEquals(0x01, body[3]);

        // 验证内容
        String contentStr = new String(body, 4, body.length - 4, StandardCharsets.US_ASCII);
        assertEquals("L01P0001", contentStr);

        log.info("[testBuildAlarmEventBody][火警事件body构造成功: {}]", bytesToHex(body));
    }

    /**
     * 测试2：报文 body 构造 - 故障事件
     */
    @Test
    @Order(2)
    @DisplayName("测试报文body构造 - 故障事件")
    void testBuildFaultEventBody() {
        byte[] content = buildOtherContent("02", "0003");
        byte[] body = buildEventBody((short) 0x0002, (short) 0x0001, content);

        // 验证事件类型 0x0002
        assertEquals(0x00, body[0]);
        assertEquals(0x02, body[1]);

        log.info("[testBuildFaultEventBody][故障事件body构造成功: {}]", bytesToHex(body));
    }

    /**
     * 测试3：报警日志写入和查询
     */
    @Test
    @Order(10)
    @DisplayName("测试报警日志写入和查询")
    void testAlarmLogWriteAndQuery() {
        long ts = System.currentTimeMillis();
        writeAlarmLog(ts, "0000", "0001", "测试火警报警");

        // 查询验证
        FireAlarmLogPageReqVO reqVO = new FireAlarmLogPageReqVO();
        reqVO.setDeviceId(TEST_DEVICE_ID);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        // 设置时间范围（前后1分钟）
        reqVO.setCreateTime(new Long[]{ts - 60000, ts + 60000});

        PageResult<FireAlarmLogRespVO> page = alarmLogService.getAlarmLogPage(reqVO);

        assertNotNull(page);
        assertTrue(page.getList().size() > 0);

        // 验证最新写入的记录
        FireAlarmLogRespVO latest = page.getList().get(0);
        assertEquals("0000", latest.getEventType());
        assertEquals("报警", latest.getEventLabel());
        assertEquals("测试火警报警", latest.getAlarmContent());

        log.info("[testAlarmLogWriteAndQuery][报警日志写入查询成功, total={}, latest ts={}]",
                page.getTotal(), latest.getTs());
    }

    /**
     * 测试4：故障日志写入和聚合查询
     * 写入3条相同点位的故障（模拟设备持续上报），验证聚合为1条
     */
    @Test
    @Order(20)
    @DisplayName("测试故障日志写入和聚合查询")
    void testFaultLogWriteAndAggregate() {
        long baseTs = System.currentTimeMillis();
        Integer deviceAddr = 1;
        Integer loopAddr = 2;
        Integer pointAddr = 3;
        Integer ctrlNo = 1;

        // 写入3条相同点位的故障（模拟3秒/30秒上报一次）
        writeFaultLog(baseTs, "0001", deviceAddr, loopAddr, pointAddr, ctrlNo, "测试故障-第1次");
        writeFaultLog(baseTs + 3000, "0001", deviceAddr, loopAddr, pointAddr, ctrlNo, "测试故障-第2次");
        writeFaultLog(baseTs + 30000, "0001", deviceAddr, loopAddr, pointAddr, ctrlNo, "测试故障-第3次");

        // 查询验证聚合
        FireFaultLogPageReqVO reqVO = new FireFaultLogPageReqVO();
        reqVO.setDeviceId(TEST_DEVICE_ID);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setCreateTime(new Long[]{baseTs - 60000, baseTs + 120000});

        PageResult<FireFaultLogRespVO> page = faultLogService.getFaultLogPage(reqVO);

        assertNotNull(page);
        assertTrue(page.getList().size() > 0);

        // 找到刚写入的聚合故障
        FireFaultLogRespVO aggregated = page.getList().stream()
                .filter(f -> deviceAddr.equals(f.getDeviceAddr())
                        && loopAddr.equals(f.getLoopAddr())
                        && pointAddr.equals(f.getPointAddr()))
                .findFirst()
                .orElse(null);

        assertNotNull(aggregated, "应找到聚合故障记录");
        assertEquals(3, aggregated.getReportCount(), "上报次数应为3");
        assertEquals(baseTs, aggregated.getFirstReportTime(), "首次上报时间应匹配");
        assertEquals(baseTs + 30000, aggregated.getLastReportTime(), "最后上报时间应匹配");

        log.info("[testFaultLogWriteAndAggregate][故障聚合查询成功, reportCount={}, firstTs={}, lastTs={}]",
                aggregated.getReportCount(), aggregated.getFirstReportTime(), aggregated.getLastReportTime());
    }

    /**
     * 测试5：反馈日志写入和查询
     */
    @Test
    @Order(30)
    @DisplayName("测试反馈日志写入和查询")
    void testFeedbackLogWriteAndQuery() {
        long ts = System.currentTimeMillis();
        writeFeedbackLog(ts, "0011", "复位", "0001", "系统复位");

        FireFeedbackLogPageReqVO reqVO = new FireFeedbackLogPageReqVO();
        reqVO.setDeviceId(TEST_DEVICE_ID);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setCreateTime(new Long[]{ts - 60000, ts + 60000});

        PageResult<FireFeedbackLogRespVO> page = feedbackLogService.getFeedbackLogPage(reqVO);

        assertNotNull(page);
        assertTrue(page.getList().size() > 0);

        log.info("[testFeedbackLogWriteAndQuery][反馈日志写入查询成功, total={}]", page.getTotal());
    }

    /**
     * 测试6：报警消警状态推导
     * 1. 写入一条报警
     * 2. 写入一条复位事件（0x0011）到反馈日志
     * 3. 查询报警，验证消警状态为"已消警"
     */
    @Test
    @Order(40)
    @DisplayName("测试报警消警状态推导 - 写入报警后复位，验证已消警")
    void testAlarmClearedStatusDerivation() {
        long alarmTs = System.currentTimeMillis();

        // 1. 写入报警
        writeAlarmLog(alarmTs, "0000", "0001", "测试消警推导-报警");

        // 2. 写入复位事件到反馈日志（用当前时间，确保 Service 查询时 endTime 能覆盖）
        long resetTs = System.currentTimeMillis();
        writeFeedbackLog(resetTs, "0011", "复位", "0001", "系统复位");

        // 3. 查询报警，验证消警状态
        FireAlarmLogPageReqVO reqVO = new FireAlarmLogPageReqVO();
        reqVO.setDeviceId(TEST_DEVICE_ID);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setCreateTime(new Long[]{alarmTs - 60000, resetTs + 60000});

        PageResult<FireAlarmLogRespVO> page = alarmLogService.getAlarmLogPage(reqVO);

        // 找到刚写入的报警
        FireAlarmLogRespVO alarm = page.getList().stream()
                .filter(a -> Objects.equals(a.getTs(), alarmTs))
                .findFirst()
                .orElse(null);

        assertNotNull(alarm, "应找到报警记录");
        assertEquals(1, alarm.getDerivedClearedStatus(), "消警状态应为已消警(1)");
        assertEquals(resetTs, alarm.getClearedTime(), "消警时间应匹配复位时间");

        log.info("[testAlarmClearedStatusDerivation][消警状态推导成功, clearedStatus={}, clearedTime={}]",
                alarm.getDerivedClearedStatus(), alarm.getClearedTime());
    }

    /**
     * 测试7：故障处理状态推导 - 主机自动恢复
     * 1. 写入一条故障
     * 2. 写入故障恢复事件（0x0001）到反馈日志
     * 3. 查询故障，验证处理状态为"已处理"，处理人为"主机"
     */
    @Test
    @Order(50)
    @DisplayName("测试故障处理状态推导 - 主机自动恢复")
    void testFaultHandleStatusDerivation_ByDevice() {
        long faultTs = System.currentTimeMillis();

        // 1. 写入故障
        writeFaultLog(faultTs, "0001", 10, 20, 30, 1, "测试处理推导-故障");

        // 2. 写入故障恢复事件到反馈日志（用当前时间，确保 Service 查询时 endTime 能覆盖）
        long recoverTs = System.currentTimeMillis();
        writeFeedbackLog(recoverTs, "0001", "故障恢复", "0001", "设备故障恢复");

        // 3. 查询故障，验证处理状态
        FireFaultLogPageReqVO reqVO = new FireFaultLogPageReqVO();
        reqVO.setDeviceId(TEST_DEVICE_ID);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setCreateTime(new Long[]{faultTs - 60000, recoverTs + 60000});

        PageResult<FireFaultLogRespVO> page = faultLogService.getFaultLogPage(reqVO);

        // 找到刚写入的故障
        FireFaultLogRespVO fault = page.getList().stream()
                .filter(f -> Objects.equals(f.getDeviceAddr(), 10)
                        && Objects.equals(f.getLoopAddr(), 20)
                        && Objects.equals(f.getPointAddr(), 30))
                .findFirst()
                .orElse(null);

        assertNotNull(fault, "应找到故障记录");
        assertEquals(1, fault.getDerivedHandleStatus(), "处理状态应为已处理(1)");
        assertEquals("主机", fault.getHandleOperator(), "处理人应为主机");

        log.info("[testFaultHandleStatusDerivation_ByDevice][故障处理状态推导成功, handleStatus={}, operator={}]",
                fault.getDerivedHandleStatus(), fault.getHandleOperator());
    }

    /**
     * 测试8：人工确认报警
     * 1. 写入一条报警
     * 2. 调用 confirmAlarm 人工确认
     * 3. 查询报警，验证处理状态为"已处理"，处理结果为"真实"
     */
    @Test
    @Order(60)
    @DisplayName("测试人工确认报警")
    void testConfirmAlarm() {
        long alarmTs = System.currentTimeMillis();

        // 1. 写入报警
        writeAlarmLog(alarmTs, "0000", "0001", "测试人工确认-报警");

        // 2. 人工确认报警
        // 注意：confirmAlarm 内部会往 feedback_log 写入 PLATFORM_CONFIRM 事件
        // 需要在租户上下文中执行
        TenantContextHolder.setTenantId(TEST_TENANT_ID);
        try {
            alarmLogService.confirmAlarm(TEST_DEVICE_ID, alarmTs, "真实", "测试操作员");
        } finally {
            TenantContextHolder.clear();
        }

        // 3. 查询报警，验证处理状态
        FireAlarmLogPageReqVO reqVO = new FireAlarmLogPageReqVO();
        reqVO.setDeviceId(TEST_DEVICE_ID);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setCreateTime(new Long[]{alarmTs - 60000, System.currentTimeMillis() + 60000});

        PageResult<FireAlarmLogRespVO> page = alarmLogService.getAlarmLogPage(reqVO);

        FireAlarmLogRespVO alarm = page.getList().stream()
                .filter(a -> Objects.equals(a.getTs(), alarmTs))
                .findFirst()
                .orElse(null);

        assertNotNull(alarm, "应找到报警记录");
        assertEquals(1, alarm.getDerivedHandleStatus(), "处理状态应为已处理(1)");
        assertEquals("测试操作员", alarm.getHandleOperator(), "处理人应为测试操作员");
        assertEquals("真实", alarm.getHandleResult(), "处理结果应为真实");

        log.info("[testConfirmAlarm][人工确认报警成功, handleStatus={}, operator={}, result={}]",
                alarm.getDerivedHandleStatus(), alarm.getHandleOperator(), alarm.getHandleResult());
    }

    /**
     * 测试9：人工处理故障
     * 1. 写入一条故障
     * 2. 调用 handleFault 人工处理
     * 3. 查询故障，验证处理状态为"已处理"，处理人为登录账号
     */
    @Test
    @Order(70)
    @DisplayName("测试人工处理故障")
    void testHandleFault() {
        long faultTs = System.currentTimeMillis();

        // 1. 写入故障
        writeFaultLog(faultTs, "0001", 100, 200, 300, 1, "测试人工处理-故障");

        // 2. 人工处理故障
        TenantContextHolder.setTenantId(TEST_TENANT_ID);
        try {
            faultLogService.handleFault(TEST_DEVICE_ID, faultTs, "测试操作员");
        } finally {
            TenantContextHolder.clear();
        }

        // 3. 查询故障，验证处理状态
        FireFaultLogPageReqVO reqVO = new FireFaultLogPageReqVO();
        reqVO.setDeviceId(TEST_DEVICE_ID);
        reqVO.setPageNo(1);
        reqVO.setPageSize(10);
        reqVO.setCreateTime(new Long[]{faultTs - 60000, System.currentTimeMillis() + 60000});

        PageResult<FireFaultLogRespVO> page = faultLogService.getFaultLogPage(reqVO);

        FireFaultLogRespVO fault = page.getList().stream()
                .filter(f -> Objects.equals(f.getDeviceAddr(), 100)
                        && Objects.equals(f.getLoopAddr(), 200)
                        && Objects.equals(f.getPointAddr(), 300))
                .findFirst()
                .orElse(null);

        assertNotNull(fault, "应找到故障记录");
        assertEquals(1, fault.getDerivedHandleStatus(), "处理状态应为已处理(1)");
        assertEquals("测试操作员", fault.getHandleOperator(), "处理人应为测试操作员");

        log.info("[testHandleFault][人工处理故障成功, handleStatus={}, operator={}]",
                fault.getDerivedHandleStatus(), fault.getHandleOperator());
    }

    /**
     * 测试10：故障详情查询（展开聚合故障的所有上报记录）
     */
    @Test
    @Order(80)
    @DisplayName("测试故障详情查询 - 展开聚合故障的所有上报记录")
    void testGetFaultDetail() {
        long baseTs = System.currentTimeMillis();
        Integer deviceAddr = 200;
        Integer loopAddr = 300;
        Integer pointAddr = 400;
        Integer ctrlNo = 1;

        // 写入3条相同点位的故障
        writeFaultLog(baseTs, "0001", deviceAddr, loopAddr, pointAddr, ctrlNo, "详情测试-第1次");
        writeFaultLog(baseTs + 5000, "0001", deviceAddr, loopAddr, pointAddr, ctrlNo, "详情测试-第2次");
        writeFaultLog(baseTs + 10000, "0001", deviceAddr, loopAddr, pointAddr, ctrlNo, "详情测试-第3次");

        // 查询故障详情
        Long[] tsRange = new Long[]{baseTs - 1000, baseTs + 20000};
        List<FireFaultLogDO> details = faultLogService.getFaultDetail(
                TEST_DEVICE_ID, deviceAddr, loopAddr, pointAddr, tsRange);

        assertNotNull(details);
        assertTrue(details.size() >= 3, "应至少返回3条上报记录");

        // 验证按时间排序
        for (int i = 1; i < details.size(); i++) {
            assertTrue(details.get(i).getTs() >= details.get(i - 1).getTs(), "应按时间升序排列");
        }

        log.info("[testGetFaultDetail][故障详情查询成功, 记录数={}]", details.size());
    }

    // ==================== 工具方法 ====================

    /**
     * 字节数组转 HEX 字符串
     */
    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }
}
